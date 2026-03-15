package com.sn0w.suisei.mobile.presentation.screen.auth.login

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.sn0w.suisei.mobile.presentation.component.SuiseiButton
import com.sn0w.suisei.mobile.presentation.component.SuiseiClickableText
import com.sn0w.suisei.mobile.presentation.component.SuiseiTextField
import com.sn0w.suisei.mobile.presentation.component.TextFieldType
import com.sn0w.suisei.mobile.presentation.screen.auth.LoginUiState
import com.sn0w.suisei.mobile.presentation.theme.CatppuccinLatte
import com.sn0w.suisei.mobile.presentation.theme.SuiseiTheme

@Composable
fun LoginScreen(
    onNavigateToRegister: () -> Unit,
    onNavigateToHome: () -> Unit,
    viewModel: LoginViewModel = hiltViewModel()
) {
    val uiState = viewModel.uiState

    LaunchedEffect(uiState.isSuccess) {
        if (uiState.isSuccess) {
            onNavigateToHome()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(CatppuccinLatte.base)
            .windowInsetsPadding(WindowInsets.safeDrawing)
            .padding(16.dp, 24.dp)
    ) {
        LoginContent(
            uiState = uiState,
            onIdentifierChange = viewModel::onIdentifierChange,
            onPasswordChange = viewModel::onPasswordChange,
            onLoginClick = viewModel::login,
            onNavigateToRegister
        )
    }
}

@Composable
private fun LoginContent(
    uiState: LoginUiState,
    onIdentifierChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onLoginClick: () -> Unit,
    onNavigateToRegister: () -> Unit
) {
    Column {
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

        Column {
            SuiseiTextField(
                label = "Username",
                value = uiState.identifier,
                placeholder = "Please input your Username or Email",
                isError = !uiState.errorMessage.isEmpty(),
                errorMessage = "Invalid Username/Email or Password",
                onValueChange = onIdentifierChange
            )

            Spacer(modifier = Modifier.height(16.dp))

            SuiseiTextField(
                label = "Password",
                value = uiState.password,
                type = TextFieldType.TEXT,
                isSecret = true,
                placeholder = "Please input your Password",
                isError = !uiState.errorMessage.isEmpty(),
                errorMessage = "Invalid Username/Email or Password",
                onValueChange = onPasswordChange
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            SuiseiButton(
                label = if (uiState.isLoading) "Loading..." else "Login",
                onClick = onLoginClick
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
private fun LoginScreenPreview() {
    SuiseiTheme {
        LoginScreen(
            onNavigateToHome = {},
            onNavigateToRegister = {}
        )
    }
}