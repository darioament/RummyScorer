package com.rummyscorer.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun GradientNumberCircle(number: Int?, modifier: Modifier = Modifier) {
    val startColor: Color
    val endColor: Color

    // 1. Check the number and assign colors accordingly.
    if (number == 1) {
        // Gold/Orange gradient for the winner
        startColor = Color(0xFFFDD835) // Yellow
        endColor = Color(0xFFFFA000)   // Orange
    } else {
        // Default grey gradient for others
        startColor = Color(0xFFE0E0E0) // A lighter grey
        endColor = Color(0xFF3D3D3D)   // A darker grey
    }
    Box(
        modifier = modifier
            .size(48.dp)
            .clip(RoundedCornerShape(18.dp))
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(startColor, endColor),
                    start = Offset.Zero,
                    end = Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY)
                )
            )
            .padding(4.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = number.toString(),
            color = Color.White,
            fontSize = 20.sp
        )
    }
}
