package com.trishiraj.composesample.ui.component

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.trishiraj.composesample.ui.theme.ComposeSampleTheme

@Composable
fun BottomBarSample() {
    BottomAppBar {
        IconButton(onClick = { /* TODO: Handle Home click */ }) {
            Icon(Icons.Filled.Home, contentDescription = "Home")
        }
        IconButton(onClick = { /* TODO: Handle Favorite click */ }) {
            Icon(Icons.Filled.Favorite, contentDescription = "Favorite")
        }
        IconButton(onClick = { /* TODO: Handle Settings click */ }) {
            Icon(Icons.Filled.Settings, contentDescription = "Settings")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BottomBarSamplePreview() {
    ComposeSampleTheme {
        BottomBarSample()
    }
}
