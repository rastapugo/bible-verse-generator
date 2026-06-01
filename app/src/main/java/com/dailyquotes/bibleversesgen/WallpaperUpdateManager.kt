package com.dailyquotes.bibleversesgen

import android.app.WallpaperManager
import android.content.Context
import android.os.Build
import androidx.work.CoroutineWorker
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.ExistingWorkPolicy
import androidx.work.workDataOf
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.WorkerParameters
import java.util.concurrent.TimeUnit

private const val KEY_QUOTE_TEXT = "quote_text"
private const val KEY_QUOTE_REFERENCE = "quote_reference"

class QuoteWallpaperWorker(
    appContext: Context,
    workerParams: WorkerParameters,
) : CoroutineWorker(appContext, workerParams) {

    override suspend fun doWork(): Result {
        return runCatching {
            val prefs = QuotePreferences(applicationContext)
            val lastQuote = prefs.currentQuote()
            val requestedText = inputData.getString(KEY_QUOTE_TEXT)
            val requestedReference = inputData.getString(KEY_QUOTE_REFERENCE)
            val nextQuote = if (requestedText != null && requestedReference != null) {
                BibleVerse(requestedText, requestedReference)
            } else {
                QuoteRepository.randomQuote(lastQuote)
            }
            val bitmap = WallpaperQuoteRenderer.createBitmap(applicationContext, nextQuote)
            val wallpaperManager = WallpaperManager.getInstance(applicationContext)

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                wallpaperManager.setBitmap(bitmap, null, true, WallpaperManager.FLAG_LOCK)
            } else {
                wallpaperManager.setBitmap(bitmap)
            }

            prefs.saveCurrentQuote(nextQuote)
        }.fold(
            onSuccess = { Result.success() },
            onFailure = { Result.retry() },
        )
    }
}

object QuoteScheduler {
    private const val PERIODIC_WORK_NAME = "quote_wallpaper_periodic"
    private const val IMMEDIATE_WORK_NAME = "quote_wallpaper_immediate"

    fun ensureScheduled(context: Context) {
        val request = PeriodicWorkRequestBuilder<QuoteWallpaperWorker>(10, TimeUnit.MINUTES)
            .build()

        WorkManager.getInstance(context).enqueueUniquePeriodicWork(
            PERIODIC_WORK_NAME,
            ExistingPeriodicWorkPolicy.UPDATE,
            request,
        )
    }

    fun refreshNow(context: Context, quote: BibleVerse) {
        val request = OneTimeWorkRequestBuilder<QuoteWallpaperWorker>()
            .setInputData(
                workDataOf(
                    KEY_QUOTE_TEXT to quote.text,
                    KEY_QUOTE_REFERENCE to quote.reference,
                ),
            )
            .build()
        WorkManager.getInstance(context).enqueueUniqueWork(
            IMMEDIATE_WORK_NAME,
            ExistingWorkPolicy.REPLACE,
            request,
        )
    }
}
