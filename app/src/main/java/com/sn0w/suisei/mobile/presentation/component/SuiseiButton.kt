package com.sn0w.suisei.mobile.presentation.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sn0w.suisei.mobile.presentation.theme.CatppuccinLatte
import com.sn0w.suisei.mobile.presentation.theme.SuiseiTheme

enum class SuiseiButtonVariant {
    PRIMARY,
    SECONDARY,
    OUTLINE,
    GHOST
}

enum class SuiseiButtonSize {
    LARGE,
    MEDIUM,
    SMALL
}

@Composable
fun SuiseiButton(
    label : String,
    onClick : () -> Unit,
    modifier: Modifier = Modifier,
    variant : SuiseiButtonVariant = SuiseiButtonVariant.PRIMARY,
    size: SuiseiButtonSize = SuiseiButtonSize.MEDIUM,
    isEnabled: Boolean = true
) {
   val backgroundColor = when {
       !isEnabled -> CatppuccinLatte.overlay1
       variant == SuiseiButtonVariant.PRIMARY -> CatppuccinLatte.maroon
       variant == SuiseiButtonVariant.SECONDARY -> CatppuccinLatte.maroon
       else -> Color.Transparent
   }

    val textColor = when {
        !isEnabled -> CatppuccinLatte.text
        variant == SuiseiButtonVariant.PRIMARY -> CatppuccinLatte.base
        variant == SuiseiButtonVariant.SECONDARY -> CatppuccinLatte.base
        else -> CatppuccinLatte.maroon
    }

    val borderColor = when (variant) {
        SuiseiButtonVariant.OUTLINE -> CatppuccinLatte.maroon
        else -> Color.Transparent
    }

    val fontSize = when (size) {
        SuiseiButtonSize.LARGE -> 18.sp
        SuiseiButtonSize.MEDIUM -> 16.sp
        SuiseiButtonSize.SMALL -> 14.sp
    }

    val roundedSize = when (size) {
        SuiseiButtonSize.LARGE -> 12.dp
        SuiseiButtonSize.MEDIUM -> 8.dp
        SuiseiButtonSize.SMALL -> 4.dp
    }

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .clip(RoundedCornerShape(roundedSize))
            .background(backgroundColor)
            .border(1.dp, borderColor, RoundedCornerShape(roundedSize))
            .clickable(enabled = isEnabled) {onClick()}
            .padding(12.dp)
            .fillMaxWidth()
    ) {
        Text(
            text = label,
            color = textColor,
            fontSize = fontSize,
            fontWeight = FontWeight.SemiBold
        )
    }

}

@Preview(showBackground = true)
@Composable
fun SuiseiButtonPreview() {
    SuiseiTheme() {
        SuiseiButton(
            label = "Button",
            onClick = {}
        )
    }
}