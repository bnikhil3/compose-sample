package com.trishiraj.composesample.ui.component

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.trishiraj.composesample.ui.theme.ComposeSampleTheme

@Composable
fun GridViewSample() {
    val items = (1..10).toList()
    LazyVerticalGrid(
        columns = GridCells.Fixed(3),
        modifier = Modifier.padding(8.dp)
    ) {
        items(items) { item ->
            Card(
                modifier = Modifier
                    .padding(4.dp)
                    .aspectRatio(1f)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(text = "Item $item")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GridViewSamplePreview() {
    ComposeSampleTheme {
        GridViewSample()
    }
}
