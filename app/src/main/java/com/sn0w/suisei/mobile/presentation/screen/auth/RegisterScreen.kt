package com.sn0w.suisei.mobile.presentation.screen.auth

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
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
import com.sn0w.suisei.mobile.presentation.component.SuiseiTextField
import com.sn0w.suisei.mobile.presentation.theme.CatppuccinLatte
import com.sn0w.suisei.mobile.presentation.theme.SuiseiTheme

@Composable
fun RegisterScreen() {

}

@Composable
fun RegisterContent() {
    var firstName by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    var username by remember { mutableStateOf("") }


    Column() {
        Column {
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
        }
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            SuiseiTextField(
                label = "First Name",
                value = firstName,
                placeholder = "First name",
                onValueChange = { firstName = it },
                modifier = Modifier.weight(1f)
            )

            Spacer(modifier = Modifier.width(8.dp))

            SuiseiTextField(
                label = "Last Name",
                value = lastName,
                placeholder = "Last name",
                onValueChange = { lastName = it },
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        SuiseiTextField(
            label = "Username",
            value = username,
            placeholder = "Please input your username",
            onValueChange = { firstName = it },
        )

        Spacer(modifier = Modifier.height(16.dp))

        SuiseiTextField(
            label = "Email",
            value = username,
            placeholder = "Please input your email",
            onValueChange = { firstName = it },
        )

        Spacer(modifier = Modifier.height(16.dp))

        SuiseiTextField(
            label = "Phone Number",
            value = username,
            placeholder = "Please input your phone number",
            onValueChange = { firstName = it },
        )
    }
}

@Preview(showBackground = true)
@Composable
fun RegisterContentPreview() {
    SuiseiTheme() {
        RegisterContent()
    }
}