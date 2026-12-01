package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.LockOpen
import androidx.compose.material.icons.rounded.MonetizationOn
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.GameCatalog
import com.example.model.GameProgress
import com.example.model.ObjectVisualType
import com.example.model.RoomId
import com.example.ui.components.ObjectArtwork
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RoomMapScreen(
    progress: GameProgress,
    onSelectRoom: (RoomId) -> Unit,
    onUnlockRoom: (RoomId) -> Unit,
    onBack: () -> Unit
) {
    BackHandler { onBack() }

    Scaffold(
        containerColor = WarmCream,
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "اتاق‌های خونه مادربزرگ",
                        style = MaterialTheme.typography.titleLarge,
                        color = WalnutBrown
                    )
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("room_map_back")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "بازگشت",
                            tint = WalnutBrown
                        )
                    }
                },
                actions = {
                    Surface(
                        color = GoldenCoinLight,
                        shape = RoundedCornerShape(50),
                        modifier = Modifier.padding(end = 12.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.MonetizationOn,
                                contentDescription = null,
                                tint = SaffronOrangeDark,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(Modifier.width(4.dp))
                            Text(
                                text = "${progress.coins}",
                                style = MaterialTheme.typography.labelLarge,
                                color = WalnutBrown
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = WarmCream)
            )
        }
    ) { innerPadding ->
        LazyColumn(
            contentPadding = PaddingValues(
                start = 16.dp,
                end = 16.dp,
                top = innerPadding.calculateTopPadding() + 8.dp,
                bottom = innerPadding.calculateBottomPadding() + 20.dp
            ),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxSize()
        ) {
            items(RoomId.entries) { room ->
                val isUnlocked = room in progress.unlockedRooms
                val roomMissions = GameCatalog.missions.filter { it.roomId == room }
                val completedInRoom = roomMissions.count { it.id in progress.completedMissionIds }
                val previewType = when (room) {
                    RoomId.LIVING_ROOM -> ObjectVisualType.SOFA_CUSHION
                    RoomId.KITCHEN -> ObjectVisualType.SAMOVAR
                    RoomId.BEDROOM -> ObjectVisualType.PATCHWORK_BED
                    RoomId.COURTYARD -> ObjectVisualType.TURQUOISE_POOL
                    RoomId.STORAGE -> ObjectVisualType.COPPER_LANTERN
                }

                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = if (isUnlocked) SoftParchment else WarmCreamDark,
                    shadowElevation = if (isUnlocked) 5.dp else 1.dp,
                    modifier = Modifier
                        .widthIn(max = 600.dp)
                        .fillMaxWidth()
                        .border(
                            width = 2.dp,
                            color = if (isUnlocked) PersianTurquoise.copy(alpha = 0.45f) else SoftOutline,
                            shape = RoundedCornerShape(24.dp)
                        )
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(76.dp)
                                .background(
                                    color = if (isUnlocked) PersianTurquoiseLight else SoftParchment,
                                    shape = RoundedCornerShape(20.dp)
                                )
                        ) {
                            ObjectArtwork(visualType = previewType, size = 60.dp)
                            if (!isUnlocked) {
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier
                                        .size(30.dp)
                                        .align(Alignment.TopEnd)
                                        .background(SaffronOrange, CircleShape)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Lock,
                                        contentDescription = "قفل",
                                        tint = Color.White,
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                            }
                        }

                        Spacer(Modifier.width(14.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = room.titleFa,
                                style = MaterialTheme.typography.titleLarge,
                                color = WalnutBrown
                            )
                            Spacer(Modifier.height(2.dp))
                            Text(
                                text = room.subtitleFa,
                                style = MaterialTheme.typography.bodyMedium,
                                color = WarmTaupe
                            )
                            Spacer(Modifier.height(6.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Rounded.Star,
                                    contentDescription = null,
                                    tint = GoldenCoin,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(Modifier.width(4.dp))
                                Text(
                                    text = "ماموریت‌ها: $completedInRoom از ${roomMissions.size}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = PersianTurquoiseDark
                                )
                            }
                        }

                        Spacer(Modifier.width(10.dp))

                        if (isUnlocked) {
                            Button(
                                onClick = { onSelectRoom(room) },
                                colors = ButtonDefaults.buttonColors(containerColor = PersianTurquoise),
                                shape = RoundedCornerShape(16.dp),
                                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp),
                                modifier = Modifier
                                    .defaultMinSize(minHeight = 48.dp)
                                    .testTag("room_enter_${room.name}")
                            ) {
                                Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(4.dp))
                                Text(
                                    text = if (completedInRoom < roomMissions.size) "ورود" else "شکار آزاد",
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        } else {
                            Button(
                                onClick = { onUnlockRoom(room) },
                                colors = ButtonDefaults.buttonColors(containerColor = SaffronOrange),
                                shape = RoundedCornerShape(16.dp),
                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 10.dp),
                                modifier = Modifier
                                    .defaultMinSize(minHeight = 48.dp)
                                    .testTag("room_unlock_${room.name}")
                            ) {
                                Icon(Icons.Rounded.LockOpen, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(Modifier.width(4.dp))
                                Text("${room.unlockCost} سکه", fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }
    }
}
