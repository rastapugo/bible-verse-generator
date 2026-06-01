package com.dailyquotes.bibleversesgen

import android.app.Application

class BibleVersesGenApp : Application() {
    override fun onCreate() {
        super.onCreate()
        QuoteScheduler.ensureScheduled(this)
    }
}
