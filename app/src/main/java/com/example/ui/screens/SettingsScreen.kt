package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.VolumeOff
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.model.GameProgress
import com.example.ui.theme.*
import kotlin.math.roundToInt

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    progress: GameProgress,
    onToggleMute: () -> Unit,
    onMusicVolumeChange: (Float) -> Unit,
    onSfxVolumeChange: (Float) -> Unit,
    onTestSound: () -> Unit,
    onResetProgress: () -> Unit,
    onBack: () -> Unit
) {
    BackHandler { onBack() }

    var showResetConfirm by remember { mutableStateOf(false) }

    Scaffold(
        containerColor = WarmCream,
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "تنظیمات و راهنما",
                        style = MaterialTheme.typography.titleLarge,
                        color = WalnutBrown
                    )
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("settings_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "بازگشت",
                            tint = WalnutBrown
                        )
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
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(14.dp),
                modifier = Modifier.widthIn(max = 580.dp)
            ) {
                // Sound Controls Card
                Surface(
                    color = SoftParchment,
                    shape = RoundedCornerShape(24.dp),
                    shadowElevation = 4.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.5.dp, PersianTurquoise.copy(alpha = 0.4f), RoundedCornerShape(24.dp))
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Text(
                            text = "تنظیمات صدا و موسیقی",
                            style = MaterialTheme.typography.titleLarge,
                            color = PersianTurquoiseDark
                        )

                        Spacer(Modifier.height(12.dp))

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = if (progress.isMuted) Icons.AutoMirrored.Rounded.VolumeOff else Icons.AutoMirrored.Rounded.VolumeUp,
                                    contentDescription = null,
                                    tint = SaffronOrangeDark
                                )
                                Spacer(Modifier.width(10.dp))
                                Text(
                                    text = "قطع کامل صدا",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = WalnutBrown
                                )
                            }
                            Switch(
                                checked = progress.isMuted,
                                onCheckedChange = { onToggleMute() },
                                modifier = Modifier.testTag("settings_mute_switch")
                            )
                        }

                        Spacer(Modifier.height(12.dp))

                        Text(
                            text = "صدای موسیقی و محیط خونه (${(progress.musicVolume * 100).roundToInt()}٪)",
                            style = MaterialTheme.typography.bodyMedium,
                            color = WalnutBrown
                        )
                        Slider(
                            value = progress.musicVolume,
                            onValueChange = onMusicVolumeChange,
                            enabled = !progress.isMuted,
                            colors = SliderDefaults.colors(
                                thumbColor = PersianTurquoise,
                                activeTrackColor = PersianTurquoise
                            )
                        )

                        Spacer(Modifier.height(6.dp))

                        Text(
                            text = "صدای افکت‌ها و تعاملات (${(progress.sfxVolume * 100).roundToInt()}٪)",
                            style = MaterialTheme.typography.bodyMedium,
                            color = WalnutBrown
                        )
                        Slider(
                            value = progress.sfxVolume,
                            onValueChange = onSfxVolumeChange,
                            enabled = !progress.isMuted,
                            colors = SliderDefaults.colors(
                                thumbColor = SaffronOrange,
                                activeTrackColor = SaffronOrange
                            )
                        )

                        Spacer(Modifier.height(8.dp))

                        OutlinedButton(
                            onClick = onTestSound,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("settings_test_sound")
                        ) {
                            Icon(Icons.Rounded.MusicNote, contentDescription = null)
                            Spacer(Modifier.width(6.dp))
                            Text("تست صدا")
                        }
                    }
                }

                // Quick 10-Second How to Play Card
                Surface(
                    color = SoftParchment,
                    shape = RoundedCornerShape(24.dp),
                    shadowElevation = 3.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, SoftOutline, RoundedCornerShape(24.dp))
                ) {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.padding(18.dp)
                    ) {
                        Text(
                            text = "چطور بازی کنیم؟",
                            style = MaterialTheme.typography.titleLarge,
                            color = SaffronOrangeDark
                        )
                        Text(
                            text = "۱. روی وسایل داخل اتاق بزن تا واکنش بامزه ببینی و چیزهای قایم‌شده رو پیدا کنی!",
                            style = MaterialTheme.typography.bodyMedium,
                            color = WalnutBrown
                        )
                        Text(
                            text = "۲. بعضی چیزها زیر پشتی، توی کابینت یا داخل صندوقچه قایم شدن؛ اول اون‌ها رو باز کن!",
                            style = MaterialTheme.typography.bodyMedium,
                            color = WalnutBrown
                        )
                        Text(
                            text = "۳. با سکه‌هایی که می‌گیری اتاق‌های جدید رو باز کن و سورپرایزهای مادربزرگ رو با دوستانت به اشتراک بذار!",
                            style = MaterialTheme.typography.bodyMedium,
                            color = WalnutBrown
                        )
                    }
                }

                // Reset Progress Button
                OutlinedButton(
                    onClick = { showResetConfirm = true },
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = PomegranateRed),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("settings_reset_button")
                ) {
                    Icon(Icons.Rounded.RestartAlt, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("شروع مجدد و پاک کردن پیشرفت")
                }
            }
        }
    }

    if (showResetConfirm) {
        AlertDialog(
            onDismissRequest = { showResetConfirm = false },
            containerColor = SoftParchment,
            title = { Text("مطمئنی ننه؟", color = WalnutBrown) },
            text = {
                Text(
                    "تمام سکه‌ها، اتاق‌های بازشده و کلکسیونت به حالت اول برمی‌گرده.",
                    color = WarmTaupe
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        showResetConfirm = false
                        onResetProgress()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = PomegranateRed)
                ) {
                    Text("بله، از نو شروع کن", color = Color.White)
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetConfirm = false }) {
                    Text("انصراف", color = WalnutBrown)
                }
            }
        )
    }
}
