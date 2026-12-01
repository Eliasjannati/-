package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.model.ObjectVisualType
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun ObjectArtwork(
    visualType: ObjectVisualType,
    modifier: Modifier = Modifier,
    size: Dp = 64.dp,
    animPhase: Float = 0f,
    isActivated: Boolean = false
) {
    Canvas(modifier = modifier.size(size)) {
        // Soft ground contact shadow
        drawOval(
            color = Color(0x283E2723),
            topLeft = Offset(this.size.width * 0.14f, this.size.height * 0.80f),
            size = Size(this.size.width * 0.72f, this.size.height * 0.16f)
        )
        drawObjectVisual(visualType, animPhase, isActivated)
    }
}

private fun DrawScope.drawObjectVisual(
    type: ObjectVisualType,
    animPhase: Float,
    isActivated: Boolean
) {
    val w = size.width
    val h = size.height

    when (type) {
        ObjectVisualType.SOFA_CUSHION -> {
            // Velvet Persian Poshti cushion
            drawRoundRect(
                color = Color(0xFFB71C1C),
                topLeft = Offset(w * 0.12f, h * 0.25f),
                size = Size(w * 0.76f, h * 0.56f),
                cornerRadius = CornerRadius(w * 0.16f)
            )
            drawRoundRect(
                color = Color(0xFFE53935),
                topLeft = Offset(w * 0.18f, h * 0.31f),
                size = Size(w * 0.64f, h * 0.44f),
                cornerRadius = CornerRadius(w * 0.12f)
            )
            // Gold paisley diamond
            val p = Path().apply {
                moveTo(w * 0.50f, h * 0.36f)
                lineTo(w * 0.65f, h * 0.53f)
                lineTo(w * 0.50f, h * 0.70f)
                lineTo(w * 0.35f, h * 0.53f)
                close()
            }
            drawPath(p, Color(0xFFF5B727))
        }

        ObjectVisualType.ARMCHAIR -> {
            // Cozy floral armchair
            drawRoundRect(
                color = Color(0xFF0E7682),
                topLeft = Offset(w * 0.14f, h * 0.18f),
                size = Size(w * 0.72f, h * 0.64f),
                cornerRadius = CornerRadius(w * 0.16f)
            )
            drawRoundRect(
                color = Color(0xFF179FAD),
                topLeft = Offset(w * 0.22f, h * 0.34f),
                size = Size(w * 0.56f, h * 0.42f),
                cornerRadius = CornerRadius(w * 0.12f)
            )
            // Armrests
            drawRoundRect(
                color = Color(0xFF0A5C66),
                topLeft = Offset(w * 0.08f, h * 0.36f),
                size = Size(w * 0.16f, h * 0.44f),
                cornerRadius = CornerRadius(w * 0.08f)
            )
            drawRoundRect(
                color = Color(0xFF0A5C66),
                topLeft = Offset(w * 0.76f, h * 0.36f),
                size = Size(w * 0.16f, h * 0.44f),
                cornerRadius = CornerRadius(w * 0.08f)
            )
            // Cute flower dot
            drawCircle(Color(0xFFFFD54F), radius = w * 0.07f, center = Offset(w * 0.5f, h * 0.55f))
        }

        ObjectVisualType.VINTAGE_TV -> {
            // Rabbit-ear antennas
            drawLine(Color(0xFF5D4037), Offset(w * 0.5f, h * 0.24f), Offset(w * 0.28f, h * 0.06f), strokeWidth = w * 0.04f, cap = StrokeCap.Round)
            drawLine(Color(0xFF5D4037), Offset(w * 0.5f, h * 0.24f), Offset(w * 0.72f, h * 0.06f), strokeWidth = w * 0.04f, cap = StrokeCap.Round)
            // Wooden cabinet
            drawRoundRect(
                color = Color(0xFF795548),
                topLeft = Offset(w * 0.10f, h * 0.22f),
                size = Size(w * 0.80f, h * 0.62f),
                cornerRadius = CornerRadius(w * 0.10f)
            )
            // Screen
            val screenColor = if (isActivated) Color(0xFF80DEEA) else Color(0xFF37474F)
            drawRoundRect(
                color = screenColor,
                topLeft = Offset(w * 0.17f, h * 0.30f),
                size = Size(w * 0.50f, h * 0.44f),
                cornerRadius = CornerRadius(w * 0.08f)
            )
            // Dials
            drawCircle(Color(0xFFFFCA28), w * 0.055f, Offset(w * 0.78f, h * 0.42f))
            drawCircle(Color(0xFFE0E0E0), w * 0.045f, Offset(w * 0.78f, h * 0.60f))
        }

        ObjectVisualType.WALL_CLOCK -> {
            // Pendulum clock
            drawRoundRect(
                color = Color(0xFF6D4C41),
                topLeft = Offset(w * 0.24f, h * 0.12f),
                size = Size(w * 0.52f, h * 0.76f),
                cornerRadius = CornerRadius(w * 0.14f)
            )
            // Clock face
            drawCircle(Color(0xFFFFF8EE), w * 0.18f, Offset(w * 0.50f, h * 0.35f))
            drawCircle(Color(0xFFD7CCC8), w * 0.18f, Offset(w * 0.50f, h * 0.35f), style = Stroke(w * 0.025f))
            drawLine(Color(0xFF3E2723), Offset(w * 0.50f, h * 0.35f), Offset(w * 0.50f, h * 0.23f), strokeWidth = w * 0.03f, cap = StrokeCap.Round)
            drawLine(Color(0xFF3E2723), Offset(w * 0.50f, h * 0.35f), Offset(w * 0.60f, h * 0.38f), strokeWidth = w * 0.025f, cap = StrokeCap.Round)
            // Swinging pendulum
            val swing = sin(animPhase * 6.28f) * w * 0.08f
            drawLine(Color(0xFFF5B727), Offset(w * 0.50f, h * 0.54f), Offset(w * 0.50f + swing, h * 0.77f), strokeWidth = w * 0.03f)
            drawCircle(Color(0xFFF5B727), w * 0.06f, Offset(w * 0.50f + swing, h * 0.78f))
        }

        ObjectVisualType.VINTAGE_RADIO -> {
            drawLine(Color(0xFF78909C), Offset(w * 0.78f, h * 0.26f), Offset(w * 0.86f, h * 0.08f), strokeWidth = w * 0.03f, cap = StrokeCap.Round)
            drawRoundRect(
                color = Color(0xFF8D6E63),
                topLeft = Offset(w * 0.12f, h * 0.26f),
                size = Size(w * 0.76f, h * 0.56f),
                cornerRadius = CornerRadius(w * 0.10f)
            )
            // Speaker grille
            drawRoundRect(
                color = Color(0xFFFFECB3),
                topLeft = Offset(w * 0.19f, h * 0.34f),
                size = Size(w * 0.38f, h * 0.38f),
                cornerRadius = CornerRadius(w * 0.06f)
            )
            // Tuning dial
            drawCircle(Color(0xFFF27D24), w * 0.09f, Offset(w * 0.72f, h * 0.52f))
        }

        ObjectVisualType.GERANIUM_POT -> {
            // Terracotta pot
            val pot = Path().apply {
                moveTo(w * 0.26f, h * 0.52f)
                lineTo(w * 0.74f, h * 0.52f)
                lineTo(w * 0.66f, h * 0.86f)
                lineTo(w * 0.34f, h * 0.86f)
                close()
            }
            drawPath(pot, Color(0xFFD86C3A))
            drawRoundRect(
                color = Color(0xFFE67E4D),
                topLeft = Offset(w * 0.22f, h * 0.46f),
                size = Size(w * 0.56f, h * 0.10f),
                cornerRadius = CornerRadius(w * 0.04f)
            )
            // Leaves & red geranium blossoms
            drawCircle(Color(0xFF43A047), w * 0.16f, Offset(w * 0.38f, h * 0.36f))
            drawCircle(Color(0xFF2E7D32), w * 0.17f, Offset(w * 0.60f, h * 0.35f))
            drawCircle(Color(0xFF4CAF50), w * 0.16f, Offset(w * 0.50f, h * 0.28f))
            drawCircle(Color(0xFFE53935), w * 0.08f, Offset(w * 0.36f, h * 0.26f))
            drawCircle(Color(0xFFFF5252), w * 0.09f, Offset(w * 0.54f, h * 0.20f))
            drawCircle(Color(0xFFD32F2F), w * 0.075f, Offset(w * 0.66f, h * 0.30f))
        }

        ObjectVisualType.BOOKSHELF -> {
            drawRoundRect(
                color = Color(0xFF6D4C41),
                topLeft = Offset(w * 0.10f, h * 0.18f),
                size = Size(w * 0.80f, h * 0.66f),
                cornerRadius = CornerRadius(w * 0.06f)
            )
            val bookColors = listOf(Color(0xFF179FAD), Color(0xFFF27D24), Color(0xFFC93B3B), Color(0xFF4CAF50), Color(0xFFF5B727))
            bookColors.forEachIndexed { idx, col ->
                drawRoundRect(
                    color = col,
                    topLeft = Offset(w * (0.16f + idx * 0.135f), h * 0.26f),
                    size = Size(w * 0.11f, h * 0.34f),
                    cornerRadius = CornerRadius(w * 0.02f)
                )
            }
            drawRect(Color(0xFF4E342E), Offset(w * 0.14f, h * 0.60f), Size(w * 0.72f, h * 0.06f))
        }

        ObjectVisualType.GLASSES -> {
            // Gold round grandma spectacles
            drawCircle(Color(0x88B2EBF2), w * 0.17f, Offset(w * 0.31f, h * 0.54f))
            drawCircle(Color(0x88B2EBF2), w * 0.17f, Offset(w * 0.69f, h * 0.54f))
            drawCircle(Color(0xFFD48806), w * 0.17f, Offset(w * 0.31f, h * 0.54f), style = Stroke(w * 0.05f))
            drawCircle(Color(0xFFD48806), w * 0.17f, Offset(w * 0.69f, h * 0.54f), style = Stroke(w * 0.05f))
            drawLine(Color(0xFFD48806), Offset(w * 0.48f, h * 0.54f), Offset(w * 0.52f, h * 0.54f), strokeWidth = w * 0.05f)
            drawLine(Color(0xFFD48806), Offset(w * 0.15f, h * 0.50f), Offset(w * 0.24f, h * 0.30f), strokeWidth = w * 0.04f, cap = StrokeCap.Round)
            drawLine(Color(0xFFD48806), Offset(w * 0.85f, h * 0.50f), Offset(w * 0.76f, h * 0.30f), strokeWidth = w * 0.04f, cap = StrokeCap.Round)
        }

        ObjectVisualType.TV_REMOTE -> {
            drawRoundRect(
                color = Color(0xFF263238),
                topLeft = Offset(w * 0.32f, h * 0.12f),
                size = Size(w * 0.36f, h * 0.76f),
                cornerRadius = CornerRadius(w * 0.09f)
            )
            drawCircle(Color(0xFFEF5350), w * 0.055f, Offset(w * 0.42f, h * 0.24f))
            drawCircle(Color(0xFF4CAF50), w * 0.045f, Offset(w * 0.58f, h * 0.24f))
            for (r in 0..2) {
                for (c in 0..1) {
                    drawCircle(
                        Color(0xFFCFD8DC),
                        w * 0.038f,
                        Offset(w * (0.42f + c * 0.16f), h * (0.40f + r * 0.13f))
                    )
                }
            }
        }

        ObjectVisualType.SAMOVAR -> {
            // Rising steam animation
            val steamOffset = sin(animPhase * 6.28f) * w * 0.05f
            drawCircle(Color(0x99FFFFFF), w * 0.07f, Offset(w * 0.50f + steamOffset, h * 0.08f))
            drawCircle(Color(0x77FFFFFF), w * 0.05f, Offset(w * 0.44f - steamOffset, h * 0.15f))

            // Brass body
            drawRoundRect(
                brush = Brush.horizontalGradient(listOf(Color(0xFFD48806), Color(0xFFFFD54F), Color(0xFFB76E00))),
                topLeft = Offset(w * 0.26f, h * 0.28f),
                size = Size(w * 0.48f, h * 0.50f),
                cornerRadius = CornerRadius(w * 0.20f)
            )
            // Teapot on top
            drawCircle(Color(0xFFFFF8EE), w * 0.13f, Offset(w * 0.50f, h * 0.24f))
            drawCircle(Color(0xFF179FAD), w * 0.05f, Offset(w * 0.50f, h * 0.22f))
            // Base
            drawRoundRect(
                color = Color(0xFF9E5B00),
                topLeft = Offset(w * 0.28f, h * 0.76f),
                size = Size(w * 0.44f, h * 0.10f),
                cornerRadius = CornerRadius(w * 0.04f)
            )
            // Tap spout
            drawLine(Color(0xFF9E5B00), Offset(w * 0.72f, h * 0.60f), Offset(w * 0.84f, h * 0.66f), strokeWidth = w * 0.05f, cap = StrokeCap.Round)
        }

        ObjectVisualType.TEAPOT_TRAY -> {
            // Silver tray
            drawOval(Color(0xFFB0BEC5), Offset(w * 0.08f, h * 0.44f), Size(w * 0.84f, h * 0.42f))
            drawOval(Color(0xFFECEFF1), Offset(w * 0.13f, h * 0.48f), Size(w * 0.74f, h * 0.34f))
            // Tea glass (filled amber if poured!)
            val teaColor = if (isActivated) Color(0xFFC64B14) else Color(0xFFE0F7FA)
            drawRoundRect(
                color = teaColor,
                topLeft = Offset(w * 0.34f, h * 0.34f),
                size = Size(w * 0.20f, h * 0.30f),
                cornerRadius = CornerRadius(w * 0.05f)
            )
            drawRoundRect(
                color = Color(0xFFFFFFFF),
                topLeft = Offset(w * 0.34f, h * 0.34f),
                size = Size(w * 0.20f, h * 0.30f),
                cornerRadius = CornerRadius(w * 0.05f),
                style = Stroke(w * 0.025f)
            )
            // Sugar cubes
            drawRect(Color.White, Offset(w * 0.62f, h * 0.54f), Size(w * 0.09f, h * 0.09f))
            drawRect(Color.White, Offset(w * 0.67f, h * 0.47f), Size(w * 0.09f, h * 0.09f))
        }

        ObjectVisualType.RETRO_FRIDGE -> {
            drawRoundRect(
                color = Color(0xFF179FAD),
                topLeft = Offset(w * 0.20f, h * 0.12f),
                size = Size(w * 0.60f, h * 0.74f),
                cornerRadius = CornerRadius(w * 0.12f)
            )
            drawLine(Color(0xFF0E7682), Offset(w * 0.22f, h * 0.38f), Offset(w * 0.78f, h * 0.38f), strokeWidth = w * 0.025f)
            // Chrome handles
            drawLine(Color.White, Offset(w * 0.28f, h * 0.22f), Offset(w * 0.28f, h * 0.32f), strokeWidth = w * 0.045f, cap = StrokeCap.Round)
            drawLine(Color.White, Offset(w * 0.28f, h * 0.46f), Offset(w * 0.28f, h * 0.62f), strokeWidth = w * 0.045f, cap = StrokeCap.Round)
        }

        ObjectVisualType.WOODEN_CABINET -> {
            drawRoundRect(
                color = Color(0xFF8D6E63),
                topLeft = Offset(w * 0.12f, h * 0.22f),
                size = Size(w * 0.76f, h * 0.62f),
                cornerRadius = CornerRadius(w * 0.08f)
            )
            drawRoundRect(
                color = Color(0xFFA1887F),
                topLeft = Offset(w * 0.18f, h * 0.30f),
                size = Size(w * 0.29f, h * 0.46f),
                cornerRadius = CornerRadius(w * 0.04f)
            )
            drawRoundRect(
                color = Color(0xFFA1887F),
                topLeft = Offset(w * 0.53f, h * 0.30f),
                size = Size(w * 0.29f, h * 0.46f),
                cornerRadius = CornerRadius(w * 0.04f)
            )
            drawCircle(Color(0xFFF5B727), w * 0.035f, Offset(w * 0.42f, h * 0.53f))
            drawCircle(Color(0xFFF5B727), w * 0.035f, Offset(w * 0.58f, h * 0.53f))
        }

        ObjectVisualType.COOKIE_JAR -> {
            // Glass jar with colorful lid & golden cookies inside
            drawRoundRect(
                color = Color(0x99E0F7FA),
                topLeft = Offset(w * 0.24f, h * 0.28f),
                size = Size(w * 0.52f, h * 0.56f),
                cornerRadius = CornerRadius(w * 0.14f)
            )
            // Cookies inside
            drawCircle(Color(0xFFD9822B), w * 0.12f, Offset(w * 0.42f, h * 0.68f))
            drawCircle(Color(0xFFC66B1A), w * 0.12f, Offset(w * 0.58f, h * 0.66f))
            drawCircle(Color(0xFFE89B3C), w * 0.12f, Offset(w * 0.50f, h * 0.52f))
            // Red gingham lid
            drawRoundRect(
                color = Color(0xFFE53935),
                topLeft = Offset(w * 0.28f, h * 0.18f),
                size = Size(w * 0.44f, h * 0.13f),
                cornerRadius = CornerRadius(w * 0.06f)
            )
        }

        ObjectVisualType.COPPER_POT -> {
            drawOval(Color(0xFFB85627), Offset(w * 0.18f, h * 0.42f), Size(w * 0.64f, h * 0.42f))
            drawOval(Color(0xFFD87038), Offset(w * 0.20f, h * 0.34f), Size(w * 0.60f, h * 0.24f))
            drawCircle(Color(0xFFF5B727), w * 0.06f, Offset(w * 0.50f, h * 0.34f))
        }

        ObjectVisualType.POMEGRANATE_BOWL -> {
            // Turquoise bowl with red pomegranates
            drawArc(
                color = Color(0xFF179FAD),
                startAngle = 0f,
                sweepAngle = 180f,
                useCenter = true,
                topLeft = Offset(w * 0.16f, h * 0.38f),
                size = Size(w * 0.68f, h * 0.48f)
            )
            drawCircle(Color(0xFFC62828), w * 0.12f, Offset(w * 0.38f, h * 0.48f))
            drawCircle(Color(0xFFD32F2F), w * 0.13f, Offset(w * 0.58f, h * 0.47f))
            drawCircle(Color(0xFFE53935), w * 0.11f, Offset(w * 0.48f, h * 0.38f))
        }

        ObjectVisualType.SPICE_JARS -> {
            val colors = listOf(Color(0xFFF5B727), Color(0xFFC93B3B), Color(0xFF4CAF50))
            colors.forEachIndexed { i, c ->
                val x = w * (0.18f + i * 0.24f)
                drawRoundRect(c, Offset(x, h * 0.34f), Size(w * 0.18f, h * 0.46f), CornerRadius(w * 0.05f))
                drawRoundRect(Color(0xFF5D4037), Offset(x + w * 0.02f, h * 0.26f), Size(w * 0.14f, h * 0.10f), CornerRadius(w * 0.03f))
            }
        }

        ObjectVisualType.PATCHWORK_BED -> {
            drawRoundRect(Color(0xFF5D4037), Offset(w * 0.10f, h * 0.20f), Size(w * 0.80f, h * 0.64f), CornerRadius(w * 0.08f))
            // Pillow
            drawRoundRect(Color(0xFFFFF8EE), Offset(w * 0.18f, h * 0.25f), Size(w * 0.64f, h * 0.16f), CornerRadius(w * 0.05f))
            // Patchwork squares
            val patchColors = listOf(Color(0xFF179FAD), Color(0xFFF27D24), Color(0xFFE53935), Color(0xFF4CAF50))
            for (r in 0..1) {
                for (c in 0..1) {
                    drawRect(
                        patchColors[(r * 2 + c) % patchColors.size],
                        Offset(w * (0.18f + c * 0.32f), h * (0.44f + r * 0.17f)),
                        Size(w * 0.30f, h * 0.15f)
                    )
                }
            }
        }

        ObjectVisualType.DOWRY_CHEST -> {
            drawRoundRect(Color(0xFF6D4C41), Offset(w * 0.12f, h * 0.30f), Size(w * 0.76f, h * 0.52f), CornerRadius(w * 0.08f))
            drawLine(Color(0xFFF5B727), Offset(w * 0.12f, h * 0.46f), Offset(w * 0.88f, h * 0.46f), strokeWidth = w * 0.04f)
            drawRoundRect(Color(0xFFF5B727), Offset(w * 0.44f, h * 0.44f), Size(w * 0.12f, h * 0.14f), CornerRadius(w * 0.03f))
        }

        ObjectVisualType.VANITY_MIRROR -> {
            drawOval(Color(0xFFD48806), Offset(w * 0.26f, h * 0.14f), Size(w * 0.48f, h * 0.56f))
            drawOval(Color(0xFFE0F7FA), Offset(w * 0.32f, h * 0.20f), Size(w * 0.36f, h * 0.44f))
            drawRoundRect(Color(0xFF8D6E63), Offset(w * 0.18f, h * 0.68f), Size(w * 0.64f, h * 0.16f), CornerRadius(w * 0.04f))
        }

        ObjectVisualType.PRAYER_RUG -> {
            drawRoundRect(Color(0xFF0E7682), Offset(w * 0.22f, h * 0.16f), Size(w * 0.56f, h * 0.70f), CornerRadius(w * 0.05f))
            drawRoundRect(Color(0xFFD9F3F5), Offset(w * 0.30f, h * 0.24f), Size(w * 0.40f, h * 0.54f), CornerRadius(w * 0.04f))
            // Tasbih beads circle
            for (i in 0 until 8) {
                val angle = i * (2f * Math.PI.toFloat() / 8f)
                drawCircle(
                    Color(0xFF179FAD),
                    w * 0.038f,
                    Offset(w * 0.50f + cos(angle) * w * 0.12f, h * 0.52f + sin(angle) * w * 0.12f)
                )
            }
        }

        ObjectVisualType.YARN_BASKET -> {
            drawArc(Color(0xFFBC8A5F), 0f, 180f, true, Offset(w * 0.16f, h * 0.40f), Size(w * 0.68f, h * 0.46f))
            drawCircle(Color(0xFFF27D24), w * 0.13f, Offset(w * 0.38f, h * 0.46f))
            drawCircle(Color(0xFF179FAD), w * 0.13f, Offset(w * 0.58f, h * 0.44f))
            drawCircle(Color(0xFFE53935), w * 0.11f, Offset(w * 0.48f, h * 0.35f))
        }

        ObjectVisualType.KNITTING_NEEDLES -> {
            drawLine(Color(0xFF90A4AE), Offset(w * 0.20f, h * 0.78f), Offset(w * 0.76f, h * 0.22f), strokeWidth = w * 0.045f, cap = StrokeCap.Round)
            drawLine(Color(0xFF78909C), Offset(w * 0.24f, h * 0.22f), Offset(w * 0.78f, h * 0.76f), strokeWidth = w * 0.045f, cap = StrokeCap.Round)
            drawCircle(Color(0xFFF27D24), w * 0.07f, Offset(w * 0.20f, h * 0.78f))
            drawCircle(Color(0xFF179FAD), w * 0.07f, Offset(w * 0.24f, h * 0.22f))
        }

        ObjectVisualType.SLIPPERS -> {
            drawOval(Color(0xFFE57373), Offset(w * 0.20f, h * 0.28f), Size(w * 0.26f, h * 0.50f))
            drawOval(Color(0xFFE57373), Offset(w * 0.54f, h * 0.32f), Size(w * 0.26f, h * 0.50f))
            drawCircle(Color.White, w * 0.05f, Offset(w * 0.33f, h * 0.44f))
            drawCircle(Color.White, w * 0.05f, Offset(w * 0.67f, h * 0.48f))
        }

        ObjectVisualType.TURQUOISE_POOL -> {
            drawOval(Color(0xFF0E7682), Offset(w * 0.08f, h * 0.22f), Size(w * 0.84f, h * 0.58f))
            drawOval(Color(0xFF4DD0E1), Offset(w * 0.14f, h * 0.28f), Size(w * 0.72f, h * 0.46f))
            val fishX = w * (0.45f + sin(animPhase * 6.28f) * 0.12f)
            drawOval(Color(0xFFFF6D00), Offset(fishX, h * 0.48f), Size(w * 0.14f, h * 0.07f))
        }

        ObjectVisualType.WATERMELON -> {
            drawCircle(Color(0xFF2E7D32), w * 0.32f, Offset(w * 0.50f, h * 0.52f))
            drawArc(Color(0xFF66BB6A), -40f, 90f, false, Offset(w * 0.24f, h * 0.26f), Size(w * 0.52f, h * 0.52f), style = Stroke(w * 0.05f))
        }

        ObjectVisualType.WOODEN_TAKHT -> {
            drawRoundRect(Color(0xFF795548), Offset(w * 0.08f, h * 0.24f), Size(w * 0.84f, h * 0.58f), CornerRadius(w * 0.06f))
            drawRoundRect(Color(0xFFC93B3B), Offset(w * 0.14f, h * 0.30f), Size(w * 0.72f, h * 0.44f), CornerRadius(w * 0.04f))
            drawRoundRect(Color(0xFFF5B727), Offset(w * 0.20f, h * 0.34f), Size(w * 0.60f, h * 0.12f), CornerRadius(w * 0.04f))
        }

        ObjectVisualType.POMEGRANATE_TREE -> {
            drawRoundRect(Color(0xFF6D4C41), Offset(w * 0.42f, h * 0.52f), Size(w * 0.16f, h * 0.34f), CornerRadius(w * 0.04f))
            drawCircle(Color(0xFF2E7D32), w * 0.28f, Offset(w * 0.50f, h * 0.38f))
            drawCircle(Color(0xFF43A047), w * 0.22f, Offset(w * 0.34f, h * 0.44f))
            drawCircle(Color(0xFF388E3C), w * 0.22f, Offset(w * 0.66f, h * 0.44f))
            drawCircle(Color(0xFFE53935), w * 0.06f, Offset(w * 0.36f, h * 0.38f))
            drawCircle(Color(0xFFD32F2F), w * 0.065f, Offset(w * 0.60f, h * 0.34f))
            drawCircle(Color(0xFFE53935), w * 0.055f, Offset(w * 0.50f, h * 0.48f))
        }

        ObjectVisualType.NAUGHTY_CAT -> {
            // Cute orange cat sitting
            drawCircle(Color(0xFFF27D24), w * 0.22f, Offset(w * 0.50f, h * 0.60f))
            drawCircle(Color(0xFFFF9800), w * 0.18f, Offset(w * 0.50f, h * 0.34f))
            // Ears
            val lEar = Path().apply {
                moveTo(w * 0.34f, h * 0.28f); lineTo(w * 0.36f, h * 0.14f); lineTo(w * 0.46f, h * 0.22f); close()
            }
            val rEar = Path().apply {
                moveTo(w * 0.66f, h * 0.28f); lineTo(w * 0.64f, h * 0.14f); lineTo(w * 0.54f, h * 0.22f); close()
            }
            drawPath(lEar, Color(0xFFF27D24))
            drawPath(rEar, Color(0xFFF27D24))
            // Eyes
            drawCircle(Color(0xFF3E2723), w * 0.03f, Offset(w * 0.43f, h * 0.33f))
            drawCircle(Color(0xFF3E2723), w * 0.03f, Offset(w * 0.57f, h * 0.33f))
        }

        ObjectVisualType.WATERING_CAN -> {
            drawRoundRect(Color(0xFF179FAD), Offset(w * 0.30f, h * 0.36f), Size(w * 0.44f, h * 0.42f), CornerRadius(w * 0.08f))
            drawLine(Color(0xFF179FAD), Offset(w * 0.30f, h * 0.56f), Offset(w * 0.14f, h * 0.38f), strokeWidth = w * 0.06f, cap = StrokeCap.Round)
            drawArc(Color(0xFF0E7682), -90f, 180f, false, Offset(w * 0.62f, h * 0.36f), Size(w * 0.22f, h * 0.32f), style = Stroke(w * 0.05f))
        }

        ObjectVisualType.SECRET_KEY -> {
            drawCircle(Color(0xFFF5B727), w * 0.14f, Offset(w * 0.30f, h * 0.50f), style = Stroke(w * 0.06f))
            drawLine(Color(0xFFF5B727), Offset(w * 0.44f, h * 0.50f), Offset(w * 0.84f, h * 0.50f), strokeWidth = w * 0.06f, cap = StrokeCap.Round)
            drawLine(Color(0xFFF5B727), Offset(w * 0.72f, h * 0.50f), Offset(w * 0.72f, h * 0.64f), strokeWidth = w * 0.05f, cap = StrokeCap.Round)
            drawLine(Color(0xFFF5B727), Offset(w * 0.82f, h * 0.50f), Offset(w * 0.82f, h * 0.64f), strokeWidth = w * 0.05f, cap = StrokeCap.Round)
        }

        ObjectVisualType.VINTAGE_TRUNK -> {
            drawRoundRect(Color(0xFF8D6E63), Offset(w * 0.12f, h * 0.28f), Size(w * 0.76f, h * 0.54f), CornerRadius(w * 0.08f))
            drawRect(Color(0xFF4E342E), Offset(w * 0.28f, h * 0.28f), Size(w * 0.08f, h * 0.54f))
            drawRect(Color(0xFF4E342E), Offset(w * 0.64f, h * 0.28f), Size(w * 0.08f, h * 0.54f))
            drawCircle(Color(0xFFF5B727), w * 0.05f, Offset(w * 0.50f, h * 0.50f))
        }

        ObjectVisualType.PICKLE_JARS -> {
            drawRoundRect(Color(0xFF7CB342), Offset(w * 0.16f, h * 0.30f), Size(w * 0.30f, h * 0.52f), CornerRadius(w * 0.07f))
            drawRoundRect(Color(0xFFD84315), Offset(w * 0.54f, h * 0.34f), Size(w * 0.30f, h * 0.48f), CornerRadius(w * 0.07f))
            drawRoundRect(Color(0xFFFFD54F), Offset(w * 0.19f, h * 0.22f), Size(w * 0.24f, h * 0.09f), CornerRadius(w * 0.03f))
            drawRoundRect(Color(0xFFFFD54F), Offset(w * 0.57f, h * 0.26f), Size(w * 0.24f, h * 0.09f), CornerRadius(w * 0.03f))
        }

        ObjectVisualType.COPPER_LANTERN -> {
            drawArc(Color(0xFF5D4037), 180f, 180f, false, Offset(w * 0.36f, h * 0.14f), Size(w * 0.28f, h * 0.20f), style = Stroke(w * 0.04f))
            drawRoundRect(Color(0xFFFFE082), Offset(w * 0.30f, h * 0.28f), Size(w * 0.40f, h * 0.46f), CornerRadius(w * 0.10f))
            drawCircle(Color(0xFFFFB300), w * 0.12f, Offset(w * 0.50f, h * 0.52f))
            drawRoundRect(Color(0xFF6D4C41), Offset(w * 0.26f, h * 0.72f), Size(w * 0.48f, h * 0.12f), CornerRadius(w * 0.04f))
        }

        ObjectVisualType.GRAMOPHONE -> {
            drawRoundRect(Color(0xFF6D4C41), Offset(w * 0.18f, h * 0.54f), Size(w * 0.64f, h * 0.30f), CornerRadius(w * 0.06f))
            drawCircle(Color(0xFF212121), w * 0.15f, Offset(w * 0.44f, h * 0.52f))
            // Brass horn
            val horn = Path().apply {
                moveTo(w * 0.62f, h * 0.52f)
                lineTo(w * 0.84f, h * 0.20f)
                lineTo(w * 0.52f, h * 0.18f)
                close()
            }
            drawPath(horn, Color(0xFFF5B727))
        }

        ObjectVisualType.ROLLED_RUG -> {
            drawRoundRect(Color(0xFFC93B3B), Offset(w * 0.12f, h * 0.38f), Size(w * 0.76f, h * 0.34f), CornerRadius(w * 0.16f))
            drawOval(Color(0xFFFFE0B2), Offset(w * 0.72f, h * 0.38f), Size(w * 0.16f, h * 0.34f))
            drawCircle(Color(0xFF179FAD), w * 0.045f, Offset(w * 0.80f, h * 0.55f))
        }

        ObjectVisualType.COBWEB -> {
            val webColor = Color(0xCCFFFFFF)
            for (i in 0..4) {
                val a = i * 0.78f
                drawLine(webColor, Offset(w * 0.5f, h * 0.5f), Offset(w * 0.5f + cos(a) * w * 0.38f, h * 0.5f + sin(a) * h * 0.38f), strokeWidth = w * 0.025f)
            }
            drawCircle(webColor, w * 0.18f, Offset(w * 0.5f, h * 0.5f), style = Stroke(w * 0.025f))
            drawCircle(webColor, w * 0.32f, Offset(w * 0.5f, h * 0.5f), style = Stroke(w * 0.025f))
        }

        ObjectVisualType.MEMORY_ALBUM -> {
            drawRoundRect(Color(0xFFC93B3B), Offset(w * 0.18f, h * 0.22f), Size(w * 0.64f, h * 0.58f), CornerRadius(w * 0.08f))
            drawRoundRect(Color(0xFFFFF8EE), Offset(w * 0.28f, h * 0.32f), Size(w * 0.44f, h * 0.30f), CornerRadius(w * 0.04f))
            drawCircle(Color(0xFFF5B727), w * 0.07f, Offset(w * 0.50f, h * 0.47f))
        }

        ObjectVisualType.WALNUT -> {
            drawOval(Color(0xFF795548), Offset(w * 0.22f, h * 0.24f), Size(w * 0.56f, h * 0.54f))
            drawOval(Color(0xFFA1887F), Offset(w * 0.28f, h * 0.30f), Size(w * 0.44f, h * 0.42f))
            drawLine(Color(0xFF4E342E), Offset(w * 0.50f, h * 0.26f), Offset(w * 0.50f, h * 0.74f), strokeWidth = w * 0.03f)
        }

        ObjectVisualType.GRANDMA_NPC -> {
            // Cute stylized grandmother icon in room
            drawCircle(Color(0xFF179FAD), w * 0.28f, Offset(w * 0.50f, h * 0.42f)) // Scarf
            drawCircle(Color(0xFFFFCCBC), w * 0.18f, Offset(w * 0.50f, h * 0.44f)) // Face
            drawCircle(Color(0xFF5D4037), w * 0.025f, Offset(w * 0.43f, h * 0.42f))
            drawCircle(Color(0xFF5D4037), w * 0.025f, Offset(w * 0.57f, h * 0.42f))
            // Glasses
            drawCircle(Color(0xFFD48806), w * 0.06f, Offset(w * 0.43f, h * 0.42f), style = Stroke(w * 0.02f))
            drawCircle(Color(0xFFD48806), w * 0.06f, Offset(w * 0.57f, h * 0.42f), style = Stroke(w * 0.02f))
            // Body
            drawArc(Color(0xFFF27D24), 180f, 180f, true, Offset(w * 0.24f, h * 0.58f), Size(w * 0.52f, h * 0.36f))
        }

        ObjectVisualType.FAMILY_PHOTO,
        ObjectVisualType.GIFT_BOX -> {
            drawRoundRect(Color(0xFFF27D24), Offset(w * 0.20f, h * 0.28f), Size(w * 0.60f, h * 0.54f), CornerRadius(w * 0.08f))
            drawRect(Color(0xFFF5B727), Offset(w * 0.46f, h * 0.28f), Size(w * 0.08f, h * 0.54f))
            drawRect(Color(0xFFF5B727), Offset(w * 0.20f, h * 0.50f), Size(w * 0.60f, h * 0.08f))
        }
    }
}
