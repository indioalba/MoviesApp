package com.indioalba.moviesapp.ui.screens.detail

import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontWeight

@Composable
fun TextKeyValue(text: String, value: String) {
    Row {
        Text(text = text, fontWeight = FontWeight.Bold)
        Text(text = value)
    }
}