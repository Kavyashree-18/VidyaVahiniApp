package com.example.vidyavahini

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContent {

            VidyaVahiniApp()
        }
    }
}

@Composable
fun VidyaVahiniApp() {

    var showSplash by remember {

        mutableStateOf(true)
    }

    var currentScreen by remember {

        mutableStateOf("home")
    }

    if (showSplash) {

        SplashScreen(

            onSplashFinished = {

                showSplash = false
            }
        )
    }

    else {

        Scaffold(

            bottomBar = {

                BottomNav(

                    currentScreen = currentScreen,

                    onScreenSelected = {

                        currentScreen = it
                    }
                )
            }

        ) { padding ->

            Box(

                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
            ) {

                when (currentScreen) {

                    "home" -> {

                        DashboardScreen(

                            onNavigate = {

                                currentScreen = it
                            }
                        )
                    }

                    "track" -> {

                        TrackScreen()
                    }

                    "eta" -> {

                        ETAScreen()
                    }

                    "alerts" -> {

                        AlertScreen()
                    }
                }
            }
        }
    }
}