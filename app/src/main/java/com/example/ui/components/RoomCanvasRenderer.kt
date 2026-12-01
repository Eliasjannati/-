package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.*
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.*
import com.example.ui.theme.*
import kotlin.math.roundToInt
import kotlin.math.sin

@Composable
fun InteractiveRoomArena(
    roomId: RoomId,
    objects: List<RoomObject>,
    revealedHiddenIds: Set<String>,
    collectedWalnutIds: Set<String>,
    teaPoured: Boolean,
    hintObjectId: String?,
    activeBubble: ReactionBubble?,
    lastTappedObjectId: String?,
    lastTapNonce: Long,
    coinBursts: List<CoinBurst>,
    onObjectTapped: (RoomObject) -> Unit,
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "room_anim")
    val animPhase by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 3600, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "anim_phase"
    )
    val hintPulse by infiniteTransition.animateFloat(
        initialValue = 0.92f,
        targetValue = 1.15f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 650, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "hint_pulse"
    )

    BoxWithConstraints(
        modifier = modifier
            .clip(RoundedCornerShape(28.dp))
            .border(3.dp, PersianTurquoise.copy(alpha = 0.45f), RoundedCornerShape(28.dp))
    ) {
        val arenaWidthPx = constraints.maxWidth.toFloat()
        val arenaHeightPx = constraints.maxHeight.toFloat()

        // 2.5D Room Floor, Walls, Carpets & Architecture Canvas
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawRoomBackdrop(roomId, animPhase)
        }

        // Render Interactive Objects
        objects.forEach { obj ->
            val isHiddenLocked = obj.hiddenInsideObjectId != null && obj.id !in revealedHiddenIds
            val isWalnutCollected = obj.visualType == ObjectVisualType.WALNUT && obj.id in collectedWalnutIds

            if (!isHiddenLocked && !isWalnutCollected) {
                val itemSize = when (obj.visualType) {
                    ObjectVisualType.TURQUOISE_POOL -> 124.dp
                    ObjectVisualType.PATCHWORK_BED,
                    ObjectVisualType.WOODEN_TAKHT -> 88.dp
                    ObjectVisualType.GLASSES,
                    ObjectVisualType.TV_REMOTE,
                    ObjectVisualType.SECRET_KEY,
                    ObjectVisualType.WALNUT,
                    ObjectVisualType.KNITTING_NEEDLES -> 54.dp
                    else -> 72.dp
                }

                // Bounce animation on tap
                var tapBounceTarget by remember(obj.id, lastTapNonce) {
                    mutableStateOf(if (lastTappedObjectId == obj.id) 1.24f else 1f)
                }
                LaunchedEffect(lastTapNonce) {
                    if (lastTappedObjectId == obj.id) {
                        tapBounceTarget = 1.24f
                        kotlinx.coroutines.delay(140)
                        tapBounceTarget = 1f
                    }
                }
                val bounceScale by animateFloatAsState(
                    targetValue = tapBounceTarget,
                    animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
                    label = "obj_bounce_${obj.id}"
                )

                val isHinted = hintObjectId == obj.id
                val isRevealedSecret = obj.hiddenInsideObjectId != null

                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .offset {
                            val halfPx = itemSize.toPx() / 2f
                            IntOffset(
                                x = (obj.xFraction * arenaWidthPx - halfPx).roundToInt(),
                                y = (obj.yFraction * arenaHeightPx - halfPx).roundToInt()
                            )
                        }
                        .size(itemSize)
                        .minimumInteractiveComponentSize()
                        .scale(bounceScale)
                        .testTag("room_obj_${obj.id}")
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null
                        ) { onObjectTapped(obj) }
                ) {
                    if (isHinted || isRevealedSecret) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .scale(if (isHinted) hintPulse else 1.04f)
                                .background(
                                    color = if (isHinted) GoldenCoin.copy(alpha = 0.28f) else PersianTurquoise.copy(alpha = 0.20f),
                                    shape = CircleShape
                                )
                                .border(
                                    width = 2.5.dp,
                                    color = if (isHinted) SaffronOrange else PersianTurquoise,
                                    shape = CircleShape
                                )
                        )
                    }

                    ObjectArtwork(
                        visualType = obj.visualType,
                        size = itemSize,
                        animPhase = animPhase,
                        isActivated = (obj.id == "kt_tea_tray" && teaPoured) ||
                            (obj.id == "lr_tv" && lastTappedObjectId == "lr_tv")
                    )

                    // Tiny subtle label tag under revealed secrets or grandma
                    if (isRevealedSecret || obj.visualType == ObjectVisualType.GRANDMA_NPC) {
                        Surface(
                            color = WarmCream.copy(alpha = 0.92f),
                            shape = RoundedCornerShape(10.dp),
                            shadowElevation = 2.dp,
                            modifier = Modifier
                                .align(Alignment.BottomCenter)
                                .offset(y = 6.dp)
                        ) {
                            Text(
                                text = obj.labelFa,
                                style = MaterialTheme.typography.labelSmall,
                                color = WalnutBrown,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                }
            }
        }

        // Coin Burst Popups
        coinBursts.forEach { burst ->
            Surface(
                color = GoldenCoin,
                shape = RoundedCornerShape(16.dp),
                shadowElevation = 4.dp,
                modifier = Modifier.offset {
                    IntOffset(
                        x = (burst.xFraction * arenaWidthPx - 44.dp.toPx()).roundToInt(),
                        y = (burst.yFraction * arenaHeightPx - 48.dp.toPx()).roundToInt()
                    )
                }
            ) {
                Text(
                    text = "+${burst.amount} سکه",
                    style = MaterialTheme.typography.labelMedium,
                    color = WalnutBrown,
                    fontWeight = FontWeight.ExtraBold,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }
        }

        // Funny Persian Speech Bubble above tapped object
        AnimatedVisibility(
            visible = activeBubble != null,
            enter = fadeIn() + scaleIn(initialScale = 0.75f),
            exit = fadeOut() + scaleOut(targetScale = 0.85f),
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 12.dp, start = 16.dp, end = 16.dp)
        ) {
            activeBubble?.let { bubble ->
                Surface(
                    color = if (bubble.isSuccess) PistachioLight else SoftParchment,
                    shape = RoundedCornerShape(20.dp),
                    shadowElevation = 8.dp,
                    modifier = Modifier
                        .widthIn(max = 320.dp)
                        .border(
                            width = 2.dp,
                            color = if (bubble.isSuccess) PistachioGreen else SaffronOrange,
                            shape = RoundedCornerShape(20.dp)
                        )
                ) {
                    Text(
                        text = bubble.textFa,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold,
                        color = WalnutBrown,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)
                    )
                }
            }
        }
    }
}

private fun DrawScope.drawRoomBackdrop(roomId: RoomId, animPhase: Float) {
    val w = size.width
    val h = size.height

    when (roomId) {
        RoomId.LIVING_ROOM -> {
            // Warm wooden floor
            drawRect(
                brush = Brush.verticalGradient(listOf(Color(0xFFF3DEC3), Color(0xFFE7CAA7))),
                size = size
            )
            // Wall strip at top
            drawRect(Color(0xFFFFF3DF), size = Size(w, h * 0.19f))
            drawRect(Color(0xFFD5B796), topLeft = Offset(0f, h * 0.19f), size = Size(w, h * 0.015f))

            // Orosi stained glass sunlight shafts
            val beam = Path().apply {
                moveTo(w * 0.34f, h * 0.19f)
                lineTo(w * 0.66f, h * 0.19f)
                lineTo(w * 0.76f, h * 0.55f)
                lineTo(w * 0.24f, h * 0.55f)
                close()
            }
            drawPath(beam, Color(0x22FFD54F))

            // Iconic Persian Medallion Carpet (فرش لاکی)
            drawRoundRect(
                color = Color(0xFFB52B2B),
                topLeft = Offset(w * 0.13f, h * 0.28f),
                size = Size(w * 0.74f, h * 0.54f),
                cornerRadius = CornerRadius(18f)
            )
            drawRoundRect(
                color = Color(0xFF179FAD),
                topLeft = Offset(w * 0.17f, h * 0.32f),
                size = Size(w * 0.66f, h * 0.46f),
                cornerRadius = CornerRadius(12f),
                style = Stroke(width = 6f)
            )
            drawRoundRect(
                color = Color(0xFFF5B727),
                topLeft = Offset(w * 0.22f, h * 0.36f),
                size = Size(w * 0.56f, h * 0.38f),
                cornerRadius = CornerRadius(10f),
                style = Stroke(width = 3f)
            )
            // Center medallion
            drawOval(
                color = Color(0xFF0E7682),
                topLeft = Offset(w * 0.38f, h * 0.44f),
                size = Size(w * 0.24f, h * 0.22f)
            )
            drawOval(
                color = Color(0xFFF5B727),
                topLeft = Offset(w * 0.43f, h * 0.48f),
                size = Size(w * 0.14f, h * 0.14f)
            )
        }

        RoomId.KITCHEN -> {
            // Warm cream ceramic tile floor
            drawRect(Color(0xFFFFF5E4), size = size)
            val cols = 6
            val rows = 8
            val cellW = w / cols
            val cellH = h / rows
            for (r in 0 until rows) {
                for (c in 0 until cols) {
                    if ((r + c) % 2 == 0) {
                        drawRect(
                            color = Color(0xFFD9F3F5),
                            topLeft = Offset(c * cellW, r * cellH),
                            size = Size(cellW, cellH)
                        )
                    }
                }
            }
            // Kitchen wooden counter at top
            drawRect(Color(0xFF8D6E63), size = Size(w, h * 0.21f))
            drawRect(Color(0xFFD7CCC8), topLeft = Offset(0f, h * 0.18f), size = Size(w, h * 0.04f))
            // Kitchen runner rug
            drawRoundRect(
                color = Color(0xFFF27D24),
                topLeft = Offset(w * 0.28f, h * 0.38f),
                size = Size(w * 0.44f, h * 0.34f),
                cornerRadius = CornerRadius(24f)
            )
            drawRoundRect(
                color = Color(0xFFFFF8EE),
                topLeft = Offset(w * 0.32f, h * 0.42f),
                size = Size(w * 0.36f, h * 0.26f),
                cornerRadius = CornerRadius(16f),
                style = Stroke(4f)
            )
        }

        RoomId.BEDROOM -> {
            // Soft warm wooden bedroom floor
            drawRect(Color(0xFFF4E4D1), size = size)
            drawRect(Color(0xFFFFF7EB), size = Size(w, h * 0.18f))
            // Floorboard lines
            for (i in 1..6) {
                drawLine(Color(0x185D4037), Offset(0f, h * (0.20f + i * 0.12f)), Offset(w, h * (0.20f + i * 0.12f)), strokeWidth = 2f)
            }
            // Cozy round woven rug
            drawCircle(Color(0xFF179FAD), w * 0.26f, Offset(w * 0.50f, h * 0.56f))
            drawCircle(Color(0xFFF5B727), w * 0.20f, Offset(w * 0.50f, h * 0.56f), style = Stroke(5f))
            drawCircle(Color(0xFFFFE6D1), w * 0.12f, Offset(w * 0.50f, h * 0.56f))
        }

        RoomId.COURTYARD -> {
            // Classic Iranian brick courtyard (آجر فرش)
            drawRect(Color(0xFFEBC9A6), size = size)
            val rows = 10
            val rowH = h / rows
            for (r in 0 until rows) {
                drawLine(Color(0x286D4C41), Offset(0f, r * rowH), Offset(w, r * rowH), strokeWidth = 2f)
            }
            // Lush green garden corner beds (باغچه)
            drawRoundRect(Color(0xFF66BB6A), Offset(w * 0.04f, h * 0.06f), Size(w * 0.32f, h * 0.28f), CornerRadius(32f))
            drawRoundRect(Color(0xFF4CAF50), Offset(w * 0.04f, h * 0.68f), Size(w * 0.36f, h * 0.26f), CornerRadius(32f))
            // Animated water ripple ring around central pool
            val rippleScale = 1f + sin(animPhase * 6.28f) * 0.04f
            drawCircle(
                color = Color(0x33179FAD),
                radius = w * 0.25f * rippleScale,
                center = Offset(w * 0.50f, h * 0.50f),
                style = Stroke(4f)
            )
        }

        RoomId.STORAGE -> {
            // Rustic warm storage room timber
            drawRect(
                brush = Brush.verticalGradient(listOf(Color(0xFFD7BC9E), Color(0xFFC2A07E))),
                size = size
            )
            // High dusty sunbeam
            val ray = Path().apply {
                moveTo(w * 0.42f, 0f)
                lineTo(w * 0.64f, 0f)
                lineTo(w * 0.85f, h * 0.72f)
                lineTo(w * 0.22f, h * 0.72f)
                close()
            }
            drawPath(ray, Color(0x22FFF8E1))
            // Timber planks
            for (i in 1..7) {
                drawLine(Color(0x253E2723), Offset(0f, h * i / 8f), Offset(w, h * i / 8f), strokeWidth = 2.5f)
            }
        }
    }
}
