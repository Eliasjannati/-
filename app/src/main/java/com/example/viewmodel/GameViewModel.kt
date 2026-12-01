package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.audio.SoundEngine
import com.example.data.GameCatalog
import com.example.data.ProgressRepository
import com.example.model.*
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.random.Random

data class GameUiState(
    val currentScreen: GameScreen = GameScreen.SPLASH,
    val progress: GameProgress = GameProgress(),
    val activeRoom: RoomId = RoomId.LIVING_ROOM,
    val activeMission: Mission? = null,
    val revealedHiddenObjectIds: Set<String> = emptySet(),
    val collectedWalnutIds: Set<String> = emptySet(),
    val teaPouredForMission: Boolean = false,
    val hintObjectId: String? = null,
    val hintBannerText: String? = null,
    val activeBubble: ReactionBubble? = null,
    val lastTappedObjectId: String? = null,
    val lastTapNonce: Long = 0L,
    val coinBursts: List<CoinBurst> = emptyList(),
    val activeSurprise: GrandmaSurprise? = null,
    val missionCompletion: MissionCompletionResult? = null,
    val statusMessage: String? = null,
    val bonusMissionCounter: Int = 0
)

class GameViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = ProgressRepository(application.applicationContext)
    val soundEngine = SoundEngine()

    private val _uiState = MutableStateFlow(GameUiState())
    val uiState: StateFlow<GameUiState> = _uiState.asStateFlow()

    private var missionStartTimeMs: Long = System.currentTimeMillis()
    private var bubbleJob: Job? = null
    private var surpriseLoopJob: Job? = null
    private var statusJob: Job? = null
    private var nextBurstId = 1L

    init {
        viewModelScope.launch {
            repository.progressFlow.collect { progress ->
                soundEngine.updateSettings(
                    muted = progress.isMuted,
                    musicVol = progress.musicVolume,
                    sfxVol = progress.sfxVolume
                )
                _uiState.update { it.copy(progress = progress) }
            }
        }
        startPeriodicSurpriseLoop()
    }

    fun onAppForegroundChanged(inForeground: Boolean) {
        soundEngine.onForegroundChanged(inForeground)
    }

    override fun onCleared() {
        super.onCleared()
        soundEngine.release()
    }

    fun finishSplash() {
        if (_uiState.value.currentScreen == GameScreen.SPLASH) {
            _uiState.update { it.copy(currentScreen = GameScreen.HOME) }
        }
    }

    fun navigateTo(screen: GameScreen) {
        soundEngine.playSfx(SoundEffectType.UI_CLICK)
        _uiState.update {
            it.copy(
                currentScreen = screen,
                activeBubble = null,
                hintBannerText = null,
                hintObjectId = null
            )
        }
    }

    fun navigateBack(): Boolean {
        val state = _uiState.value
        if (state.activeSurprise != null) {
            dismissSurprise()
            return true
        }
        if (state.missionCompletion != null) {
            dismissMissionCompletionAndContinue(goHome = false)
            return true
        }
        return when (state.currentScreen) {
            GameScreen.SPLASH -> false
            GameScreen.HOME -> false
            GameScreen.ROOM_MAP,
            GameScreen.REWARDS,
            GameScreen.SETTINGS -> {
                _uiState.update { it.copy(currentScreen = GameScreen.HOME) }
                true
            }
            GameScreen.GAMEPLAY -> {
                _uiState.update {
                    it.copy(
                        currentScreen = GameScreen.HOME,
                        activeBubble = null,
                        hintObjectId = null,
                        hintBannerText = null
                    )
                }
                true
            }
        }
    }

    fun startPrimaryPlay() {
        soundEngine.playSfx(SoundEffectType.UI_CLICK)
        val progress = _uiState.value.progress
        val nextStoryMission = GameCatalog.missions.firstOrNull {
            it.id !in progress.completedMissionIds
        }

        if (nextStoryMission != null) {
            if (nextStoryMission.roomId in progress.unlockedRooms) {
                launchMission(nextStoryMission)
            } else {
                // Take player to Room Map so they can unlock the next room with earned coins!
                showStatus("اتاق «${nextStoryMission.roomId.titleFa}» آماده باز شدنه! سکه داری؟")
                _uiState.update { it.copy(currentScreen = GameScreen.ROOM_MAP) }
            }
        } else {
            // Endless replayable bonus hunt in a random unlocked room!
            val unlocked = progress.unlockedRooms.toList()
            val room = unlocked[Random.nextInt(unlocked.size)]
            startBonusMissionInRoom(room)
        }
    }

    fun openRoomInMap(roomId: RoomId) {
        val state = _uiState.value
        if (roomId !in state.progress.unlockedRooms) {
            unlockRoom(roomId)
            return
        }
        soundEngine.playSfx(SoundEffectType.UI_CLICK)
        val pendingMission = GameCatalog.missions.firstOrNull {
            it.roomId == roomId && it.id !in state.progress.completedMissionIds
        }
        if (pendingMission != null) {
            launchMission(pendingMission)
        } else {
            startBonusMissionInRoom(roomId)
        }
    }

    fun unlockRoom(roomId: RoomId) {
        val state = _uiState.value
        if (roomId in state.progress.unlockedRooms) return
        if (state.progress.coins < roomId.unlockCost) {
            soundEngine.playSfx(SoundEffectType.TAP_FUNNY)
            showStatus("برای باز کردن ${roomId.titleFa} به ${roomId.unlockCost} سکه نیاز داری ننه!")
            return
        }

        soundEngine.playSfx(SoundEffectType.UNLOCK)
        viewModelScope.launch {
            repository.updateProgress { cur ->
                val newRooms = cur.unlockedRooms + roomId
                val updated = cur.copy(
                    coins = cur.coins - roomId.unlockCost,
                    unlockedRooms = newRooms,
                    totalScore = cur.totalScore + 50
                )
                applyBadgeChecks(updated)
            }
        }
        showStatus("آفرین! ${roomId.titleFa} با موفقیت باز شد!")
    }

    fun startBonusMissionInRoom(roomId: RoomId) {
        val nextCounter = _uiState.value.bonusMissionCounter + 1
        val bonusMission = GameCatalog.generateBonusMission(roomId, nextCounter)
        _uiState.update { it.copy(bonusMissionCounter = nextCounter) }
        launchMission(bonusMission)
    }

    fun launchMission(mission: Mission) {
        missionStartTimeMs = System.currentTimeMillis()
        soundEngine.setCurrentRoom(mission.roomId)
        _uiState.update {
            it.copy(
                currentScreen = GameScreen.GAMEPLAY,
                activeRoom = mission.roomId,
                activeMission = mission,
                revealedHiddenObjectIds = emptySet(),
                collectedWalnutIds = emptySet(),
                teaPouredForMission = false,
                hintObjectId = null,
                hintBannerText = null,
                activeBubble = null,
                missionCompletion = null
            )
        }
    }

    fun switchRoomWhilePlaying(roomId: RoomId) {
        val state = _uiState.value
        if (roomId !in state.progress.unlockedRooms) {
            showStatus("${roomId.titleFa} هنوز قفله! از نقشه خونه بازش کن.")
            return
        }
        soundEngine.playSfx(SoundEffectType.UI_CLICK)
        val matchingMission = GameCatalog.missions.firstOrNull {
            it.roomId == roomId && it.id !in state.progress.completedMissionIds
        } ?: GameCatalog.generateBonusMission(roomId, state.bonusMissionCounter + 1)

        if (matchingMission.isBonusEndless) {
            _uiState.update { it.copy(bonusMissionCounter = it.bonusMissionCounter + 1) }
        }
        launchMission(matchingMission)
    }

    fun onRoomObjectTapped(obj: RoomObject) {
        val state = _uiState.value
        val mission = state.activeMission ?: return

        // Reveal any objects hidden inside/under this tapped object
        val newlyRevealed = GameCatalog.roomObjects
            .filter { it.hiddenInsideObjectId == obj.id }
            .map { it.id }
            .toSet()

        val allRevealed = state.revealedHiddenObjectIds + newlyRevealed

        // Collect collectible if object grants one passively
        val passiveCollectible = obj.collectibleId
        val unlockedNewPassive = passiveCollectible != null && passiveCollectible !in state.progress.collectedItemIds

        // Update tap stats & optional bonus coin on every 5th curiosity tap
        val nextTapCount = state.progress.totalObjectsTapped + 1
        val bonusTapCoin = if (nextTapCount % 6 == 0) 5 else 0

        viewModelScope.launch {
            repository.updateProgress { cur ->
                val updated = cur.copy(
                    coins = cur.coins + bonusTapCoin,
                    totalObjectsTapped = cur.totalObjectsTapped + 1,
                    collectedItemIds = if (passiveCollectible != null) cur.collectedItemIds + passiveCollectible else cur.collectedItemIds,
                    totalScore = cur.totalScore + 5 + bonusTapCoin
                )
                applyBadgeChecks(updated)
            }
        }

        if (bonusTapCoin > 0) {
            spawnCoinBurst(bonusTapCoin, obj.xFraction, obj.yFraction)
        }

        // Check Mission Logic
        when (mission.targetType) {
            MissionTargetType.FIND_ITEM -> {
                if (obj.id in mission.targetIds) {
                    val quip = GameCatalog.funnySuccessMessages.random()
                    showReactionBubble(obj, quip, isSuccess = true)
                    soundEngine.playSfx(SoundEffectType.FOUND_TARGET)
                    completeActiveMission(mission)
                    return
                }
            }

            MissionTargetType.MAKE_AND_SERVE_TEA -> {
                if (obj.id == "kt_samovar" && !state.teaPouredForMission) {
                    soundEngine.playSfx(SoundEffectType.TEA_POUR)
                    showReactionBubble(obj, "قُل‌قُل! چای تازه‌دم ریخته شد! حالا سینی چای رو بردار!", isSuccess = true)
                    _uiState.update {
                        it.copy(
                            teaPouredForMission = true,
                            revealedHiddenObjectIds = allRevealed,
                            lastTappedObjectId = obj.id,
                            lastTapNonce = System.currentTimeMillis(),
                            hintObjectId = null
                        )
                    }
                    viewModelScope.launch {
                        repository.updateProgress { it.copy(totalTeaPoured = it.totalTeaPoured + 1) }
                    }
                    return
                } else if (obj.id == "kt_tea_tray") {
                    if (state.teaPouredForMission) {
                        soundEngine.playSfx(SoundEffectType.FOUND_TARGET)
                        showReactionBubble(obj, "آخ جون! چای خوش‌عطر آماده شد برای مادربزرگ!", isSuccess = true)
                        completeActiveMission(mission)
                        return
                    } else {
                        soundEngine.playSfx(SoundEffectType.TAP_FUNNY)
                        showReactionBubble(obj, "استکان خالیه ننه! اول روی سماور بزن تا چای بریزه!")
                        _uiState.update {
                            it.copy(
                                lastTappedObjectId = obj.id,
                                lastTapNonce = System.currentTimeMillis()
                            )
                        }
                        return
                    }
                }
            }

            MissionTargetType.COLLECT_WALNUTS -> {
                if (obj.id in mission.targetIds && obj.id !in state.collectedWalnutIds) {
                    val updatedWalnuts = state.collectedWalnutIds + obj.id
                    soundEngine.playSfx(SoundEffectType.COIN)
                    spawnCoinBurst(10, obj.xFraction, obj.yFraction)
                    showReactionBubble(
                        obj,
                        "گردوی ${updatedWalnuts.size} از ${mission.targetIds.size} پیدا شد!",
                        isSuccess = true
                    )
                    viewModelScope.launch {
                        repository.updateProgress { cur ->
                            val updated = cur.copy(
                                coins = cur.coins + 10,
                                totalWalnutsFound = cur.totalWalnutsFound + 1,
                                totalScore = cur.totalScore + 15
                            )
                            applyBadgeChecks(updated)
                        }
                    }
                    _uiState.update {
                        it.copy(
                            collectedWalnutIds = updatedWalnuts,
                            revealedHiddenObjectIds = allRevealed,
                            lastTappedObjectId = obj.id,
                            lastTapNonce = System.currentTimeMillis(),
                            hintObjectId = null
                        )
                    }
                    if (updatedWalnuts.size >= mission.targetIds.size) {
                        soundEngine.playSfx(SoundEffectType.FOUND_TARGET)
                        completeActiveMission(mission)
                    }
                    return
                }
            }
        }

        // Standard funny object interaction
        soundEngine.playSfx(obj.soundEffect)
        val message = when {
            newlyRevealed.isNotEmpty() -> "اوپس! زیر ${obj.labelFa} یه چیزی قایم شده بود!"
            unlockedNewPassive -> "ایول! کلکسیون جدید پیدا شد: ${obj.labelFa}!"
            else -> obj.tapQuips.random()
        }
        showReactionBubble(obj, message, isSuccess = newlyRevealed.isNotEmpty())
        _uiState.update {
            it.copy(
                revealedHiddenObjectIds = allRevealed,
                lastTappedObjectId = obj.id,
                lastTapNonce = System.currentTimeMillis()
            )
        }
    }

    private fun completeActiveMission(mission: Mission) {
        val elapsedSec = ((System.currentTimeMillis() - missionStartTimeMs) / 1000L).toInt().coerceAtLeast(1)
        val stars = when {
            elapsedSec <= 25 -> 3
            elapsedSec <= 55 -> 2
            else -> 1
        }
        val speedBonus = (stars - 1) * 15
        val totalEarned = mission.rewardCoins + speedBonus

        val unlockedCol = mission.rewardCollectibleId?.let { id ->
            GameCatalog.collectibles.firstOrNull { it.id == id }
        }
        val currentProgress = _uiState.value.progress
        val beforeBadges = currentProgress.unlockedBadgeIds
        val bestStars = maxOf(currentProgress.missionStars[mission.id] ?: 0, stars)
        val nextStarsMap = currentProgress.missionStars + (mission.id to bestStars)
        val nextCompleted = if (mission.isBonusEndless) currentProgress.completedMissionIds else currentProgress.completedMissionIds + mission.id
        val nextCollected = if (mission.rewardCollectibleId != null) {
            currentProgress.collectedItemIds + mission.rewardCollectibleId
        } else currentProgress.collectedItemIds

        val draft = currentProgress.copy(
            coins = currentProgress.coins + totalEarned,
            completedMissionIds = nextCompleted,
            missionStars = nextStarsMap,
            collectedItemIds = nextCollected,
            totalScore = currentProgress.totalScore + totalEarned + (stars * 30)
        )
        val updatedProgress = applyBadgeChecks(draft)
        val newlyBadges = GameCatalog.badges.filter {
            it.id in updatedProgress.unlockedBadgeIds && it.id !in beforeBadges
        }

        _uiState.update {
            it.copy(
                progress = updatedProgress,
                missionCompletion = MissionCompletionResult(
                    mission = mission,
                    earnedCoins = totalEarned,
                    stars = stars,
                    elapsedSeconds = elapsedSec,
                    unlockedCollectible = unlockedCol,
                    newlyUnlockedBadges = newlyBadges
                ),
                hintObjectId = null,
                hintBannerText = null
            )
        }

        viewModelScope.launch {
            repository.updateProgress { cur ->
                val curBestStars = maxOf(cur.missionStars[mission.id] ?: 0, stars)
                val curDraft = cur.copy(
                    coins = cur.coins + totalEarned,
                    completedMissionIds = if (mission.isBonusEndless) cur.completedMissionIds else cur.completedMissionIds + mission.id,
                    missionStars = cur.missionStars + (mission.id to curBestStars),
                    collectedItemIds = if (mission.rewardCollectibleId != null) cur.collectedItemIds + mission.rewardCollectibleId else cur.collectedItemIds,
                    totalScore = cur.totalScore + totalEarned + (stars * 30)
                )
                applyBadgeChecks(curDraft)
            }
        }
    }

    fun dismissMissionCompletionAndContinue(goHome: Boolean) {
        _uiState.update { it.copy(missionCompletion = null) }
        if (goHome) {
            _uiState.update { it.copy(currentScreen = GameScreen.HOME) }
            return
        }
        // 40% chance of a viral Grandma's Surprise after completing a mission!
        if (Random.nextFloat() < 0.40f) {
            triggerGrandmaSurprise()
        } else {
            startPrimaryPlay()
        }
    }

    fun requestHint() {
        val state = _uiState.value
        val mission = state.activeMission ?: return
        soundEngine.playSfx(SoundEffectType.UI_CLICK)

        val targetIdToHighlight = when (mission.targetType) {
            MissionTargetType.FIND_ITEM -> {
                val targetId = mission.targetIds.firstOrNull()
                val targetObj = GameCatalog.roomObjects.firstOrNull { it.id == targetId }
                if (targetObj?.hiddenInsideObjectId != null && targetObj.id !in state.revealedHiddenObjectIds) {
                    targetObj.hiddenInsideObjectId
                } else {
                    targetId
                }
            }
            MissionTargetType.MAKE_AND_SERVE_TEA -> {
                if (!state.teaPouredForMission) "kt_samovar" else "kt_tea_tray"
            }
            MissionTargetType.COLLECT_WALNUTS -> {
                mission.targetIds.firstOrNull { it !in state.collectedWalnutIds }
            }
        }

        _uiState.update {
            it.copy(
                hintObjectId = targetIdToHighlight,
                hintBannerText = mission.hintFa
            )
        }
    }

    fun triggerGrandmaSurprise() {
        val surprise = GameCatalog.surprises.random()
        soundEngine.playSfx(SoundEffectType.SURPRISE)
        viewModelScope.launch {
            repository.updateProgress { cur ->
                val updated = cur.copy(
                    coins = cur.coins + surprise.bonusCoins,
                    totalSurprisesTriggered = cur.totalSurprisesTriggered + 1,
                    totalScore = cur.totalScore + surprise.bonusCoins + 25
                )
                applyBadgeChecks(updated)
            }
        }
        _uiState.update { it.copy(activeSurprise = surprise) }
    }

    fun dismissSurprise() {
        soundEngine.playSfx(SoundEffectType.UI_CLICK)
        _uiState.update { it.copy(activeSurprise = null) }
    }

    fun canClaimDailyReward(): Boolean {
        val today = currentEpochDay()
        return _uiState.value.progress.lastDailyClaimEpochDay < today
    }

    fun claimDailyReward() {
        val today = currentEpochDay()
        val progress = _uiState.value.progress
        if (progress.lastDailyClaimEpochDay >= today) {
            showStatus("جایزه امروزت رو قبلاً گرفتی ننه! فردا دوباره برگرد.")
            return
        }

        val nextStreak = if (progress.lastDailyClaimEpochDay == today - 1L) {
            (progress.dailyStreak % 7) + 1
        } else {
            1
        }
        val rewardCoins = GameCatalog.dailyRewards.firstOrNull { it.first == nextStreak }?.second ?: 50
        soundEngine.playSfx(SoundEffectType.COIN)

        viewModelScope.launch {
            repository.updateProgress { cur ->
                cur.copy(
                    coins = cur.coins + rewardCoins,
                    lastDailyClaimEpochDay = today,
                    dailyStreak = nextStreak,
                    totalScore = cur.totalScore + rewardCoins
                )
            }
        }
        showStatus("جایزه روز $nextStreak دریافت شد: +$rewardCoins سکه!")
    }

    fun toggleMute() {
        viewModelScope.launch {
            repository.updateProgress { it.copy(isMuted = !it.isMuted) }
        }
    }

    fun setMusicVolume(vol: Float) {
        viewModelScope.launch {
            repository.updateProgress { it.copy(musicVolume = vol.coerceIn(0f, 1f)) }
        }
    }

    fun setSfxVolume(vol: Float) {
        viewModelScope.launch {
            repository.updateProgress { it.copy(sfxVolume = vol.coerceIn(0f, 1f)) }
        }
    }

    fun testSoundEffects() {
        soundEngine.playSfx(SoundEffectType.FOUND_TARGET)
    }

    fun resetProgress() {
        viewModelScope.launch {
            repository.resetAll()
        }
        _uiState.update {
            it.copy(
                activeMission = null,
                activeRoom = RoomId.LIVING_ROOM,
                revealedHiddenObjectIds = emptySet(),
                collectedWalnutIds = emptySet(),
                teaPouredForMission = false
            )
        }
        showStatus("بازی از نو شروع شد!")
    }

    private fun showReactionBubble(obj: RoomObject, text: String, isSuccess: Boolean = false) {
        bubbleJob?.cancel()
        val bubble = ReactionBubble(
            id = System.currentTimeMillis(),
            objectId = obj.id,
            textFa = text,
            xFraction = obj.xFraction,
            yFraction = obj.yFraction,
            isSuccess = isSuccess
        )
        _uiState.update { it.copy(activeBubble = bubble) }
        bubbleJob = viewModelScope.launch {
            delay(2800L)
            _uiState.update { state ->
                if (state.activeBubble?.id == bubble.id) state.copy(activeBubble = null) else state
            }
        }
    }

    private fun spawnCoinBurst(amount: Int, xFraction: Float, yFraction: Float) {
        val burst = CoinBurst(
            id = nextBurstId++,
            amount = amount,
            xFraction = xFraction,
            yFraction = yFraction
        )
        _uiState.update { it.copy(coinBursts = it.coinBursts + burst) }
        viewModelScope.launch {
            delay(1300L)
            _uiState.update { state ->
                state.copy(coinBursts = state.coinBursts.filterNot { it.id == burst.id })
            }
        }
    }

    private fun showStatus(msg: String) {
        statusJob?.cancel()
        _uiState.update { it.copy(statusMessage = msg) }
        statusJob = viewModelScope.launch {
            delay(3200L)
            _uiState.update { it.copy(statusMessage = null) }
        }
    }

    private fun startPeriodicSurpriseLoop() {
        surpriseLoopJob?.cancel()
        surpriseLoopJob = viewModelScope.launch {
            while (true) {
                delay(75_000L)
                val state = _uiState.value
                if (state.currentScreen == GameScreen.GAMEPLAY &&
                    state.activeSurprise == null &&
                    state.missionCompletion == null
                ) {
                    triggerGrandmaSurprise()
                }
            }
        }
    }

    private fun applyBadgeChecks(progress: GameProgress): GameProgress {
        var coinsToAdd = 0
        val newBadges = progress.unlockedBadgeIds.toMutableSet()

        fun unlock(id: String, condition: Boolean) {
            if (condition && id !in newBadges) {
                newBadges.add(id)
                coinsToAdd += GameCatalog.badges.firstOrNull { it.id == id }?.rewardCoins ?: 0
            }
        }

        unlock("b_first_mission", progress.completedMissionIds.isNotEmpty())
        unlock("b_tapper", progress.totalObjectsTapped >= 20)
        unlock("b_tea_master", progress.totalTeaPoured >= 1 || "m3_tea" in progress.completedMissionIds)
        unlock("b_walnut_hunter", progress.totalWalnutsFound >= 5 || "m7_walnuts" in progress.completedMissionIds)
        unlock("b_surprise_fan", progress.totalSurprisesTriggered >= 3)
        unlock("b_explorer", progress.unlockedRooms.size >= 4)
        unlock("b_collector", progress.collectedItemIds.size >= 8)
        unlock("b_grandmaster", progress.completedMissionIds.size >= GameCatalog.missions.size)

        return progress.copy(
            coins = progress.coins + coinsToAdd,
            unlockedBadgeIds = newBadges
        )
    }

    private fun currentEpochDay(): Long = System.currentTimeMillis() / 86_400_000L
}
