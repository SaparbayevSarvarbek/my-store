package com.sarvarbeksarparbayev.mystore.presentation

import android.widget.Toast
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.sarvarbeksarparbayev.mystore.presentation.navigation.MainNavGraph
import com.sarvarbeksarparbayev.mystore.presentation.navigation.Screen

@Composable
fun MainScreen() {
    val navController = rememberNavController()
    val context = LocalContext.current
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val showBottomBar = currentRoute in listOf("home", "search", "profile")
    Scaffold(

        bottomBar = {
            if(showBottomBar){
                NavigationBar(
                    containerColor = Color.White,
                    contentColor = MaterialTheme.colorScheme.primary,
                ) {
                    val screens = listOf(Screen.Home, Screen.Cart,Screen.Search, Screen.Profile)
                    screens.forEach { screen ->
                        NavigationBarItem(
                            selected = false,
                            onClick = {
                                if (screen.route == "search" || screen.route == "profile") {
                                    Toast.makeText(context, "Coming soon", Toast.LENGTH_SHORT).show()
                                } else {
                                    navController.navigate(screen.route)
                                }
                            },
                            icon = { Icon(screen.icon, null) },
                            label = { Text(screen.title) }
                        )
                    }
                }
            }
        }
    ) { padding ->
        Box(Modifier.padding(padding)) { MainNavGraph(navController) }
    }
}