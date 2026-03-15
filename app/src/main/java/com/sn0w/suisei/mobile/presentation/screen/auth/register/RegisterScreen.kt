package com.sn0w.suisei.mobile.presentation.screen.auth.register

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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
import com.sn0w.suisei.mobile.presentation.screen.auth.RegisterUiState
import com.sn0w.suisei.mobile.presentation.theme.CatppuccinLatte
import com.sn0w.suisei.mobile.presentation.theme.SuiseiTheme

@Composable
fun RegisterScreen(
    onNavigateToLogin: () -> Unit,
    onNavigateToVerify: () -> Unit,
    viewModel: RegisterViewModel = hiltViewModel()
) {
    val uiState = viewModel.uiState

    LaunchedEffect(uiState.isSuccess) {
        if (uiState.isSuccess) {
            onNavigateToVerify()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(CatppuccinLatte.base)
            .windowInsetsPadding(WindowInsets.safeDrawing)
            .padding(16.dp, 24.dp)
    ) {
        RegisterContent(
            uiState = uiState,
            onFirstNameChange = viewModel::onFirstNameChange,
            onLastNameChange = viewModel::onLastNameChange,
            onUsernameChange = viewModel::onUsernameChange,
            onEmailChange = viewModel::onEmailChange,
            onPhoneNumberChange = viewModel::onPhoneNumberChange,
            onPasswordChange = viewModel::onPasswordChange,
            onConfirmPasswordChange = viewModel::onConfirmPasswordChange,
            onRegisterClick = viewModel::register,
            onNavigateToLogin
        )
    }
}

@Composable
fun RegisterContent(
    uiState: RegisterUiState,
    onFirstNameChange: (String) -> Unit,
    onLastNameChange: (String) -> Unit,
    onUsernameChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onPhoneNumberChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onConfirmPasswordChange: (String) -> Unit,
    onRegisterClick: () -> Unit,
    onNavigateToLogin: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .imePadding()
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
        ) {
            Text(
                text =  "Welcome to Suisei \uD83D\uDC4B",
                fontSize = 24.sp,
                color = CatppuccinLatte.text
            )
            Text(
                text = "Create an account for using suisei, please enter your personal information",
                fontSize = 12.sp,
                color = CatppuccinLatte.subtext0
            )

            Spacer(modifier = Modifier.height(24.dp))

            SuiseiTextField(
                type = TextFieldType.NAME,
                label = "First name",
                secondLabel = "Last name",
                firstName = uiState.firstName,
                lastName = uiState.lastName,
                placeholder = "First name",
                secondPlaceholder = "Last name",
                isError = uiState.nameOnError.isNotEmpty(),
                errorMessage = uiState.nameOnError,
                onFirstNameValueChange = onFirstNameChange,
                onLastNameValueChange = onLastNameChange
            )

            Spacer(modifier = Modifier.height(16.dp))

            SuiseiTextField(
                label = "Username",
                value = uiState.username,
                placeholder = "Please input your username",
                isError = uiState.usernameOnError.isNotEmpty(),
                errorMessage = uiState.usernameOnError,
                onValueChange = onUsernameChange,
            )

            Spacer(modifier = Modifier.height(16.dp))

            SuiseiTextField(
                label = "Email",
                value = uiState.email,
                placeholder = "Please input your email",
                isError = uiState.emailOnError.isNotEmpty(),
                errorMessage = uiState.emailOnError,
                onValueChange = onEmailChange,
            )

            Spacer(modifier = Modifier.height(16.dp))

            SuiseiTextField(
                label = "Phone Number",
                phoneNumber = uiState.phoneNumber,
                placeholder = "Please input your phone number",
                type = TextFieldType.PHONE_NUMBER,
                isError = uiState.phoneNumberOnError.isNotEmpty(),
                errorMessage = uiState.phoneNumberOnError,
                onValueChange = onPhoneNumberChange,
            )

            Spacer(modifier = Modifier.height(16.dp))

            SuiseiTextField(
                label = "Password",
                value = uiState.password,
                isSecret = true,
                placeholder = "Please input your Password",
                errorMessage = uiState.passwordOnError,
                isError = uiState.passwordOnError.isNotEmpty(),
                onValueChange = onPasswordChange,
            )

            Spacer(modifier = Modifier.height(16.dp))

            SuiseiTextField(
                label = "Confirm Password",
                value = uiState.confirmPassword,
                isSecret = true,
                placeholder = "Please input your Password again",
                errorMessage = uiState.confirmPasswordOnError,
                isError = uiState.confirmPasswordOnError.isNotEmpty(),
                onValueChange = onConfirmPasswordChange,
            )

            Spacer(modifier = Modifier.height(24.dp))

        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            SuiseiButton(
                label = if (uiState.isLoading) "Loading..." else "Register",
                onClick = onRegisterClick
            )

            Spacer(modifier = Modifier.height(8.dp))

            SuiseiClickableText(
                prefix = "Already have account, ",
                clickableText = "login",
                tag = "LOGIN",
                annotation = "login",
                onClickNavigate = onNavigateToLogin
            )
        }

    }
}

@Preview(showBackground = true)
@Composable
fun RegisterContentPreview() {
    SuiseiTheme {
        RegisterScreen(
            onNavigateToLogin = {},
            onNavigateToVerify = {}
        )
    }
}