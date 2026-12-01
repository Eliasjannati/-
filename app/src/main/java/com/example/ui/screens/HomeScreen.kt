package com.example.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeOff
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.GameCatalog
import com.example.model.GameProgress
import com.example.ui.theme.*
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun HomeScreen(
    progress: GameProgress,
    canClaimDaily: Boolean,
    onStartPlay: () -> Unit,
    onContinueMap: () -> Unit,
    onOpenRewards: () -> Unit,
    onOpenSettings: () -> Unit,
    onToggleMute: () -> Unit,
    onTriggerSurprise: () -> Unit
) {
    val infiniteTransition = rememberInfiniteTransition(label = "home_bg")
    val floatPhase by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 6.283f,
        animationSpec = infiniteRepeatable(
            animation = tween(9000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "float_phase"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(WarmCream, Color(0xFFFFF0DB), WarmCreamDark)
                )
            )
    ) {
        // Subtle Animated Background Motes & Jasmine Petals
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            drawCircle(
                color = PersianTurquoise.copy(alpha = 0.08f),
                radius = w * 0.36f,
                center = Offset(
                    w * 0.14f + sin(floatPhase) * 18f,
                    h * 0.14f + cos(floatPhase) * 14f
                )
            )
            drawCircle(
                color = SaffronOrange.copy(alpha = 0.09f),
                radius = w * 0.30f,
                center = Offset(
                    w * 0.88f + cos(floatPhase) * 20f,
                    h * 0.42f + sin(floatPhase) * 18f
                )
            )
            for (i in 0..7) {
                val px = w * ((i * 0.14f + 0.06f) % 1f) + sin(floatPhase + i) * 14f
                val py = h * ((i * 0.13f + 0.10f) % 1f) + cos(floatPhase + i * 0.8f) * 16f
                drawCircle(
                    color = if (i % 2 == 0) GoldenCoin.copy(alpha = 0.18f) else PersianTurquoise.copy(alpha = 0.14f),
                    radius = (6 + (i % 3) * 4).toFloat(),
                    center = Offset(px, py)
                )
            }
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 14.dp)
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.widthIn(max = 560.dp)
            ) {
                // Top Bar: Coins + Mute + Surprise Trigger
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Surface(
                        color = GoldenCoinLight,
                        shape = RoundedCornerShape(50),
                        shadowElevation = 3.dp,
                        modifier = Modifier.border(1.5.dp, GoldenCoin, RoundedCornerShape(50))
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.MonetizationOn,
                                contentDescription = "سکه‌ها",
                                tint = SaffronOrangeDark,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(Modifier.width(6.dp))
                            Text(
                                text = "${progress.coins} سکه",
                                style = MaterialTheme.typography.titleMedium,
                                color = WalnutBrown,
                                fontWeight = FontWeight.ExtraBold
                            )
                        }
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        FilledTonalIconButton(
                            onClick = onTriggerSurprise,
                            colors = IconButtonDefaults.filledTonalIconButtonColors(
                                containerColor = SaffronOrangeLight,
                                contentColor = SaffronOrangeDark
                            ),
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("home_surprise_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.AutoAwesome,
                                contentDescription = "سورپرایز مادربزرگ"
                            )
                        }

                        FilledTonalIconButton(
                            onClick = onToggleMute,
                            colors = IconButtonDefaults.filledTonalIconButtonColors(
                                containerColor = PersianTurquoiseLight,
                                contentColor = PersianTurquoiseDark
                            ),
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("home_mute_button")
                        ) {
                            Icon(
                                imageVector = if (progress.isMuted) Icons.AutoMirrored.Rounded.VolumeOff else Icons.AutoMirrored.Rounded.VolumeUp,
                                contentDescription = if (progress.isMuted) "بی‌صدا" else "صدا روشن"
                            )
                        }
                    }
                }

                Spacer(Modifier.height(10.dp))

                // Hero Iranian House Card + Cute Grandma Character
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(172.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(24.dp),
                        shadowElevation = 8.dp,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(152.dp)
                            .border(3.dp, PersianTurquoise, RoundedCornerShape(24.dp))
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.img_grandma_house_hero),
                            contentDescription = "خانه ایرانی مادربزرگ",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                    }

                    // Overlapping Grandma Avatar & Greeting Bubble
                    Row(
                        verticalAlignment = Alignment.Bottom,
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(horizontal = 10.dp)
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.img_grandma_avatar),
                            contentDescription = "شخصیت مادربزرگ",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(68.dp)
                                .shadow(8.dp, CircleShape)
                                .clip(CircleShape)
                                .border(3.dp, SaffronOrange, CircleShape)
                        )
                        Spacer(Modifier.width(8.dp))
                        Surface(
                            color = SoftParchment,
                            shape = RoundedCornerShape(16.dp),
                            shadowElevation = 6.dp,
                            modifier = Modifier
                                .padding(bottom = 6.dp)
                                .border(1.5.dp, SaffronOrange.copy(alpha = 0.5f), RoundedCornerShape(16.dp))
                        ) {
                            Text(
                                text = "سلام ننه! بیا ببین تو خونه چی قایم کردم!",
                                style = MaterialTheme.typography.labelMedium,
                                color = WalnutBrown,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                            )
                        }
                    }
                }

                Spacer(Modifier.height(8.dp))

                // Game Title & Progress Summary
                Text(
                    text = "خونه مادر بزرگ",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.ExtraBold,
                    color = WalnutBrown,
                    textAlign = TextAlign.Center
                )

                Spacer(Modifier.height(2.dp))

                val completedCount = progress.completedMissionIds.size
                val totalCount = GameCatalog.missions.size
                Text(
                    text = "ماموریت‌ها: $completedCount از $totalCount  •  کلکسیون: ${progress.collectedItemIds.size} از ${GameCatalog.collectibles.size}",
                    style = MaterialTheme.typography.labelMedium,
                    color = WarmTaupe,
                    textAlign = TextAlign.Center
                )

                Spacer(Modifier.height(12.dp))

                // Primary Action Button: شروع بازی
                Button(
                    onClick = onStartPlay,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = SaffronOrange,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(20.dp),
                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 6.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .testTag("home_play_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.PlayArrow,
                        contentDescription = null,
                        modifier = Modifier.size(26.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = "شروع بازی",
                        style = MaterialTheme.typography.titleLarge
                    )
                }

                Spacer(Modifier.height(8.dp))

                // Secondary Action Button: ادامه بازی (نقشه اتاق‌ها)
                Button(
                    onClick = onContinueMap,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = PersianTurquoise,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(18.dp),
                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("home_continue_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.MeetingRoom,
                        contentDescription = null,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = "ادامه بازی",
                        style = MaterialTheme.typography.titleMedium
                    )
                }

                Spacer(Modifier.height(8.dp))

                // Bottom Duo: مجموعه جوایز & تنظیمات
                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    ElevatedButton(
                        onClick = onOpenRewards,
                        colors = ButtonDefaults.elevatedButtonColors(
                            containerColor = SoftParchment,
                            contentColor = WalnutBrown
                        ),
                        shape = RoundedCornerShape(18.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("home_rewards_button")
                    ) {
                        Box {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Rounded.CardGiftcard,
                                    contentDescription = null,
                                    tint = SaffronOrange,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(Modifier.width(6.dp))
                                Text(
                                    text = "مجموعه جوایز",
                                    style = MaterialTheme.typography.labelLarge
                                )
                            }
                            if (canClaimDaily) {
                                Box(
                                    modifier = Modifier
                                        .size(10.dp)
                                        .align(Alignment.TopEnd)
                                        .offset(x = 4.dp, y = (-2).dp)
                                        .background(PomegranateRed, CircleShape)
                                )
                            }
                        }
                    }

                    ElevatedButton(
                        onClick = onOpenSettings,
                        colors = ButtonDefaults.elevatedButtonColors(
                            containerColor = SoftParchment,
                            contentColor = WalnutBrown
                        ),
                        shape = RoundedCornerShape(18.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("home_settings_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Settings,
                            contentDescription = null,
                            tint = PersianTurquoise,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(
                            text = "تنظیمات",
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }

                Spacer(Modifier.height(8.dp))
            }
        }
    }
}
