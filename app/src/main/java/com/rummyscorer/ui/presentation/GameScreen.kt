package com.rummyscorer.ui.presentation

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.rummyscorer.ui.components.AddButton
import com.rummyscorer.ui.components.PlayerCard
import com.rummyscorer.ui.components.TopContent


@Composable
fun GameScreen(onNavigateBack: () -> Unit){
    Column(horizontalAlignment = Alignment.CenterHorizontally){
        TopContent()
        Spacer(modifier = Modifier.height(8.dp))
        Row(modifier = Modifier.fillMaxWidth()){
            AddButton(0.68f,"Add Player",{})
            Box(modifier = Modifier.
            height(60.dp)) {
                Button(
                    onClick = { } ,
                    modifier = Modifier
                        .height(45.dp)
                        .shadow(10.dp, shape = RoundedCornerShape(12.dp)),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White.copy(alpha = 0.8f),
                        contentColor = Color.Black
                    ),
                    border = BorderStroke(1.dp, Color.Gray),
                ){
                    Text(text = "Reset")
                }
            }
        }
        PlayerCard("Dario",1,50)
    }


}

