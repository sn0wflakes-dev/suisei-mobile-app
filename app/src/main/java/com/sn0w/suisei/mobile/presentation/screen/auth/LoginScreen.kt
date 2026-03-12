package com.sn0w.suisei.mobile.presentation.screen.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sn0w.suisei.mobile.presentation.component.SuiseiButton
import com.sn0w.suisei.mobile.presentation.component.SuiseiClickableText
import com.sn0w.suisei.mobile.presentation.component.SuiseiTextField
import com.sn0w.suisei.mobile.presentation.theme.CatppuccinLatte
import com.sn0w.suisei.mobile.presentation.theme.SuiseiTheme

@Composable
fun LoginScreen(
    onNavigateToRegister: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(CatppuccinLatte.base)
            .padding(16.dp, 24.dp)
    ) {
        LoginContent(
            onNavigateToRegister
        )
    }
}

@Composable
private fun LoginContent(
    onNavigateToRegister: () -> Unit
) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column() {
        Column {
            Text(
                text =  "Welcome Back \uD83D\uDC4B",
                fontSize = 24.sp,
                color = CatppuccinLatte.text
            )
            Text(
                text = "Please enter your username and password.",
                fontSize = 12.sp,
                color = CatppuccinLatte.subtext0
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Column() {
            SuiseiTextField(
                label = "Username",
                value = username,
                placeholder = "Please input your Username or Email",
                onValueChange = {username = it}
            )

            Spacer(modifier = Modifier.height(16.dp))

            SuiseiTextField(
                label = "Password",
                value = password,
                isSecret = true,
                placeholder = "Please input your Password",
                onValueChange = {password = it}
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            SuiseiButton(
                label = "Login",
                onClick = {}
            )

            Spacer(modifier = Modifier.height(8.dp))

            SuiseiClickableText(
                prefix = "Didn’t have account, ",
                clickableText = "create one",
                tag = "REGISTER",
                annotation = "register",
                onClickNavigate = onNavigateToRegister
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun LoginContentPreview() {
    SuiseiTheme() {
        LoginScreen(
            onNavigateToRegister = {}
        )
    }
}