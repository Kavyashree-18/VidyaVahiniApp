package com.example.vidyavahini

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.ReportProblem
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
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
fun AlertScreen() {

    Column(

        modifier = Modifier
            .fillMaxSize()
            .background(

                Brush.verticalGradient(

                    listOf(
                        Color(0xFF020617),
                        Color(0xFF111827)
                    )
                )
            )
            .padding(16.dp)

    ) {

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        Text(
            text = "🚨 Emergency Alerts",
            color = Color.White,
            fontSize = 30.sp,
            fontWeight = FontWeight.ExtraBold
        )

        Spacer(
            modifier = Modifier.height(10.dp)
        )

        Text(
            text = "Live transport notifications",
            color = Color(0xFFCBD5E1),
            fontSize = 17.sp
        )

        Spacer(
            modifier = Modifier.height(28.dp)
        )

        EmergencyStatusCard()

        Spacer(
            modifier = Modifier.height(24.dp)
        )

        EmergencyAlertCard(
            title = "Bus Delay Alert",
            desc = "Bus delayed by 10 mins due to traffic",
            icon = Icons.Default.Warning,
            color1 = Color(0xFFF59E0B),
            color2 = Color(0xFFFCD34D)
        )

        EmergencyAlertCard(
            title = "Safe Arrival",
            desc = "Students safely reached campus",
            icon = Icons.Default.CheckCircle,
            color1 = Color(0xFF059669),
            color2 = Color(0xFF34D399)
        )

        EmergencyAlertCard(
            title = "Route Maintenance",
            desc = "Alternate route activated",
            icon = Icons.Default.ReportProblem,
            color1 = Color(0xFF2563EB),
            color2 = Color(0xFF38BDF8)
        )
    }
}

@Composable
fun EmergencyStatusCard() {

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
                            Color(0xFFDC2626),
                            Color(0xFFF87171)
                        )
                    )
                )
                .padding(26.dp)
        ) {

            Column(

                horizontalAlignment =
                    Alignment.CenterHorizontally,

                modifier = Modifier.fillMaxWidth()
            ) {

                Icon(
                    imageVector = Icons.Default.Notifications,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(70.dp)
                )

                Spacer(
                    modifier = Modifier.height(18.dp)
                )

                Text(
                    text = "3 Active Alerts",
                    color = Color.White,
                    fontSize = 34.sp,
                    fontWeight = FontWeight.ExtraBold
                )

                Spacer(
                    modifier = Modifier.height(10.dp)
                )

                Text(
                    text = "Monitoring transport activities",
                    color = Color.White,
                    fontSize = 17.sp
                )
            }
        }
    }
}

@Composable
fun EmergencyAlertCard(
    title: String,
    desc: String,
    icon: ImageVector,
    color1: Color,
    color2: Color
) {

    Card(

        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 18.dp),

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