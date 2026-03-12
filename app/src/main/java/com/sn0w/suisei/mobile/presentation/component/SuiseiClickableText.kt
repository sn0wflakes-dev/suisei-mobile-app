package com.sn0w.suisei.mobile.presentation.component

import androidx.compose.foundation.text.ClickableText
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import com.sn0w.suisei.mobile.presentation.theme.CatppuccinLatte
import com.sn0w.suisei.mobile.presentation.theme.SuiseiTheme

@Composable
fun SuiseiClickableText(
    prefix: String,
    clickableText: String,
    tag: String,
    annotation: String,
    onClickNavigate: () -> Unit,
    ) {
    val annotatedString = buildAnnotatedString {
        withStyle(
            style = SpanStyle(
                color = CatppuccinLatte.subtext1
            )
        ) {
            append(prefix)
        }
        pushStringAnnotation(tag = tag, annotation = annotation)
        withStyle(
            style = SpanStyle(
                color = CatppuccinLatte.blue,
                fontWeight = FontWeight.Medium
            )
        ) {
            append(clickableText)
        }
        pop()
    }

    ClickableText(
        text = annotatedString,
        onClick = { offset ->
            annotatedString
                .getStringAnnotations(tag = tag, start = offset, end = offset)
                .firstOrNull()?.let {
                    onClickNavigate()
                }
        }
    )
}

@Preview(showBackground = true)
@Composable
fun SuiseiClickableTextPreview() {
    SuiseiTheme() {
        SuiseiClickableText(
            prefix = "Didn’t have account, ",
            clickableText = "create one",
            tag = "REGISTER",
            annotation = "register",
            onClickNavigate = {}
        )
    }
}