package com.sn0w.suisei.mobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.sn0w.suisei.mobile.presentation.navigation.ApplicationNavigation
import com.sn0w.suisei.mobile.presentation.theme.SuiseiTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SuiseiTheme {
                ApplicationNavigation()
            }
        }
    }
}