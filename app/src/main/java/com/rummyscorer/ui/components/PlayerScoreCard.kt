package com.rummyscorer.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.rummyscorer.ui.presentation.GameViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlayerScoreCard(name: String?, score: Int?, onValueChange: (String) -> Unit,gameViewModel: GameViewModel) {
    val labelText: String = "Points"
    var inputScore:String by remember { mutableStateOf("") }
    val PurpleBlueGradient = Brush.linearGradient(
        colors = listOf(
            Color(0xFF8B2FFF), // purple side
            Color(0xFF336BFF)  // blue side
        )
    )

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(
                elevation = 10.dp,
                shape = MaterialTheme.shapes.medium,
                ambientColor = Color.Gray.copy(alpha = 0.8f),
                spotColor = Color.Gray
            ),
        border = BorderStroke(1.dp, Color.Gray.copy(alpha = 0.6f)),
        colors = CardDefaults
            .cardColors(
                containerColor = Color.White
            )
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Spacer(modifier = Modifier.width(8.dp))
            Column(modifier = Modifier.padding(15.dp)) {
                if (name != null) {
                    Text(name, fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.height(1.dp))
                Row() {
                    Text("Current: ", color = Color.Gray)
                    Text(score.toString())
                }
            }
            Spacer(modifier = Modifier.weight(1f))

            BasicTextField(
                value = inputScore,
                onValueChange = {newText ->
                    if(newText.all{it.isDigit()})
                        inputScore = newText
                    onValueChange(inputScore)
                },
                modifier = Modifier
                    .width(120.dp)
                    .height(40.dp) // Now we can set a fixed height
                    .border(
                        width = 1.dp,
                        color = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f),
                        shape = RoundedCornerShape(18.dp)
                    ),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                textStyle = TextStyle(
                    fontSize = 15.sp,
                    color = Color.Black,
                    textAlign = TextAlign.Center
                ),
                cursorBrush = SolidColor(MaterialTheme.colorScheme.primary),
                decorationBox = { innerTextField ->
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center // This centers the text and placeholder
                    ) {
                        innerTextField()
                        if (inputScore.isEmpty()) {
                            Text(
                                text = "Points",
                                color = Color.LightGray,
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            )
            Spacer(modifier = Modifier.width(10.dp))
            Box(
                modifier = Modifier
                    .background(
                        brush = PurpleBlueGradient,
                        shape = RoundedCornerShape(18.dp) // 1. Apply rounded shape to the background.
                    )
                    .clip(RoundedCornerShape(18.dp))
                    .height(45.dp)
                    .width(45.dp),
                contentAlignment = Alignment.Center,
            ) {
                Button(
                    onClick = {
                        gameViewModel.AddPointsToPlayer(name.toString(),inputScore.toInt())
                        inputScore = "" },
                    modifier = Modifier
                        .fillMaxWidth()
                        .fillMaxHeight(),
                    shape = RoundedCornerShape(18.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Transparent, // Make button's own color transparent
                        contentColor = Color.White
                    ),
                    contentPadding = PaddingValues(0.dp)
                ) {
                        Text(text = "+", fontSize = 25.sp, fontWeight = FontWeight.Light)
                }
            }
            Spacer(modifier = Modifier.width(15.dp))
        }
    }
}
