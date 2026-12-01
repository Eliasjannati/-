package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.VolumeOff
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.GameCatalog
import com.example.model.*
import com.example.ui.components.InteractiveRoomArena
import com.example.ui.theme.*
import com.example.viewmodel.GameUiState

@Composable
fun GameplayScreen(
    uiState: GameUiState,
    onObjectTapped: (RoomObject) -> Unit,
    onRequestHint: () -> Unit,
    onSwitchRoom: (RoomId) -> Unit,
    onToggleMute: () -> Unit,
    onTriggerSurprise: () -> Unit,
    onShareCurrentMoment: () -> Unit,
    onBack: () -> Unit
) {
    BackHandler { onBack() }

    val room = uiState.activeRoom
    val mission = uiState.activeMission
    val roomObjects = GameCatalog.roomObjects.filter { it.roomId == room }

    Scaffold(
        containerColor = WarmCream,
        contentWindowInsets = WindowInsets.safeDrawing
    ) { innerPadding ->
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 12.dp, vertical = 8.dp)
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 680.dp)
            ) {
                // Top HUD Row
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        FilledTonalIconButton(
                            onClick = onBack,
                            colors = IconButtonDefaults.filledTonalIconButtonColors(
                                containerColor = SoftParchment,
                                contentColor = WalnutBrown
                            ),
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("gameplay_back_button")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                contentDescription = "بازگشت"
                            )
                        }
                        Spacer(Modifier.width(8.dp))
                        Surface(
                            color = GoldenCoinLight,
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.border(1.5.dp, GoldenCoin, RoundedCornerShape(50))
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.MonetizationOn,
                                    contentDescription = "سکه",
                                    tint = SaffronOrangeDark,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(Modifier.width(4.dp))
                                Text(
                                    text = "${uiState.progress.coins}",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = WalnutBrown,
                                    fontWeight = FontWeight.ExtraBold
                                )
                            }
                        }
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        FilledTonalIconButton(
                            onClick = onRequestHint,
                            colors = IconButtonDefaults.filledTonalIconButtonColors(
                                containerColor = SaffronOrangeLight,
                                contentColor = SaffronOrangeDark
                            ),
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("gameplay_hint_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Lightbulb,
                                contentDescription = "راهنمایی مادربزرگ"
                            )
                        }

                        FilledTonalIconButton(
                            onClick = onShareCurrentMoment,
                            colors = IconButtonDefaults.filledTonalIconButtonColors(
                                containerColor = PersianTurquoiseLight,
                                contentColor = PersianTurquoiseDark
                            ),
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("gameplay_share_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Share,
                                contentDescription = "اشتراک‌گذاری لحظه"
                            )
                        }

                        FilledTonalIconButton(
                            onClick = onTriggerSurprise,
                            colors = IconButtonDefaults.filledTonalIconButtonColors(
                                containerColor = PomegranateLight,
                                contentColor = PomegranateRed
                            ),
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("gameplay_surprise_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.AutoAwesome,
                                contentDescription = "سورپرایز"
                            )
                        }

                        FilledTonalIconButton(
                            onClick = onToggleMute,
                            colors = IconButtonDefaults.filledTonalIconButtonColors(
                                containerColor = SoftParchment,
                                contentColor = WalnutBrown
                            ),
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("gameplay_mute_button")
                        ) {
                            Icon(
                                imageVector = if (uiState.progress.isMuted) Icons.AutoMirrored.Rounded.VolumeOff else Icons.AutoMirrored.Rounded.VolumeUp,
                                contentDescription = "تغییر صدا"
                            )
                        }
                    }
                }

                Spacer(Modifier.height(8.dp))

                // Active Mission Objective Card
                mission?.let { m ->
                    Surface(
                        color = SoftParchment,
                        shape = RoundedCornerShape(20.dp),
                        shadowElevation = 4.dp,
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.5.dp, PersianTurquoise.copy(alpha = 0.45f), RoundedCornerShape(20.dp))
                    ) {
                        Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = m.titleFa,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = PersianTurquoiseDark,
                                    fontWeight = FontWeight.ExtraBold
                                )

                                // Live Progress Badge
                                val badgeText = when (m.targetType) {
                                    MissionTargetType.COLLECT_WALNUTS ->
                                        "گردو: ${uiState.collectedWalnutIds.size} از ${m.targetIds.size}"
                                    MissionTargetType.MAKE_AND_SERVE_TEA ->
                                        if (uiState.teaPouredForMission) "مرحله ۲ از ۲: سینی چای" else "مرحله ۱ از ۲: سماور"
                                    MissionTargetType.FIND_ITEM ->
                                        room.titleFa
                                }
                                Surface(
                                    color = SaffronOrangeLight,
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Text(
                                        text = badgeText,
                                        style = MaterialTheme.typography.labelMedium,
                                        color = SaffronOrangeDark,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }
                            }
                            Spacer(Modifier.height(3.dp))
                            Text(
                                text = m.descriptionFa,
                                style = MaterialTheme.typography.bodyMedium,
                                color = WalnutBrown
                            )
                        }
                    }
                }

                // Hint Banner if requested
                AnimatedVisibility(visible = uiState.hintBannerText != null) {
                    uiState.hintBannerText?.let { hint ->
                        Surface(
                            color = GoldenCoinLight,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 6.dp)
                                .border(1.dp, GoldenCoin, RoundedCornerShape(14.dp))
                        ) {
                            Text(
                                text = "راهنمای مادربزرگ: $hint",
                                style = MaterialTheme.typography.labelLarge,
                                color = WalnutBrown,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
                            )
                        }
                    }
                }

                Spacer(Modifier.height(8.dp))

                // Interactive 2.5D Room Canvas Arena
                InteractiveRoomArena(
                    roomId = room,
                    objects = roomObjects,
                    revealedHiddenIds = uiState.revealedHiddenObjectIds,
                    collectedWalnutIds = uiState.collectedWalnutIds,
                    teaPoured = uiState.teaPouredForMission,
                    hintObjectId = uiState.hintObjectId,
                    activeBubble = uiState.activeBubble,
                    lastTappedObjectId = uiState.lastTappedObjectId,
                    lastTapNonce = uiState.lastTapNonce,
                    coinBursts = uiState.coinBursts,
                    onObjectTapped = onObjectTapped,
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                )

                Spacer(Modifier.height(8.dp))

                // Bottom Room Switcher Strip
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState())
                        .padding(vertical = 2.dp)
                ) {
                    RoomId.entries.forEach { r ->
                        val unlocked = r in uiState.progress.unlockedRooms
                        val selected = r == room
                        FilterChip(
                            selected = selected,
                            onClick = { onSwitchRoom(r) },
                            enabled = unlocked,
                            label = {
                                Text(
                                    text = if (unlocked) r.badgeText else "${r.badgeText} 🔒",
                                    style = MaterialTheme.typography.labelMedium
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = PersianTurquoise,
                                selectedLabelColor = Color.White,
                                containerColor = SoftParchment,
                                labelColor = WalnutBrown
                            ),
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("switch_room_${r.name}")
                        )
                    }
                }
            }
        }
    }
}
