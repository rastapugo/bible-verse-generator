package com.dailyquotes.bibleversesgen

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.RadialGradient
import android.graphics.RectF
import android.graphics.Shader
import android.text.Layout
import android.text.StaticLayout
import android.text.TextPaint
import kotlin.math.min

object WallpaperQuoteRenderer {
    fun createBitmap(context: Context, quote: BibleVerse): Bitmap {
        val displayMetrics = context.resources.displayMetrics
        val width = maxOf(displayMetrics.widthPixels, 1080)
        val height = maxOf(displayMetrics.heightPixels, 1920)
        val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)

        drawBackground(canvas, width, height)
        drawAccent(canvas, width, height)
        drawLight(canvas, width, height)
        drawQuote(canvas, width, height, quote)
        return bitmap
    }

    private fun drawBackground(canvas: Canvas, width: Int, height: Int) {
        val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            shader = LinearGradient(
                0f,
                0f,
                0f,
                height.toFloat(),
                intArrayOf(
                    Color.parseColor("#F9FDFF"),
                    Color.parseColor("#DDF2FF"),
                    Color.parseColor("#FFF4CF"),
                ),
                floatArrayOf(0f, 0.56f, 1f),
                Shader.TileMode.CLAMP,
            )
        }
        canvas.drawRect(0f, 0f, width.toFloat(), height.toFloat(), paint)
    }

    private fun drawAccent(canvas: Canvas, width: Int, height: Int) {
        val accentPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#E7B844")
            alpha = 72
        }
        val rect = RectF(
            width * 0.08f,
            height * 0.12f,
            width * 0.92f,
            height * 0.88f,
        )
        canvas.drawRoundRect(rect, 48f, 48f, accentPaint)

        val framePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeWidth = width * 0.006f
            color = Color.parseColor("#FFFFFF")
            alpha = 170
        }
        canvas.drawRoundRect(rect, 48f, 48f, framePaint)
    }

    private fun drawLight(canvas: Canvas, width: Int, height: Int) {
        val glowPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            shader = RadialGradient(
                width * 0.5f,
                height * 0.12f,
                width * 0.72f,
                intArrayOf(
                    Color.argb(190, 255, 255, 255),
                    Color.argb(105, 255, 226, 143),
                    Color.argb(0, 255, 226, 143),
                ),
                floatArrayOf(0f, 0.42f, 1f),
                Shader.TileMode.CLAMP,
            )
        }
        canvas.drawCircle(width * 0.5f, height * 0.12f, width * 0.72f, glowPaint)
    }

    private fun drawQuote(canvas: Canvas, width: Int, height: Int, quote: BibleVerse) {
        val horizontalPadding = width * 0.12f
        val quoteWidth = (width - (horizontalPadding * 2)).toInt()

        val quotePaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#173A56")
            textSize = min(width, height) * 0.055f
        }
        val referencePaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#A97612")
            textSize = min(width, height) * 0.028f
            letterSpacing = 0.04f
        }

        val quoteText = "\"${quote.text}\""
        val quoteLayout = StaticLayout.Builder
            .obtain(quoteText, 0, quoteText.length, quotePaint, quoteWidth)
            .setAlignment(Layout.Alignment.ALIGN_NORMAL)
            .setLineSpacing(0f, 1.12f)
            .build()

        val referenceText = quote.reference.uppercase()
        val referenceLayout = StaticLayout.Builder
            .obtain(referenceText, 0, referenceText.length, referencePaint, quoteWidth)
            .setAlignment(Layout.Alignment.ALIGN_NORMAL)
            .build()

        val totalHeight = quoteLayout.height + referenceLayout.height + 48
        val startY = ((height - totalHeight) / 2f).coerceAtLeast(height * 0.18f)

        canvas.save()
        canvas.translate(horizontalPadding, startY)
        quoteLayout.draw(canvas)
        canvas.translate(0f, (quoteLayout.height + 48).toFloat())
        referenceLayout.draw(canvas)
        canvas.restore()
    }
}
