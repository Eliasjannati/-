package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.model.GameScreen
import com.example.share.MomentSharer
import com.example.ui.components.GrandmaSurpriseDialog
import com.example.ui.components.MissionCompleteDialog
import com.example.ui.screens.*
import com.example.ui.theme.GrandmasHouseTheme
import com.example.ui.theme.PersianTurquoiseDark
import com.example.viewmodel.GameViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GrandmasHouseTheme {
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                    GrandmasHouseApp()
                }
            }
        }
    }
}

@Composable
fun GrandmasHouseApp(viewModel: GameViewModel = viewModel()) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current

    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_RESUME -> viewModel.onAppForegroundChanged(true)
                Lifecycle.Event.ON_PAUSE -> viewModel.onAppForegroundChanged(false)
                else -> Unit
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        AnimatedContent(
            targetState = uiState.currentScreen,
            transitionSpec = { fadeIn() togetherWith fadeOut() },
            label = "screen_transition"
        ) { screen ->
            when (screen) {
                GameScreen.SPLASH -> SplashScreen(
                    onFinished = { viewModel.finishSplash() }
                )

                GameScreen.HOME -> HomeScreen(
                    progress = uiState.progress,
                    canClaimDaily = viewModel.canClaimDailyReward(),
                    onStartPlay = { viewModel.startPrimaryPlay() },
                    onContinueMap = { viewModel.navigateTo(GameScreen.ROOM_MAP) },
                    onOpenRewards = { viewModel.navigateTo(GameScreen.REWARDS) },
                    onOpenSettings = { viewModel.navigateTo(GameScreen.SETTINGS) },
                    onToggleMute = { viewModel.toggleMute() },
                    onTriggerSurprise = { viewModel.triggerGrandmaSurprise() }
                )

                GameScreen.ROOM_MAP -> RoomMapScreen(
                    progress = uiState.progress,
                    onSelectRoom = { viewModel.openRoomInMap(it) },
                    onUnlockRoom = { viewModel.unlockRoom(it) },
                    onBack = { viewModel.navigateBack() }
                )

                GameScreen.GAMEPLAY -> GameplayScreen(
                    uiState = uiState,
                    onObjectTapped = { viewModel.onRoomObjectTapped(it) },
                    onRequestHint = { viewModel.requestHint() },
                    onSwitchRoom = { viewModel.switchRoomWhilePlaying(it) },
                    onToggleMute = { viewModel.toggleMute() },
                    onTriggerSurprise = { viewModel.triggerGrandmaSurprise() },
                    onShareCurrentMoment = {
                        val quote = uiState.activeBubble?.textFa
                            ?: uiState.activeMission?.titleFa
                            ?: "دارم توی خونه مادربزرگ دنبال گنج می‌گردم!"
                        MomentSharer.shareMomentPostcard(
                            context = context,
                            titleFa = "یه لحظه باحال در ${uiState.activeRoom.titleFa}!",
                            quoteFa = quote,
                            coins = uiState.progress.coins,
                            completedCount = uiState.progress.completedMissionIds.size,
                            drawableResId = R.drawable.img_grandma_avatar
                        )
                    },
                    onBack = { viewModel.navigateBack() }
                )

                GameScreen.REWARDS -> RewardsScreen(
                    progress = uiState.progress,
                    canClaimDaily = viewModel.canClaimDailyReward(),
                    onClaimDaily = { viewModel.claimDailyReward() },
                    onBack = { viewModel.navigateBack() }
                )

                GameScreen.SETTINGS -> SettingsScreen(
                    progress = uiState.progress,
                    onToggleMute = { viewModel.toggleMute() },
                    onMusicVolumeChange = { viewModel.setMusicVolume(it) },
                    onSfxVolumeChange = { viewModel.setSfxVolume(it) },
                    onTestSound = { viewModel.testSoundEffects() },
                    onResetProgress = { viewModel.resetProgress() },
                    onBack = { viewModel.navigateBack() }
                )
            }
        }

        // Mission Complete Celebration Modal
        uiState.missionCompletion?.let { result ->
            MissionCompleteDialog(
                result = result,
                onNextMission = { viewModel.dismissMissionCompletionAndContinue(goHome = false) },
                onGoHome = { viewModel.dismissMissionCompletionAndContinue(goHome = true) },
                onShare = {
                    MomentSharer.shareMomentPostcard(
                        context = context,
                        titleFa = "ماموریت «${result.mission.titleFa}» رو تموم کردم!",
                        quoteFa = "با ${result.stars} ستاره در ${result.elapsedSeconds} ثانیه! مادربزرگ کلی ذوق کرد!",
                        coins = uiState.progress.coins,
                        completedCount = uiState.progress.completedMissionIds.size,
                        drawableResId = R.drawable.img_grandma_avatar
                    )
                }
            )
        }

        // Viral Feature: Grandma's Surprise Overlay!
        uiState.activeSurprise?.let { surprise ->
            GrandmaSurpriseDialog(
                surprise = surprise,
                onDismiss = { viewModel.dismissSurprise() },
                onShare = { imgRes ->
                    MomentSharer.shareMomentPostcard(
                        context = context,
                        titleFa = surprise.titleFa,
                        quoteFa = surprise.messageFa,
                        coins = uiState.progress.coins,
                        completedCount = uiState.progress.completedMissionIds.size,
                        drawableResId = imgRes
                    )
                }
            )
        }

        // Floating Toast / Status Banner
        uiState.statusMessage?.let { msg ->
            Surface(
                color = PersianTurquoiseDark,
                shape = androidx.compose.foundation.shape.RoundedCornerShape(18.dp),
                shadowElevation = 8.dp,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .safeDrawingPadding()
                    .padding(bottom = 24.dp, start = 20.dp, end = 20.dp)
            ) {
                Text(
                    text = msg,
                    style = MaterialTheme.typography.labelLarge,
                    color = Color.White,
                    modifier = Modifier.padding(horizontal = 18.dp, vertical = 12.dp)
                )
            }
        }
    }
}
