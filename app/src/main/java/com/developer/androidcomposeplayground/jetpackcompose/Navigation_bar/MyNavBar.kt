package com.developer.androidcomposeplayground.jetpackcompose.Navigation_bar

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector

@Composable
fun MyNavBar() {
    val navItems=listOf(
        NavItem("Home", Icons.Default.Home),
        NavItem("Search", Icons.Default.Search),
        NavItem("Notifications", Icons.Default.Notifications),
        NavItem("Profile", Icons.Default.Person),
    )
    NavigationBar{
        navItems.forEach {item ->
            NavigationBarItem(
                selected = true,
                onClick = {  },
                icon = {
                    Icon(imageVector = item.icon,
                        contentDescription = "Home")
                },
                label = { Text(text = "Home") }
            )
        }

    }
}

data class NavItem(
    val title: String,
    val icon: ImageVector
)