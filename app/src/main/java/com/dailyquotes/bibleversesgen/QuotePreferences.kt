package com.dailyquotes.bibleversesgen

import android.content.Context

class QuotePreferences(context: Context) {
    private val prefs = context.getSharedPreferences("bible_verses_gen_prefs", Context.MODE_PRIVATE)

    fun saveCurrentQuote(quote: BibleVerse) {
        prefs.edit()
            .putString(KEY_TEXT, quote.text)
            .putString(KEY_REFERENCE, quote.reference)
            .apply()
    }

    fun currentQuote(): BibleVerse? {
        val text = prefs.getString(KEY_TEXT, null) ?: return null
        val reference = prefs.getString(KEY_REFERENCE, null) ?: return null
        return BibleVerse(text, reference)
    }

    companion object {
        private const val KEY_TEXT = "quote_text"
        private const val KEY_REFERENCE = "quote_reference"
    }
}
