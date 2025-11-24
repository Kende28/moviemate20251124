package com.example.moviemate.ui.screens

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavController

@Composable
fun MovieScreen() {
    val context = LocalContext.current
    var title by remember { mutableStateOf("") }
    var year by remember { mutableStateOf(0) }
    var seen by remember { mutableStateOf(false) }
    var rating by remember { mutableStateOf(1) }

    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.Top) {
        Text("${title} (${year})")
        Checkbox(checked = false, onCheckedChange = {})
    }
}