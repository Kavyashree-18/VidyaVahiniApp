package com.example.vidyavahini

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DirectionsBus
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class BusRoute(

    val routeName: String,

    val busNumber: String,

    val driver: String,

    val eta: String
)

@Composable
fun RouteScreen() {

    val routes = listOf(

        BusRoute(
            "Kolar Route",
            "KA-07-1452",
            "Ramesh",
            "12 mins"
        ),

        BusRoute(
            "Whitefield Route",
            "KA-05-9871",
            "Suresh",
            "8 mins"
        ),

        BusRoute(
            "KR Puram Route",
            "KA-03-7412",
            "Mahesh",
            "15 mins"
        ),

        BusRoute(
            "Hoskote Route",
            "KA-09-4587",
            "Ganesh",
            "20 mins"
        ),

        BusRoute(
            "Malur Route",
            "KA-08-3654",
            "Ravi",
            "10 mins"
        )
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(

                Brush.verticalGradient(

                    colors = listOf(
                        Color(0xFF020617),
                        Color(0xFF0F172A),
                        Color(0xFF111827)
                    )
                )
            )
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
        ) {

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "🚌 Bus Routes",

                color = Color.White,

                fontSize = 32.sp,

                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Track all active transport routes",

                color = Color(0xFF94A3B8),

                fontSize = 16.sp
            )

            Spacer(modifier = Modifier.height(24.dp))

            LazyColumn(
                verticalArrangement =
                    Arrangement.spacedBy(16.dp)
            ) {

                items(routes) { route ->

                    RouteCard(route)
                }
            }
        }
    }
}

@Composable
fun RouteCard(

    route: BusRoute
) {

    Card(
        modifier = Modifier.fillMaxWidth(),

        shape = RoundedCornerShape(28.dp),

        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF1E293B)
        )
    ) {

        Box(
            modifier = Modifier
                .background(

                    Brush.linearGradient(

                        colors = listOf(
                            Color(0xFF1E293B),
                            Color(0xFF0F172A)
                        )
                    )
                )
                .padding(20.dp)
        ) {

            Column {

                Row(
                    verticalAlignment =
                        Alignment.CenterVertically
                ) {

                    Box(
                        modifier = Modifier
                            .size(62.dp)
                            .background(

                                Brush.linearGradient(

                                    colors = listOf(
                                        Color(0xFF2563EB),
                                        Color(0xFF38BDF8)
                                    )
                                ),

                                shape =
                                    RoundedCornerShape(20.dp)
                            ),

                        contentAlignment =
                            Alignment.Center
                    ) {

                        Icon(
                            imageVector =
                                Icons.Default.DirectionsBus,

                            contentDescription = null,

                            tint = Color.White,

                            modifier = Modifier.size(34.dp)
                        )
                    }

                    Spacer(
                        modifier = Modifier.width(16.dp)
                    )

                    Column {

                        Text(
                            text = route.routeName,

                            color = Color.White,

                            fontSize = 24.sp,

                            fontWeight = FontWeight.Bold
                        )

                        Spacer(
                            modifier = Modifier.height(4.dp)
                        )

                        Text(
                            text =
                                "Bus No: ${route.busNumber}",

                            color = Color(0xFFCBD5E1),

                            fontSize = 15.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text =
                        "Driver: ${route.driver}",

                    color = Color.White,

                    fontSize = 17.sp
                )

                Spacer(modifier = Modifier.height(12.dp))

                Box(
                    modifier = Modifier
                        .background(

                            Brush.horizontalGradient(

                                colors = listOf(
                                    Color(0xFF16A34A),
                                    Color(0xFF4ADE80)
                                )
                            ),

                            shape =
                                RoundedCornerShape(18.dp)
                        )
                        .padding(
                            horizontal = 18.dp,
                            vertical = 10.dp
                        )
                ) {

                    Text(
                        text =
                            "ETA: ${route.eta}",

                        color = Color.White,

                        fontWeight = FontWeight.Bold,

                        fontSize = 16.sp
                    )
                }
            }
        }
    }
}