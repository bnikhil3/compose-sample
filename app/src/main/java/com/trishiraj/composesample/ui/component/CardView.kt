package com.trishiraj.composesample.ui.component

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun SampleCardView() {
    Card(modifier = Modifier.padding(8.dp)) {
        Text(text = "Sample CardView", modifier = Modifier.padding(16.dp))
    }
}

@Preview(showBackground = true)
@Composable
fun SampleCardViewPreview() {
    SampleCardView()
}