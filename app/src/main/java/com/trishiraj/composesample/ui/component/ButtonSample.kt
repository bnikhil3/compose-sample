package com.trishiraj.composesample.ui.component

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.trishiraj.composesample.ui.theme.ComposeSampleTheme

@Composable
fun ButtonSample() {
    Button(
        onClick = { /* TODO: Handle button click */ },
        modifier = Modifier.padding(16.dp)
    ) {
        Text("Click Me")
    }
}

@Preview(showBackground = true)
@Composable
fun ButtonSamplePreview() {
    ComposeSampleTheme {
        ButtonSample()
    }
}
