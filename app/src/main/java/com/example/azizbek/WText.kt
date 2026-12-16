package com.example.azizbek

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp
import org.w3c.dom.Text

@Composable
fun Wtext(label: String, fonsize: TextUnit = 48.sp) {
    Text(
        text = label,
        fontSize = fontSize,
        color = Color.Black
    )
}
