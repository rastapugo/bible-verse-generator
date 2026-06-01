package com.dailyquotes.bibleversesgen

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private const val WallpaperTargetNote =
    "Target: lock screen only. Android treats this as a lock-screen wallpaper, not a separate screensaver."

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        QuoteScheduler.ensureScheduled(this)

        val prefs = QuotePreferences(this)
        setContent {
            MaterialTheme {
                Surface {
                    BibleVersesScreen(
                        initialQuote = prefs.currentQuote() ?: QuoteRepository.defaultQuote(),
                        onRefreshNow = { quote ->
                            QuoteScheduler.refreshNow(this, quote)
                            prefs.saveCurrentQuote(quote)
                            Toast.makeText(
                                this,
                                "A new lock-screen verse is being applied.",
                                Toast.LENGTH_SHORT,
                            ).show()
                        },
                    )
                }
            }
        }
    }
}

@Composable
private fun BibleVersesScreen(
    initialQuote: BibleVerse,
    onRefreshNow: (BibleVerse) -> Unit,
) {
    var currentQuote by remember { mutableStateOf(initialQuote) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(Color(0xFFF9FDFF), Color(0xFFDDF2FF), Color(0xFFFFF4CF)),
                ),
            ),
    ) {
        Scaffold(
            containerColor = Color.Transparent,
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(horizontal = 22.dp, vertical = 24.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(18.dp),
            ) {
                Text(
                    text = "Christian Lock Screen",
                    color = Color(0xFF254763),
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Medium,
                )
                Text(
                    text = "A new uplifting KJV Bible verse is rendered onto your lock screen every 10 minutes.",
                    color = Color(0xCC254763),
                    style = MaterialTheme.typography.bodyMedium,
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .width(2.dp)
                            .height(140.dp)
                            .background(Color(0xCCDAA520)),
                    )
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .padding(top = 2.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Text(
                            text = currentQuote.text,
                            color = Color(0xFF173A56),
                            fontSize = 30.sp,
                            lineHeight = 38.sp,
                            fontWeight = FontWeight.Light,
                        )
                        Text(
                            text = currentQuote.reference,
                            color = Color(0xFFC69325),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            letterSpacing = 1.8.sp,
                        )
                        Text(
                            text = WallpaperTargetNote,
                            color = Color(0x99254763),
                            style = MaterialTheme.typography.bodySmall,
                        )
                    }
                }

                Button(
                    onClick = {
                        currentQuote = QuoteRepository.randomQuote(currentQuote)
                        onRefreshNow(currentQuote)
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFE7B844),
                        contentColor = Color(0xFF173A56),
                    ),
                    contentPadding = PaddingValues(vertical = 12.dp),
                ) {
                    Text(
                        text = "Apply a new verse",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                    )
                }

                Text(
                    text = "Verses are stored on this device and no account is required.",
                    color = Color(0x80254763),
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 24.dp),
                )
            }
        }
    }
}
