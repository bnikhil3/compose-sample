package com.trishiraj.composesample.ui.component

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.trishiraj.composesample.ui.theme.ComposeSampleTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopAppBarSample() {
    TopAppBar(
        title = { Text("TopAppBar Sample") },
        navigationIcon = {
            IconButton(onClick = { /* TODO: Handle navigation icon click */ }) {
                Icon(Icons.Filled.ArrowBack, contentDescription = "Back")
            }
        },
        actions = {
            IconButton(onClick = { /* TODO: Handle search icon click */ }) {
                Icon(Icons.Filled.Search, contentDescription = "Search")
            }
            IconButton(onClick = { /* TODO: Handle more options icon click */ }) {
                Icon(Icons.Filled.MoreVert, contentDescription = "More options")
            }
        }
    )
}

@Preview(showBackground = true)
@Composable
fun TopAppBarSamplePreview() {
    ComposeSampleTheme {
        TopAppBarSample()
    }
}
