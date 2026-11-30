package com.example.savedapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import com.example.savedapp.ui.SavedScreen
import com.example.savedapp.ui.theme.SavedAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            // الواجهة بالكامل من اليمين لليسار (دعم اللغة العربية)
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                SavedAppTheme {
                    Surface(modifier = Modifier.fillMaxSize()) {
                        SavedScreen()
                    }
                }
            }
        }
    }
}
