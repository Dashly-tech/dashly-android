package com.alizadeturkan.dashly.presentation.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp

@Composable
fun AppTitle(
    text: String,
    modifier: Modifier = Modifier,
    style: TextStyle = MaterialTheme.typography.headlineMedium,
    fontSize: TextUnit,
    fontWeight: FontWeight? = FontWeight.Bold,
    brush: Brush? = null,
    color: Color = Color.White
) {
    val finalStyle = style.copy(
        fontSize = fontSize,
        fontWeight = fontWeight ?: style.fontWeight,
        brush = brush
    )

    Text(
        text = text,
        modifier = modifier,
        style = finalStyle,
        color = if (brush == null) color else Color.Unspecified,
        textAlign = TextAlign.Center,
    )
}