package com.rummyscorer.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.ui.text.font.FontWeight


@Composable
fun AddButton(
    width: Float,
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val buttonShape = RoundedCornerShape(12.dp)
    val PurpleBlueGradient = Brush.linearGradient(
        colors = listOf(
            Color(0xFF8B2FFF), // purple side
            Color(0xFF336BFF)  // blue side
        )
    )
    // A Box is needed to apply a gradient background to a Material Button
    Box(
        modifier = modifier
            .padding(horizontal = 24.dp) // 2. Add space from the screen edges.
            .background(
                brush = PurpleBlueGradient,
                shape = RoundedCornerShape(12.dp) // 1. Apply rounded shape to the background.
            )
            .clip(RoundedCornerShape(12.dp))
    ) {
        Button(
            onClick = onClick,
            modifier = Modifier
                .fillMaxWidth(width) // Button fills the Box
                .height(45.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Transparent, // Make button's own color transparent
                contentColor = Color.White
            )
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = Icons.Default.PersonAdd,
                    contentDescription = "Add Icon",
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(15.dp))
                // You probably want a Text composable here too.
                Text(text = text ,
                    //fontWeight = FontWeight.Bold,
                    fontSize = 20.sp * width)
            }
        }
    }
}
