package com.trishiraj.composesample.ui.component

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview

data class NavigationItem(
    val label: String,
    val icon: ImageVector,
    val contentDescription: String
)

val sampleNavigationItems = listOf(
    NavigationItem("Home", Icons.Filled.Home, "Home screen"),
    NavigationItem("Search", Icons.Filled.Search, "Search"),
    NavigationItem("Favorites", Icons.Filled.Favorite, "Favorite items"),
    NavigationItem("Profile", Icons.Filled.Person, "User profile")
)

@Composable
fun NavigationBar() {
    var selectedItem by remember { mutableStateOf(0) }

    NavigationBar(windowInsets = NavigationBarDefaults.windowInsets) {
        sampleNavigationItems.forEachIndexed { index, destination ->
            NavigationBarItem(
                selected = selectedItem == index,
                onClick = {
                    selectedItem = index
                    // Handle navigation click here
                },
                icon = {
                    Icon(
                        destination.icon,
                        contentDescription = destination.contentDescription
                    )
                },
                label = { Text(destination.label) }
            )
        }
    }
}

@Preview
@Composable
private fun NavigationBarPreview() {
    NavigationBar()
}