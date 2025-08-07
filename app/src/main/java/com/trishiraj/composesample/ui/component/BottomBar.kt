package com.trishiraj.composesample.ui.component

import androidx.compose.material3.Text
import androidx.compose.material3.BottomAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun SampleBottomBar() {
    BottomAppBar {
        Text(text = "Sample BottomBar")
    }
}

@Preview(showBackground = true)
@Composable
fun SampleBottomBarPreview() {
    SampleBottomBar()
}