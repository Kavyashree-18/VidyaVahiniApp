package com.example.vidyavahini

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.DirectionsBus
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ETAScreen() {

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
            text = "⏳ ETA Prediction",
            color = Color.White,
            fontSize = 30.sp,
            fontWeight = FontWeight.ExtraBold
        )

        Spacer(
            modifier = Modifier.height(10.dp)
        )

        Text(
            text = "Estimated bus arrival timings",
            color = Color(0xFFCBD5E1),
            fontSize = 17.sp
        )

        Spacer(
            modifier = Modifier.height(30.dp)
        )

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
                                Color(0xFF7C3AED),
                                Color(0xFFC084FC)
                            )
                        )
                    )
                    .padding(28.dp)
            ) {

                Column(

                    horizontalAlignment =
                        Alignment.CenterHorizontally,

                    modifier = Modifier.fillMaxWidth()
                ) {

                    Icon(
                        imageVector = Icons.Default.Timer,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(70.dp)
                    )

                    Spacer(
                        modifier = Modifier.height(18.dp)
                    )

                    Text(
                        text = "12 Minutes",
                        color = Color.White,
                        fontSize = 38.sp,
                        fontWeight = FontWeight.ExtraBold
                    )

                    Spacer(
                        modifier = Modifier.height(10.dp)
                    )

                    Text(
                        text = "Bus arriving soon",
                        color = Color.White,
                        fontSize = 18.sp
                    )

                    Spacer(
                        modifier = Modifier.height(20.dp)
                    )

                    LinearProgressIndicator(
                        progress = { 0.72f },

                        modifier = Modifier
                            .fillMaxWidth()
                            .height(10.dp),

                        color = Color.White,

                        trackColor =
                            Color.White.copy(alpha = 0.3f)
                    )
                }
            }
        }
    }
}