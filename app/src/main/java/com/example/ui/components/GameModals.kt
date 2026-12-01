package com.example.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.example.R
import com.example.model.GrandmaSurprise
import com.example.model.MissionCompletionResult
import com.example.model.SurpriseVisual
import com.example.ui.theme.*

@Composable
fun GrandmaSurpriseDialog(
    surprise: GrandmaSurprise,
    onDismiss: () -> Unit,
    onShare: (Int) -> Unit
) {
    val imageRes = when (surprise.visual) {
        SurpriseVisual.NAUGHTY_CAT -> R.drawable.img_naughty_cat
        SurpriseVisual.GRANDMA_WISDOM -> R.drawable.img_grandma_avatar
        else -> R.drawable.img_grandma_surprised
    }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(28.dp),
            color = SoftParchment,
            shadowElevation = 14.dp,
            modifier = Modifier
                .fillMaxWidth()
                .border(3.dp, SaffronOrange, RoundedCornerShape(28.dp))
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .padding(18.dp)
            ) {
                Surface(
                    color = SaffronOrangeLight,
                    shape = RoundedCornerShape(50),
                    modifier = Modifier.padding(bottom = 10.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.AutoAwesome,
                            contentDescription = null,
                            tint = SaffronOrangeDark,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(
                            text = "سورپرایز مادربزرگ!",
                            style = MaterialTheme.typography.labelLarge,
                            color = SaffronOrangeDark
                        )
                    }
                }

                Image(
                    painter = painterResource(id = imageRes),
                    contentDescription = surprise.titleFa,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(136.dp)
                        .clip(RoundedCornerShape(22.dp))
                        .border(2.dp, PersianTurquoise.copy(alpha = 0.4f), RoundedCornerShape(22.dp))
                )

                Spacer(Modifier.height(12.dp))

                Text(
                    text = surprise.titleFa,
                    style = MaterialTheme.typography.headlineSmall,
                    color = WalnutBrown,
                    textAlign = TextAlign.Center
                )

                Spacer(Modifier.height(8.dp))

                Surface(
                    color = WarmCream,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = surprise.messageFa,
                        style = MaterialTheme.typography.bodyMedium,
                        color = WalnutBrown,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(12.dp)
                    )
                }

                Spacer(Modifier.height(10.dp))

                Surface(
                    color = GoldenCoinLight,
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text(
                        text = "+${surprise.bonusCoins} سکه هدیه!",
                        style = MaterialTheme.typography.titleMedium,
                        color = WalnutBrown,
                        fontWeight = FontWeight.ExtraBold,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                    )
                }

                Spacer(Modifier.height(14.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    OutlinedButton(
                        onClick = { onShare(imageRes) },
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("surprise_share_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Share,
                            contentDescription = "اشتراک‌گذاری",
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text("اشتراک‌گذاری")
                    }

                    Button(
                        onClick = onDismiss,
                        colors = ButtonDefaults.buttonColors(containerColor = PersianTurquoise),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("surprise_claim_button")
                    ) {
                        Text("ایول ننه!")
                    }
                }
            }
        }
    }
}

@Composable
fun MissionCompleteDialog(
    result: MissionCompletionResult,
    onNextMission: () -> Unit,
    onGoHome: () -> Unit,
    onShare: () -> Unit
) {
    Dialog(onDismissRequest = {}) {
        Surface(
            shape = RoundedCornerShape(28.dp),
            color = SoftParchment,
            shadowElevation = 16.dp,
            modifier = Modifier
                .fillMaxWidth()
                .border(3.dp, PersianTurquoise, RoundedCornerShape(28.dp))
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp)
            ) {
                Text(
                    text = "آفرین! ماموریت انجام شد!",
                    style = MaterialTheme.typography.titleLarge,
                    color = PersianTurquoiseDark,
                    textAlign = TextAlign.Center
                )

                Spacer(Modifier.height(4.dp))

                Text(
                    text = result.mission.titleFa,
                    style = MaterialTheme.typography.titleMedium,
                    color = WalnutBrown,
                    textAlign = TextAlign.Center
                )

                Spacer(Modifier.height(8.dp))

                // Stars Row
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    for (i in 1..3) {
                        Icon(
                            imageVector = Icons.Rounded.Star,
                            contentDescription = null,
                            tint = if (i <= result.stars) GoldenCoin else SoftOutline,
                            modifier = Modifier.size(if (i == 2) 38.dp else 30.dp)
                        )
                    }
                }

                Spacer(Modifier.height(8.dp))

                // Earned Coins Pill
                Surface(
                    color = GoldenCoinLight,
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text(
                        text = "+${result.earnedCoins} سکه جایزه  •  ${result.elapsedSeconds} ثانیه",
                        style = MaterialTheme.typography.labelLarge,
                        color = WalnutBrown,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }

                // Collectible Unlocked Card
                result.unlockedCollectible?.let { col ->
                    Spacer(Modifier.height(10.dp))
                    Surface(
                        color = PersianTurquoiseLight,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(8.dp)
                        ) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .size(44.dp)
                                    .background(SoftParchment, CircleShape)
                            ) {
                                ObjectArtwork(visualType = col.visualType, size = 34.dp)
                            }
                            Spacer(Modifier.width(10.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "کلکسیون نوستالژیک جدید!",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = PersianTurquoiseDark
                                )
                                Text(
                                    text = col.nameFa,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = WalnutBrown
                                )
                            }
                        }
                    }
                }

                if (result.newlyUnlockedBadges.isNotEmpty()) {
                    Spacer(Modifier.height(8.dp))
                    Surface(
                        color = SaffronOrangeLight,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "نشان جدید: ${result.newlyUnlockedBadges.joinToString("، ") { it.titleFa }}",
                            style = MaterialTheme.typography.labelMedium,
                            color = SaffronOrangeDark,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(8.dp)
                        )
                    }
                }

                Spacer(Modifier.height(14.dp))

                Button(
                    onClick = onNextMission,
                    colors = ButtonDefaults.buttonColors(containerColor = SaffronOrange),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("mission_next_button")
                ) {
                    Text(
                        text = "ماموریت بعدی",
                        style = MaterialTheme.typography.labelLarge
                    )
                }

                Spacer(Modifier.height(8.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    OutlinedButton(
                        onClick = onShare,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("mission_share_button")
                    ) {
                        Icon(Icons.Rounded.Share, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("اشتراک‌گذاری")
                    }

                    TextButton(
                        onClick = onGoHome,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("mission_home_button")
                    ) {
                        Text("منوی اصلی", color = WarmTaupe)
                    }
                }
            }
        }
    }
}
