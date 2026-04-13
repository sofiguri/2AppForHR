package com.example.appforhr.ui.theme

import androidx.compose.material.*
import androidx.compose.runtime.Composable

private val LightColors = lightColors()

@Composable
fun AppForHRTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colors = LightColors,
        typography = Typography,
        content = content
    )
}
