package com.sn0w.suisei.mobile.presentation.screen.auth.verify

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.sn0w.suisei.mobile.presentation.theme.CatppuccinLatte
import com.sn0w.suisei.mobile.presentation.theme.SuiseiTheme

@Composable
fun VerifyScreen() {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .fillMaxSize()
            .background(CatppuccinLatte.base)
            .windowInsetsPadding(WindowInsets.safeDrawing)
            .padding(16.dp, 24.dp)
    ) {
        VerifyContent()
    }
}

@Composable
fun VerifyContent() {
    Column() {
        Text(
            text = "This is verify screen"
        )
    }
}

@Preview
@Composable
fun VerifyScreenPreview() {
    SuiseiTheme() {
        VerifyScreen()
    }
}