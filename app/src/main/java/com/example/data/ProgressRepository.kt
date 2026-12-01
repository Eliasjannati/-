package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.GameProgress
import com.example.model.RoomId
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException

private val Context.grandmaDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "grandmas_house_progress"
)

class ProgressRepository(private val context: Context) {

    private object Keys {
        val COINS = intPreferencesKey("coins")
        val UNLOCKED_ROOMS = stringSetPreferencesKey("unlocked_rooms")
        val COMPLETED_MISSIONS = stringSetPreferencesKey("completed_missions")
        val MISSION_STARS = stringPreferencesKey("mission_stars")
        val COLLECTED_ITEMS = stringSetPreferencesKey("collected_items")
        val UNLOCKED_BADGES = stringSetPreferencesKey("unlocked_badges")
        val TOTAL_TAPS = intPreferencesKey("total_taps")
        val TOTAL_SURPRISES = intPreferencesKey("total_surprises")
        val TOTAL_WALNUTS = intPreferencesKey("total_walnuts")
        val TOTAL_TEA = intPreferencesKey("total_tea")
        val LAST_DAILY_EPOCH_DAY = longPreferencesKey("last_daily_epoch_day")
        val DAILY_STREAK = intPreferencesKey("daily_streak")
        val IS_MUTED = booleanPreferencesKey("is_muted")
        val MUSIC_VOLUME = floatPreferencesKey("music_volume")
        val SFX_VOLUME = floatPreferencesKey("sfx_volume")
        val TOTAL_SCORE = intPreferencesKey("total_score")
    }

    val progressFlow: Flow<GameProgress> = context.grandmaDataStore.data
        .catch { exception ->
            if (exception is IOException) {
                emit(androidx.datastore.preferences.core.emptyPreferences())
            } else {
                throw exception
            }
        }
        .map { prefs ->
            val rooms = prefs[Keys.UNLOCKED_ROOMS]
                ?.mapNotNull { runCatching { RoomId.valueOf(it) }.getOrNull() }
                ?.toSet()
                ?.ifEmpty { setOf(RoomId.LIVING_ROOM, RoomId.KITCHEN) }
                ?: setOf(RoomId.LIVING_ROOM, RoomId.KITCHEN)

            val starsMap = parseStarsMap(prefs[Keys.MISSION_STARS].orEmpty())

            GameProgress(
                coins = prefs[Keys.COINS] ?: 60,
                unlockedRooms = rooms,
                completedMissionIds = prefs[Keys.COMPLETED_MISSIONS] ?: emptySet(),
                missionStars = starsMap,
                collectedItemIds = prefs[Keys.COLLECTED_ITEMS] ?: emptySet(),
                unlockedBadgeIds = prefs[Keys.UNLOCKED_BADGES] ?: emptySet(),
                totalObjectsTapped = prefs[Keys.TOTAL_TAPS] ?: 0,
                totalSurprisesTriggered = prefs[Keys.TOTAL_SURPRISES] ?: 0,
                totalWalnutsFound = prefs[Keys.TOTAL_WALNUTS] ?: 0,
                totalTeaPoured = prefs[Keys.TOTAL_TEA] ?: 0,
                lastDailyClaimEpochDay = prefs[Keys.LAST_DAILY_EPOCH_DAY] ?: -1L,
                dailyStreak = prefs[Keys.DAILY_STREAK] ?: 0,
                isMuted = prefs[Keys.IS_MUTED] ?: false,
                musicVolume = prefs[Keys.MUSIC_VOLUME] ?: 0.65f,
                sfxVolume = prefs[Keys.SFX_VOLUME] ?: 0.85f,
                totalScore = prefs[Keys.TOTAL_SCORE] ?: 0
            )
        }

    suspend fun updateProgress(transform: (GameProgress) -> GameProgress) {
        context.grandmaDataStore.edit { prefs ->
            val currentRooms = prefs[Keys.UNLOCKED_ROOMS]
                ?.mapNotNull { runCatching { RoomId.valueOf(it) }.getOrNull() }
                ?.toSet()
                ?.ifEmpty { setOf(RoomId.LIVING_ROOM, RoomId.KITCHEN) }
                ?: setOf(RoomId.LIVING_ROOM, RoomId.KITCHEN)

            val current = GameProgress(
                coins = prefs[Keys.COINS] ?: 60,
                unlockedRooms = currentRooms,
                completedMissionIds = prefs[Keys.COMPLETED_MISSIONS] ?: emptySet(),
                missionStars = parseStarsMap(prefs[Keys.MISSION_STARS].orEmpty()),
                collectedItemIds = prefs[Keys.COLLECTED_ITEMS] ?: emptySet(),
                unlockedBadgeIds = prefs[Keys.UNLOCKED_BADGES] ?: emptySet(),
                totalObjectsTapped = prefs[Keys.TOTAL_TAPS] ?: 0,
                totalSurprisesTriggered = prefs[Keys.TOTAL_SURPRISES] ?: 0,
                totalWalnutsFound = prefs[Keys.TOTAL_WALNUTS] ?: 0,
                totalTeaPoured = prefs[Keys.TOTAL_TEA] ?: 0,
                lastDailyClaimEpochDay = prefs[Keys.LAST_DAILY_EPOCH_DAY] ?: -1L,
                dailyStreak = prefs[Keys.DAILY_STREAK] ?: 0,
                isMuted = prefs[Keys.IS_MUTED] ?: false,
                musicVolume = prefs[Keys.MUSIC_VOLUME] ?: 0.65f,
                sfxVolume = prefs[Keys.SFX_VOLUME] ?: 0.85f,
                totalScore = prefs[Keys.TOTAL_SCORE] ?: 0
            )

            val updated = transform(current)

            prefs[Keys.COINS] = updated.coins.coerceAtLeast(0)
            prefs[Keys.UNLOCKED_ROOMS] = updated.unlockedRooms.map { it.name }.toSet()
            prefs[Keys.COMPLETED_MISSIONS] = updated.completedMissionIds
            prefs[Keys.MISSION_STARS] = encodeStarsMap(updated.missionStars)
            prefs[Keys.COLLECTED_ITEMS] = updated.collectedItemIds
            prefs[Keys.UNLOCKED_BADGES] = updated.unlockedBadgeIds
            prefs[Keys.TOTAL_TAPS] = updated.totalObjectsTapped
            prefs[Keys.TOTAL_SURPRISES] = updated.totalSurprisesTriggered
            prefs[Keys.TOTAL_WALNUTS] = updated.totalWalnutsFound
            prefs[Keys.TOTAL_TEA] = updated.totalTeaPoured
            prefs[Keys.LAST_DAILY_EPOCH_DAY] = updated.lastDailyClaimEpochDay
            prefs[Keys.DAILY_STREAK] = updated.dailyStreak
            prefs[Keys.IS_MUTED] = updated.isMuted
            prefs[Keys.MUSIC_VOLUME] = updated.musicVolume.coerceIn(0f, 1f)
            prefs[Keys.SFX_VOLUME] = updated.sfxVolume.coerceIn(0f, 1f)
            prefs[Keys.TOTAL_SCORE] = updated.totalScore.coerceAtLeast(0)
        }
    }

    suspend fun resetAll() {
        context.grandmaDataStore.edit { prefs ->
            val muted = prefs[Keys.IS_MUTED] ?: false
            val music = prefs[Keys.MUSIC_VOLUME] ?: 0.65f
            val sfx = prefs[Keys.SFX_VOLUME] ?: 0.85f
            prefs.clear()
            prefs[Keys.IS_MUTED] = muted
            prefs[Keys.MUSIC_VOLUME] = music
            prefs[Keys.SFX_VOLUME] = sfx
        }
    }

    private fun parseStarsMap(raw: String): Map<String, Int> {
        if (raw.isBlank()) return emptyMap()
        return raw.split(";").mapNotNull { entry ->
            val parts = entry.split(":")
            if (parts.size == 2) {
                val stars = parts[1].toIntOrNull()
                if (stars != null) parts[0] to stars else null
            } else null
        }.toMap()
    }

    private fun encodeStarsMap(map: Map<String, Int>): String {
        return map.entries.joinToString(";") { "${it.key}:${it.value}" }
    }
}
