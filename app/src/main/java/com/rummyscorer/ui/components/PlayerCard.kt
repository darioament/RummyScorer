package com.rummyscorer.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp


val ScoreCardGray = Color(0xFF3D3D3D)
@Composable
fun PlayerCard(name: String?, rank: Int?, score: Int?, onDeleteClick: () -> Unit){
    val spotColor: Color
    val ambientColor: Color

    if (rank == 1) {
        spotColor = Color.Yellow
        ambientColor = Color.Yellow.copy(alpha = 0.6f)
    } else {
        spotColor = Color.Gray
        ambientColor = Color.Gray.copy(alpha = 0.6f)
    }

    Card(modifier = Modifier
        .fillMaxWidth().
        padding(horizontal = 20.dp, vertical = 8.dp)
        .shadow(
            elevation = 10.dp,
            shape = MaterialTheme.shapes.medium,
            ambientColor = ambientColor,
            spotColor = spotColor
        ),
        border = BorderStroke(1.dp, Color.Gray.copy(alpha = 0.6f)),
        colors = CardDefaults
            .cardColors(
                containerColor = Color.White
            )
    ){
        Row(modifier = Modifier.fillMaxWidth().padding(15.dp),
            verticalAlignment = Alignment.CenterVertically){

            GradientNumberCircle(rank)
            Spacer(modifier = Modifier.width(8.dp))
            Column(){
                if (name != null) {
                    Text(name )
                }
                Spacer(modifier = Modifier.height(1.dp))
                Row() {
                    Text("Score: ", color = Color.Gray)
                    Text(score.toString())
                }
            }
            Spacer(modifier = Modifier.weight(1f))
            Button(
                modifier = Modifier.align(alignment = Alignment.Bottom),
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Transparent, // Make button's own color transparent
                    contentColor = Color.Gray.copy(alpha = 0.01f)
                ),
                onClick = { onDeleteClick() } ) {
                Icon(
                    imageVector = Icons.Filled.DeleteOutline,
                    contentDescription = "Rummy Scorer Icon",
                    tint = Color.Red,
                    modifier = Modifier
                        .size(48.dp)
                        .padding(8.dp)
                )
            }
        }
    }
}
