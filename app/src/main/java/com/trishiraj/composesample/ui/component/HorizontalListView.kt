package com.trishiraj.composesample.ui.component

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SampleHorizontalListView() {
    LazyRow(
        modifier = Modifier.padding(8.dp)
    ) {
        items(10) { index ->
            Text(text = "Item $index", modifier = Modifier.padding(8.dp))
        }
    }
}