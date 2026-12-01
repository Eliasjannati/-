package com.example.share

import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.Shader
import android.graphics.Typeface
import android.text.Layout
import android.text.StaticLayout
import android.text.TextPaint
import androidx.core.content.FileProvider
import androidx.core.content.res.ResourcesCompat
import com.example.R
import java.io.File
import java.io.FileOutputStream

object MomentSharer {

    fun shareMomentPostcard(
        context: Context,
        titleFa: String,
        quoteFa: String,
        coins: Int,
        completedCount: Int,
        drawableResId: Int = R.drawable.img_grandma_surprised
    ) {
        runCatching {
            val bitmap = renderPostcardBitmap(
                context = context,
                titleFa = titleFa,
                quoteFa = quoteFa,
                coins = coins,
                completedCount = completedCount,
                drawableResId = drawableResId
            )

            val dir = File(context.cacheDir, "shared_moments").apply { mkdirs() }
            val outFile = File(dir, "grandma_house_moment.png")
            FileOutputStream(outFile).use { fos ->
                bitmap.compress(Bitmap.CompressFormat.PNG, 95, fos)
            }
            bitmap.recycle()

            val uri = FileProvider.getUriForFile(
                context,
                "${context.packageName}.fileprovider",
                outFile
            )

            val shareText = "$titleFa\n«$quoteFa»\nتوی بازی خونه مادر بزرگ!"
            val sendIntent = Intent(Intent.ACTION_SEND).apply {
                type = "image/png"
                putExtra(Intent.EXTRA_STREAM, uri)
                putExtra(Intent.EXTRA_TEXT, shareText)
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }

            val chooser = Intent.createChooser(
                sendIntent,
                context.getString(R.string.share_chooser_title)
            ).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(chooser)
        }
    }

    private fun renderPostcardBitmap(
        context: Context,
        titleFa: String,
        quoteFa: String,
        coins: Int,
        completedCount: Int,
        drawableResId: Int
    ): Bitmap {
        val width = 1080
        val height = 1350
        val bmp = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bmp)

        val font = runCatching {
            ResourcesCompat.getFont(context, R.font.vazirmatn)
        }.getOrNull() ?: Typeface.DEFAULT_BOLD

        // Warm Cream Gradient Background
        val bgPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            shader = LinearGradient(
                0f, 0f, 0f, height.toFloat(),
                Color.parseColor("#FFF8EE"),
                Color.parseColor("#FFE8CE"),
                Shader.TileMode.CLAMP
            )
        }
        canvas.drawRect(0f, 0f, width.toFloat(), height.toFloat(), bgPaint)

        // Persian Turquoise Outer Border
        val borderPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#179FAD")
            style = Paint.Style.STROKE
            strokeWidth = 26f
        }
        canvas.drawRoundRect(
            RectF(36f, 36f, width - 36f, height - 36f),
            56f, 56f, borderPaint
        )

        // Inner Saffron Accent Frame
        val innerBorder = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#F27D24")
            style = Paint.Style.STROKE
            strokeWidth = 6f
        }
        canvas.drawRoundRect(
            RectF(64f, 64f, width - 64f, height - 64f),
            42f, 42f, innerBorder
        )

        // Top Game Header Pill
        val pillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#179FAD")
        }
        canvas.drawRoundRect(RectF(270f, 100f, 810f, 190f), 45f, 45f, pillPaint)

        val headerTextPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.WHITE
            textSize = 44f
            typeface = Typeface.create(font, Typeface.BOLD)
            textAlign = Paint.Align.CENTER
        }
        canvas.drawText("خونه مادر بزرگ", width / 2f, 160f, headerTextPaint)

        // Illustration Card
        val artBmp = BitmapFactory.decodeResource(context.resources, drawableResId)
        if (artBmp != null) {
            val targetRect = RectF(220f, 235f, 860f, 775f)
            val cardShadow = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.parseColor("#22000000")
            }
            canvas.drawRoundRect(
                RectF(228f, 245f, 868f, 785f),
                48f, 48f, cardShadow
            )
            val clipPath = android.graphics.Path().apply {
                addRoundRect(targetRect, 48f, 48f, android.graphics.Path.Direction.CW)
            }
            canvas.save()
            canvas.clipPath(clipPath)
            canvas.drawBitmap(artBmp, null, targetRect, Paint(Paint.ANTI_ALIAS_FLAG))
            canvas.restore()
            artBmp.recycle()
        }

        // Title Text
        val titlePaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#C95B0C")
            textSize = 52f
            typeface = Typeface.create(font, Typeface.BOLD)
        }
        drawCenteredStaticText(canvas, titleFa, titlePaint, 880, 100f, 830f)

        // Quote Box
        val quoteBg = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.WHITE
        }
        canvas.drawRoundRect(RectF(110f, 920f, 970f, 1140f), 36f, 36f, quoteBg)

        val quotePaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#3E2723")
            textSize = 40f
            typeface = Typeface.create(font, Typeface.NORMAL)
        }
        drawCenteredStaticText(canvas, "«$quoteFa»", quotePaint, 780, 150f, 965f)

        // Footer Stats Pill
        val footerPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#F27D24")
        }
        canvas.drawRoundRect(RectF(170f, 1185f, 910f, 1265f), 40f, 40f, footerPaint)

        val statTextPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.WHITE
            textSize = 36f
            typeface = Typeface.create(font, Typeface.BOLD)
            textAlign = Paint.Align.CENTER
        }
        canvas.drawText(
            "سکه‌ها: $coins   •   ماموریت‌های کامل: $completedCount",
            width / 2f,
            1238f,
            statTextPaint
        )

        return bmp
    }

    private fun drawCenteredStaticText(
        canvas: Canvas,
        text: String,
        paint: TextPaint,
        maxWidth: Int,
        xOffset: Float,
        yOffset: Float
    ) {
        val layout = StaticLayout.Builder.obtain(text, 0, text.length, paint, maxWidth)
            .setAlignment(Layout.Alignment.ALIGN_CENTER)
            .setLineSpacing(6f, 1.15f)
            .build()
        canvas.save()
        canvas.translate(xOffset, yOffset)
        layout.draw(canvas)
        canvas.restore()
    }
}
