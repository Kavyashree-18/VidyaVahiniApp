package com.example.vidyavahini

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun BottomNav(
    currentScreen: String,
    onScreenSelected: (String) -> Unit
) {

    Row(

        modifier = Modifier
            .fillMaxWidth()
            .background(
                Color(0xFF020617)
            )
            .padding(
                horizontal = 12.dp,
                vertical = 12.dp
            ),

        horizontalArrangement =
            Arrangement.SpaceAround,

        verticalAlignment =
            Alignment.CenterVertically
    ) {

        BottomNavItem(
            title = "Home",
            icon = Icons.Default.Home,
            selected = currentScreen == "home"
        ) {

            onScreenSelected("home")
        }

        BottomNavItem(
            title = "Track",
            icon = Icons.Default.LocationOn,
            selected = currentScreen == "track"
        ) {

            onScreenSelected("track")
        }

        BottomNavItem(
            title = "ETA",
            icon = Icons.Default.Timer,
            selected = currentScreen == "eta"
        ) {

            onScreenSelected("eta")
        }

        BottomNavItem(
            title = "Alerts",
            icon = Icons.Default.Notifications,
            selected = currentScreen == "alerts"
        ) {

            onScreenSelected("alerts")
        }
    }
}

@Composable
fun BottomNavItem(
    title: String,
    icon: ImageVector,
    selected: Boolean,
    onClick: () -> Unit
) {

    Column(

        horizontalAlignment =
            Alignment.CenterHorizontally,

        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .clickable {

                onClick()
            }
            .background(

                if (selected)

                    Brush.horizontalGradient(

                        listOf(
                            Color(0xFF2563EB),
                            Color(0xFF7C3AED)
                        )
                    )

                else

                    Brush.horizontalGradient(

                        listOf(
                            Color.Transparent,
                            Color.Transparent
                        )
                    )
            )
            .padding(
                horizontal = 16.dp,
                vertical = 10.dp
            )
    ) {

        Icon(
            imageVector = icon,
            contentDescription = null,

            tint =

                if (selected)
                    Color.White

                else
                    Color(0xFF94A3B8)
        )

        Spacer(
            modifier = Modifier.height(4.dp)
        )

        Text(
            text = title,

            color =

                if (selected)
                    Color.White

                else
                    Color(0xFF94A3B8),

            fontSize = 11.sp,

            fontWeight = FontWeight.Bold
        )
    }
}