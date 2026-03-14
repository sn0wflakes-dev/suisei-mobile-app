package com.sn0w.suisei.mobile.presentation.component

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sn0w.suisei.mobile.presentation.theme.CatppuccinLatte
import com.sn0w.suisei.mobile.presentation.theme.SuiseiTheme

enum class TextFieldType {
    TEXT,
    PHONE_NUMBER,
    PASSWORD
}
@Composable
fun SuiseiTextField(
    modifier: Modifier = Modifier,
    label: String,
    value: String,
    placeholder : String,
    type: TextFieldType = TextFieldType.TEXT,
    isError: Boolean = false,
    onValueChange: (String) -> Unit) {

    val isFocused = remember { mutableStateOf(false) }

    Column(modifier = modifier) {
        Text(
            text = label,
            fontSize = 16.sp,
            color = CatppuccinLatte.text
        )
        Spacer(modifier = Modifier.height(12.dp))
        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            singleLine = true,
            visualTransformation = if (type == TextFieldType.PASSWORD)
                PasswordVisualTransformation(mask = '\u2022')
            else
                VisualTransformation.None,
            textStyle = TextStyle(
                fontSize = 12.sp,
                color = CatppuccinLatte.subtext0
            ),
            modifier = Modifier
                .onFocusChanged{
                    isFocused.value = it.isFocused
                },
            decorationBox = {
                innerTextField ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .size(48.dp)
                        .border(
                            width = if (isFocused.value) 2.dp else 1.dp,
                            color = if (isFocused.value) CatppuccinLatte.maroon else CatppuccinLatte.crust,
                            shape = RoundedCornerShape(4.dp)
                        )
                        .padding(12.dp)
                ) {
                    Box(
                        contentAlignment = Alignment.CenterStart,
                        modifier = Modifier
                            .weight(1f)
                    ) {
                        if (value.isEmpty()) {
                            Text(
                                text = placeholder,
                                fontSize = 12.sp,
                                color = CatppuccinLatte.subtext0
                            )
                        }
                        innerTextField()
                    }
                }
            }
        )
        Spacer(modifier = Modifier.height(4.dp))
        if (isError) {
            Text(
                text = "Invalid username/email or password",
                fontSize = 12.sp,
                color = CatppuccinLatte.red
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SuiseiTextFieldPreview() {
    SuiseiTheme() {
        SuiseiTextField(
            label = "Username",
            value = "",
            placeholder = "Please input your Username or Email",
            onValueChange = {}
        )
    }
}