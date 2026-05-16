package com.example.vidyavahini

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun DashboardScreen(
    onNavigate: (String) -> Unit
) {

    LazyColumn(

        modifier = Modifier
            .fillMaxSize()
            .background(

                Brush.verticalGradient(

                    listOf(
                        Color(0xFF020617),
                        Color(0xFF0F172A),
                        Color(0xFF111827)
                    )
                )
            )
            .padding(16.dp)

    ) {

        item {

            Spacer(
                modifier = Modifier.height(12.dp)
            )

            Text(
                text = "VidyaVahini 🚍",
                color = Color.White,
                fontSize = 34.sp,
                fontWeight = FontWeight.ExtraBold
            )

            Spacer(
                modifier = Modifier.height(8.dp)
            )

            Text(
                text = "Smart Student Transport System",
                color = Color(0xFFCBD5E1),
                fontSize = 18.sp
            )

            Spacer(
                modifier = Modifier.height(28.dp)
            )

            StatusCard()

            Spacer(
                modifier = Modifier.height(28.dp)
            )

            DashboardItem(
                title = "Live Bus Tracking",
                desc = "Track your college bus in real time",
                icon = Icons.Default.LocationOn,
                color1 = Color(0xFF2563EB),
                color2 = Color(0xFF38BDF8)
            ) {

                onNavigate("track")
            }

            DashboardItem(
                title = "ETA Prediction",
                desc = "Know exact bus arrival timing",
                icon = Icons.Default.Timer,
                color1 = Color(0xFF7C3AED),
                color2 = Color(0xFFC084FC)
            ) {

                onNavigate("eta")
            }

            DashboardItem(
                title = "Emergency Alerts",
                desc = "Instant safety notifications",
                icon = Icons.Default.Notifications,
                color1 = Color(0xFFDC2626),
                color2 = Color(0xFFF87171)
            ) {

                onNavigate("alerts")
            }

            DashboardItem(
                title = "Student Safety",
                desc = "Monitor secure transportation",
                icon = Icons.Default.Security,
                color1 = Color(0xFF059669),
                color2 = Color(0xFF34D399)
            ) {

            }

            Spacer(
                modifier = Modifier.height(30.dp)
            )
        }
    }
}

@Composable
fun StatusCard() {

    Card(

        modifier = Modifier.fillMaxWidth(),

        shape = RoundedCornerShape(30.dp),

        colors = CardDefaults.cardColors(
            containerColor = Color.Transparent
        )
    ) {

        Box(

            modifier = Modifier
                .background(

                    Brush.horizontalGradient(

                        listOf(
                            Color(0xFF2563EB),
                            Color(0xFF7C3AED)
                        )
                    )
                )
                .padding(24.dp)
        ) {

            Column {

                Text(
                    text = "Today's Transport Status",
                    color = Color.White,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(
                    modifier = Modifier.height(12.dp)
                )

                Text(
                    text = "🟢 All buses are operating normally",
                    color = Color.White,
                    fontSize = 17.sp
                )

                Spacer(
                    modifier = Modifier.height(8.dp)
                )

                Text(
                    text = "Next Arrival: 12 mins",
                    color = Color.White,
                    fontSize = 16.sp
                )
            }
        }
    }
}

@Composable
fun DashboardItem(
    title: String,
    desc: String,
    icon: ImageVector,
    color1: Color,
    color2: Color,
    onClick: () -> Unit
) {

    Card(

        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 18.dp)
            .clickable {

                onClick()
            },

        shape = RoundedCornerShape(28.dp),

        colors = CardDefaults.cardColors(
            containerColor = Color.Transparent
        )
    ) {

        Box(

            modifier = Modifier
                .background(

                    Brush.horizontalGradient(

                        listOf(
                            color1,
                            color2
                        )
                    )
                )
                .padding(22.dp)
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(42.dp)
                )

                Spacer(
                    modifier = Modifier.width(16.dp)
                )

                Column {

                    Text(
                        text = title,
                        color = Color.White,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(
                        modifier = Modifier.height(6.dp)
                    )

                    Text(
                        text = desc,
                        color = Color.White,
                        fontSize = 15.sp
                    )
                }
            }
        }
    }
}