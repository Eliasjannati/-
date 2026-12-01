package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.GameCatalog
import com.example.model.CollectibleItem
import com.example.model.GameProgress
import com.example.ui.components.ObjectArtwork
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RewardsScreen(
    progress: GameProgress,
    canClaimDaily: Boolean,
    onClaimDaily: () -> Unit,
    onBack: () -> Unit
) {
    BackHandler { onBack() }

    var selectedTab by remember { mutableIntStateOf(0) }
    var selectedCollectible by remember { mutableStateOf<CollectibleItem?>(null) }

    val tabs = listOf("جایزه روزانه", "کلکسیون", "نشان‌ها", "فامیلی")

    Scaffold(
        containerColor = WarmCream,
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "مجموعه جوایز",
                        style = MaterialTheme.typography.titleLarge,
                        color = WalnutBrown
                    )
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("rewards_back_button")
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
                            Icon(Icons.Rounded.MonetizationOn, contentDescription = null, tint = SaffronOrangeDark, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("${progress.coins}", style = MaterialTheme.typography.labelLarge, color = WalnutBrown)
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = WarmCream)
            )
        }
    ) { innerPadding ->
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = 640.dp)
                    .fillMaxSize()
            ) {
                PrimaryTabRow(
                    selectedTabIndex = selectedTab,
                    containerColor = WarmCream,
                    contentColor = PersianTurquoiseDark
                ) {
                    tabs.forEachIndexed { idx, title ->
                        Tab(
                            selected = selectedTab == idx,
                            onClick = { selectedTab = idx },
                            text = {
                                Text(
                                    text = title,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = if (selectedTab == idx) FontWeight.ExtraBold else FontWeight.Medium
                                )
                            },
                            modifier = Modifier.testTag("rewards_tab_$idx")
                        )
                    }
                }

                when (selectedTab) {
                    0 -> DailyRewardsTab(
                        progress = progress,
                        canClaimDaily = canClaimDaily,
                        onClaimDaily = onClaimDaily
                    )
                    1 -> CollectiblesTab(
                        progress = progress,
                        onItemClick = { selectedCollectible = it }
                    )
                    2 -> BadgesTab(progress = progress)
                    3 -> LeaderboardTab(progress = progress)
                }
            }
        }
    }

    selectedCollectible?.let { item ->
        val owned = item.id in progress.collectedItemIds
        AlertDialog(
            onDismissRequest = { selectedCollectible = null },
            containerColor = SoftParchment,
            title = {
                Text(
                    text = if (owned) item.nameFa else "شیء هنوز پیدا نشده!",
                    style = MaterialTheme.typography.titleLarge,
                    color = WalnutBrown
                )
            },
            text = {
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                    ObjectArtwork(visualType = item.visualType, size = 84.dp)
                    Spacer(Modifier.height(10.dp))
                    Text(
                        text = if (owned) item.storyFa else "توی اتاق‌های خونه مادربزرگ دنبالش بگرد تا به کلکسیونت اضافه بشه!",
                        style = MaterialTheme.typography.bodyMedium,
                        color = WarmTaupe,
                        textAlign = TextAlign.Center
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = { selectedCollectible = null },
                    colors = ButtonDefaults.buttonColors(containerColor = PersianTurquoise)
                ) {
                    Text("باشه")
                }
            }
        )
    }
}

@Composable
private fun DailyRewardsTab(
    progress: GameProgress,
    canClaimDaily: Boolean,
    onClaimDaily: () -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            Surface(
                color = SaffronOrangeLight,
                shape = RoundedCornerShape(24.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(2.dp, SaffronOrange, RoundedCornerShape(24.dp))
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.padding(18.dp)
                ) {
                    Text(
                        text = "عیدی و جایزه روزانه مادربزرگ",
                        style = MaterialTheme.typography.titleLarge,
                        color = SaffronOrangeDark
                    )
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text = if (canClaimDaily) "امروز یه هدیه خوشمزه برات کنار گذاشته!" else "امروز جایزه‌ت رو گرفتی! فردا دوباره سر بزن ننه.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = WalnutBrown,
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(14.dp))
                    Button(
                        onClick = onClaimDaily,
                        enabled = canClaimDaily,
                        colors = ButtonDefaults.buttonColors(containerColor = SaffronOrange),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .testTag("claim_daily_reward_button")
                    ) {
                        Icon(Icons.Rounded.CardGiftcard, contentDescription = null)
                        Spacer(Modifier.width(8.dp))
                        Text(if (canClaimDaily) "دریافت جایزه امروز" else "دریافت شده ✓")
                    }
                }
            }
        }

        items(GameCatalog.dailyRewards) { (day, coins) ->
            val claimed = day <= progress.dailyStreak
            val isNext = canClaimDaily && day == (progress.dailyStreak % 7) + 1
            Surface(
                color = if (isNext) GoldenCoinLight else SoftParchment,
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        width = if (isNext) 2.dp else 1.dp,
                        color = if (isNext) GoldenCoin else SoftOutline,
                        shape = RoundedCornerShape(18.dp)
                    )
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp)
                ) {
                    Text(
                        text = "روز $day",
                        style = MaterialTheme.typography.titleMedium,
                        color = WalnutBrown
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "+$coins سکه",
                            style = MaterialTheme.typography.labelLarge,
                            color = SaffronOrangeDark
                        )
                        Spacer(Modifier.width(10.dp))
                        Icon(
                            imageVector = if (claimed) Icons.Rounded.CheckCircle else Icons.Rounded.Schedule,
                            contentDescription = null,
                            tint = if (claimed) PistachioGreen else WarmTaupe
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CollectiblesTab(
    progress: GameProgress,
    onItemClick: (CollectibleItem) -> Unit
) {
    LazyVerticalGrid(
        columns = GridCells.Adaptive(minSize = 140.dp),
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        items(GameCatalog.collectibles) { item ->
            val owned = item.id in progress.collectedItemIds
            Surface(
                color = if (owned) SoftParchment else WarmCreamDark,
                shape = RoundedCornerShape(20.dp),
                shadowElevation = if (owned) 4.dp else 0.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        width = 1.5.dp,
                        color = if (owned) PersianTurquoise.copy(alpha = 0.5f) else SoftOutline,
                        shape = RoundedCornerShape(20.dp)
                    )
                    .clickable { onItemClick(item) }
                    .testTag("collectible_${item.id}")
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.padding(14.dp)
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(68.dp)
                            .background(
                                color = if (owned) PersianTurquoiseLight else SoftParchment,
                                shape = CircleShape
                            )
                    ) {
                        if (owned) {
                            ObjectArtwork(visualType = item.visualType, size = 54.dp)
                        } else {
                            Icon(
                                imageVector = Icons.Rounded.HelpOutline,
                                contentDescription = "قفل",
                                tint = WarmTaupe,
                                modifier = Modifier.size(32.dp)
                            )
                        }
                    }
                    Spacer(Modifier.height(10.dp))
                    Text(
                        text = if (owned) item.nameFa else "؟؟؟",
                        style = MaterialTheme.typography.titleMedium,
                        color = WalnutBrown,
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(4.dp))
                    Surface(
                        color = if (owned) SaffronOrangeLight else SoftOutline.copy(alpha = 0.4f),
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = item.rarityFa,
                            style = MaterialTheme.typography.labelSmall,
                            color = if (owned) SaffronOrangeDark else WarmTaupe,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun BadgesTab(progress: GameProgress) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        items(GameCatalog.badges) { badge ->
            val unlocked = badge.id in progress.unlockedBadgeIds
            val currentCount = when (badge.id) {
                "b_first_mission" -> progress.completedMissionIds.size.coerceAtMost(1)
                "b_tapper" -> progress.totalObjectsTapped.coerceAtMost(badge.targetCount)
                "b_tea_master" -> if (progress.totalTeaPoured > 0 || "m3_tea" in progress.completedMissionIds) 1 else 0
                "b_walnut_hunter" -> progress.totalWalnutsFound.coerceAtMost(badge.targetCount)
                "b_surprise_fan" -> progress.totalSurprisesTriggered.coerceAtMost(badge.targetCount)
                "b_explorer" -> progress.unlockedRooms.size.coerceAtMost(badge.targetCount)
                "b_collector" -> progress.collectedItemIds.size.coerceAtMost(badge.targetCount)
                "b_grandmaster" -> progress.completedMissionIds.size.coerceAtMost(badge.targetCount)
                else -> 0
            }
            val ratio = (currentCount.toFloat() / badge.targetCount.toFloat()).coerceIn(0f, 1f)

            Surface(
                color = if (unlocked) PistachioLight else SoftParchment,
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        width = 1.5.dp,
                        color = if (unlocked) PistachioGreen else SoftOutline,
                        shape = RoundedCornerShape(20.dp)
                    )
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(14.dp)
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(52.dp)
                            .background(
                                color = if (unlocked) PistachioGreen else WarmCreamDark,
                                shape = CircleShape
                            )
                    ) {
                        Icon(
                            imageVector = if (unlocked) Icons.Rounded.EmojiEvents else Icons.Rounded.Lock,
                            contentDescription = null,
                            tint = if (unlocked) Color.White else WarmTaupe
                        )
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = badge.titleFa,
                            style = MaterialTheme.typography.titleMedium,
                            color = WalnutBrown
                        )
                        Text(
                            text = badge.descriptionFa,
                            style = MaterialTheme.typography.bodyMedium,
                            color = WarmTaupe
                        )
                        Spacer(Modifier.height(6.dp))
                        LinearProgressIndicator(
                            progress = { ratio },
                            color = if (unlocked) PistachioGreen else PersianTurquoise,
                            trackColor = SoftOutline.copy(alpha = 0.4f),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                        )
                    }
                    Spacer(Modifier.width(10.dp))
                    Surface(
                        color = GoldenCoinLight,
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            text = "+${badge.rewardCoins}",
                            style = MaterialTheme.typography.labelLarge,
                            color = SaffronOrangeDark,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun LeaderboardTab(progress: GameProgress) {
    val entries = GameCatalog.buildFamilyLeaderboard(progress.totalScore)
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        items(entries.indices.toList()) { idx ->
            val entry = entries[idx]
            Surface(
                color = if (entry.isPlayer) PersianTurquoiseLight else SoftParchment,
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        width = if (entry.isPlayer) 2.dp else 1.dp,
                        color = if (entry.isPlayer) PersianTurquoise else SoftOutline,
                        shape = RoundedCornerShape(18.dp)
                    )
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(14.dp)
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(40.dp)
                            .background(
                                color = if (idx == 0) GoldenCoin else WarmCreamDark,
                                shape = CircleShape
                            )
                    ) {
                        Text(
                            text = "${idx + 1}",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.ExtraBold,
                            color = WalnutBrown
                        )
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = entry.nameFa,
                            style = MaterialTheme.typography.titleMedium,
                            color = WalnutBrown
                        )
                        Text(
                            text = entry.titleFa,
                            style = MaterialTheme.typography.bodyMedium,
                            color = WarmTaupe
                        )
                    }
                    Text(
                        text = "${entry.score} امتیاز",
                        style = MaterialTheme.typography.titleMedium,
                        color = PersianTurquoiseDark,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }
        }
    }
}
