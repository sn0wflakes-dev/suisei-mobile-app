package com.sn0w.suisei.mobile.presentation.component

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sn0w.suisei.mobile.R
import com.sn0w.suisei.mobile.presentation.theme.CatppuccinLatte
import com.sn0w.suisei.mobile.presentation.theme.SuiseiTheme

enum class TextFieldType {
    TEXT,
    PHONE_NUMBER,
    NAME
}
@Composable
fun SuiseiTextField(
    modifier: Modifier = Modifier,
    label: String,
    secondLabel: String = "",
    phoneNumber: String = "",
    firstName: String = "",
    lastName: String = "",
    value: String = "",
    placeholder : String,
    secondPlaceholder: String = "",
    errorMessage: String = "",
    type: TextFieldType = TextFieldType.TEXT,
    isSecret: Boolean = false,
    isError: Boolean = false,
    onFirstNameValueChange: (String) -> Unit = {},
    onLastNameValueChange: (String) -> Unit = {},
    onValueChange: (String) -> Unit = {}) {

    when (type) {
        TextFieldType.NAME -> SuiseiTextFieldName(
            modifier = modifier,
            label = label,
            secondLabel = secondLabel,
            placeholder = placeholder,
            secondPlaceholder = secondPlaceholder,
            isError = isError,
            errorMessage = errorMessage,
            firstName = firstName,
            lastName = lastName,
            onFirstNameValueChange = onFirstNameValueChange,
            onLastNameValueChange = onLastNameValueChange
        )
        TextFieldType.PHONE_NUMBER -> SuiseiTextFieldPhoneNumber(
            modifier = modifier,
            label = label,
            phoneNumber = phoneNumber,
            placeholder = placeholder,
            isError = isError,
            errorMessage = errorMessage,
            onValueChange = onValueChange
        )

        else -> SuiseiTextFieldText(
            modifier = modifier,
            label = label,
            value = value,
            placeholder = placeholder,
            isSecret = isSecret,
            isError = isError,
            errorMessage = errorMessage,
            onValueChange = onValueChange,
        )
    }
}

@Composable
fun SuiseiTextFieldText(
    modifier: Modifier = Modifier,
    label: String,
    value: String,
    placeholder : String,
    isSecret: Boolean = false,
    isError: Boolean = false,
    errorMessage: String = "",
    onValueChange: (String) -> Unit
) {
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
            visualTransformation = if (isSecret)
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
                text = errorMessage,
                fontSize = 12.sp,
                color = CatppuccinLatte.red
            )
        }
    }
}

@Composable
fun SuiseiTextFieldPhoneNumber(
    modifier: Modifier = Modifier,
    label: String,
    countryCode: String = "ID",
    phoneNumber: String,
    placeholder : String,
    isError: Boolean = false,
    errorMessage: String = "",
    onValueChange: (String) -> Unit
) {
    val isPhoneNumberFocused = remember { mutableStateOf(false) }
    val isCountryCodeFocused = remember { mutableStateOf(false) }


    Column(modifier = modifier) {
        Text(
            text = label,
            fontSize = 16.sp,
            color = CatppuccinLatte.text
        )
        Spacer(modifier = Modifier.height(12.dp))
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .fillMaxWidth()
        ) {
            BasicTextField(
                value = countryCode,
                onValueChange = onValueChange,
                singleLine = true,
                textStyle = TextStyle(
                    fontSize = 12.sp,
                    color = CatppuccinLatte.subtext0
                ),
                enabled = false,
                modifier = Modifier
                    .onFocusChanged{
                        isCountryCodeFocused.value = it.isFocused
                    }
                    .width(72.dp),
                decorationBox = {
                        innerTextField ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .size(48.dp)
                            .border(
                                width = if (isCountryCodeFocused.value) 2.dp else 1.dp,
                                color = if (isCountryCodeFocused.value) CatppuccinLatte.maroon else CatppuccinLatte.crust,
                                shape = RoundedCornerShape(4.dp)
                            )
                            .padding(12.dp)
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.id___indonesia),
                            contentDescription = "Indonesia Flag",
                            tint = Color.Unspecified,
                            modifier = Modifier.size(20.dp)
                        )

                        Spacer(modifier = Modifier.width(10.dp))

                        Box(
                            contentAlignment = Alignment.CenterStart,
                            modifier = Modifier
                                .weight(1f)
                        ) {
                            if (countryCode.isEmpty()) {
                                Text(
                                    text = "ID",
                                    fontSize = 12.sp,
                                    color = CatppuccinLatte.subtext0,
                                    fontWeight = FontWeight.Normal
                                )
                            }
                            innerTextField()
                        }
                    }
                }
            )
            BasicTextField(
                value = phoneNumber,
                onValueChange = onValueChange,
                singleLine = true,
                textStyle = TextStyle(
                    fontSize = 12.sp,
                    color = CatppuccinLatte.subtext0
                ),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier
                    .onFocusChanged{
                        isPhoneNumberFocused.value = it.isFocused
                    }
                    .weight(1f),
                decorationBox = {
                        innerTextField ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .size(48.dp)
                            .border(
                                width = if (isPhoneNumberFocused.value) 2.dp else 1.dp,
                                color = if (isPhoneNumberFocused.value) CatppuccinLatte.maroon else CatppuccinLatte.crust,
                                shape = RoundedCornerShape(4.dp)
                            )
                            .padding(12.dp)
                    ) {
                        Box(
                            contentAlignment = Alignment.CenterStart,
                            modifier = Modifier
                                .weight(1f)
                        ) {
                            if (phoneNumber.isEmpty()) {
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
        }
        Spacer(modifier = Modifier.height(4.dp))
        if (isError) {
            Text(
                text = errorMessage,
                fontSize = 12.sp,
                color = CatppuccinLatte.red
            )
        }
    }
}

@Composable
fun SuiseiTextFieldName(
    modifier: Modifier = Modifier,
    label: String,
    secondLabel: String = "",
    firstName: String,
    lastName: String,
    placeholder : String,
    secondPlaceholder: String,
    isError: Boolean = false,
    errorMessage: String = "",
    onFirstNameValueChange: (String) -> Unit,
    onLastNameValueChange: (String) -> Unit
) {
    val isFirstNameFocused = remember { mutableStateOf(false) }
    val isLastNameFocused = remember { mutableStateOf(false) }

    Column(modifier = modifier) {
        Row{
            Column(
                modifier = Modifier
                    .weight(1f)
            ) {
                Text(
                    text = label,
                    fontSize = 16.sp,
                    color = CatppuccinLatte.text
                )
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                ) {
                    BasicTextField(
                        value = firstName,
                        onValueChange = onFirstNameValueChange,
                        singleLine = true,
                        textStyle = TextStyle(
                            fontSize = 12.sp,
                            color = CatppuccinLatte.subtext0
                        ),
                        modifier = Modifier
                            .onFocusChanged{ isFirstNameFocused.value = it.isFocused },
                        decorationBox = {
                                innerTextField ->
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .size(48.dp)
                                    .border(
                                        width = if (isFirstNameFocused.value) 2.dp else 1.dp,
                                        color = if (isFirstNameFocused.value) CatppuccinLatte.maroon else CatppuccinLatte.crust,
                                        shape = RoundedCornerShape(4.dp)
                                    )
                                    .padding(12.dp)
                            ) {
                                Box(
                                    contentAlignment = Alignment.CenterStart,
                                    modifier = Modifier
                                        .weight(1f)
                                ) {
                                    if (firstName.isEmpty()) {
                                        Text(
                                            text = placeholder,
                                            fontSize = 12.sp,
                                            color = CatppuccinLatte.subtext0,
                                            fontWeight = FontWeight.Normal
                                        )
                                    }
                                    innerTextField()
                                }
                            }
                        }
                    )
                }
            }
            Spacer(modifier = Modifier.width(8.dp))
            Column(
                modifier = Modifier
                    .weight(1f)
            ) {
                Text(
                    text = secondLabel,
                    fontSize = 16.sp,
                    color = CatppuccinLatte.text
                )
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                ) {
                    BasicTextField(
                        value = lastName,
                        onValueChange = onLastNameValueChange,
                        singleLine = true,
                        textStyle = TextStyle(
                            fontSize = 12.sp,
                            color = CatppuccinLatte.subtext0
                        ),
                        modifier = Modifier
                            .onFocusChanged{ isLastNameFocused.value = it.isFocused },
                        decorationBox = {
                                innerTextField ->
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .size(48.dp)
                                    .border(
                                        width = if (isLastNameFocused.value) 2.dp else 1.dp,
                                        color = if (isLastNameFocused.value) CatppuccinLatte.maroon else CatppuccinLatte.crust,
                                        shape = RoundedCornerShape(4.dp)
                                    )
                                    .padding(12.dp)
                            ) {
                                Box(
                                    contentAlignment = Alignment.CenterStart,
                                    modifier = Modifier
                                        .weight(1f)
                                ) {
                                    if (lastName.isEmpty()) {
                                        Text(
                                            text = secondPlaceholder,
                                            fontSize = 12.sp,
                                            color = CatppuccinLatte.subtext0,
                                            fontWeight = FontWeight.Normal
                                        )
                                    }
                                    innerTextField()
                                }
                            }
                        }
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(4.dp))
        if (isError) {
            Text(
                text = errorMessage,
                fontSize = 12.sp,
                color = CatppuccinLatte.red
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SuiseiTextFieldPreview() {
    SuiseiTheme {
        SuiseiTextField(
            label = "First Name",
            secondLabel = "Last Name",
            value = "",
            placeholder = "First name",
            secondPlaceholder = "Last name",
            onValueChange = {},
            isError = true,
            errorMessage = "First name can't be null or empty",
            type = TextFieldType.NAME
        )
    }
}