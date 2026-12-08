package com.usmantv

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.usmantv.ui.UsmanTvApp
import com.usmantv.ui.theme.UsmanTvTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            UsmanTvTheme { UsmanTvApp() }
        }
    }
}
