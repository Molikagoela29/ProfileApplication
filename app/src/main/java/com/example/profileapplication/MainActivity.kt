package com.example.profileapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.profileapplication.ui.theme.ProfileApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProfileApplicationTheme {
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen(){

    var currentScreen by remember { mutableStateOf("Home") }

    Column(modifier = Modifier.fillMaxSize()) {

        androidx.compose.foundation.layout.Box(
            modifier = Modifier.weight(1f)
        ) {
          // place to call the screens wrt state
            when(currentScreen){
                "Home" -> HomeScreen()
                "Projects" -> ProjectsScreen()
                "Skills" -> SkillScreen()
                "Contact" -> ContactScreen()
            }

        }

        NavigationBar {
            NavigationBarItem(
                selected = if(currentScreen == "Home") true else false,
                onClick = {currentScreen = "Home"},
                icon = { Icon(imageVector = Icons.Default.Home, contentDescription = "Home Screen") },
                label = {Text("Home")}
            )

            NavigationBarItem(
                selected = currentScreen == "Projects",
                onClick = {currentScreen = "Projects"},
                icon = { Icon(imageVector = Icons.Default.List, contentDescription = "Projects Screen") },
                label = {Text("Projects")}
            )

            NavigationBarItem(
                selected = currentScreen == "Skills",
                onClick = {currentScreen = "Skills"},
                icon = { Icon(imageVector = Icons.Default.Build, contentDescription = "Skills Screen") },
                label = {Text("Skills")}
            )

            NavigationBarItem(
                selected = currentScreen == "Contact",
                onClick = {currentScreen = "Contact"},
                icon = { Icon(imageVector = Icons.Default.AccountCircle, contentDescription = "Contact Screen") },
                label = {Text("Contact")}
            )
        }
    }
}