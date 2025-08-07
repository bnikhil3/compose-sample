package com.trishiraj.composesample.ui.component

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.trishiraj.composesample.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SampleTopAppBar() {
    TopAppBar(
        title = {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    modifier = Modifier.size(34.dp),
                    painter = painterResource(id = R.drawable.close_square_svgrepo_com),
                    contentDescription = null
                )
                Text(text = "Sample Test")
            }
        },
        actions = {
            IconButton(onClick = { /* Handle warning icon press */ }) {
                Icon(
                    imageVector = Icons.Filled.Warning,
                    contentDescription = "Warning"
                )
            }
        }
    )
}

@Preview
@Composable
fun SampleTopAppBarPreview() {
    SampleTopAppBar()
}
