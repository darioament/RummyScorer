package com.rummyscorer.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun AddPointsButton(onClick: () -> Unit){
    val buttonShape = RoundedCornerShape(12.dp)
    val PurpleBlueGradient = Brush.linearGradient(
        colors = listOf(
            Color(0xFF8B2FFF), // purple side
            Color(0xFF336BFF)  // blue side
        )
    )
    Box(
        modifier = Modifier
            .padding(horizontal = 24.dp) // 2. Add space from the screen edges.
            .padding(horizontal = 16.dp, vertical = 30.dp)
            .background(
                brush = PurpleBlueGradient,
                shape = RoundedCornerShape(12.dp) // 1. Apply rounded shape to the background.
            )
            .clip(RoundedCornerShape(12.dp))
    ) {
        Button(
            onClick = onClick,
            modifier = Modifier
                .fillMaxWidth() // Button fills the Box
                .height(65.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Transparent, // Make button's own color transparent
                contentColor = Color.White
            )
        ){
            Text(
                text = "+   Add Points",
                fontSize = 20.sp
            )
        }
    }

}