package com.rummyscorer.ui.presentation

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.rummyscorer.domain.Player

val PurpleBlueGradient = Brush.linearGradient(
    colors = listOf(
        Color(0xFF8B2FFF), // purple side
        Color(0xFF336BFF)  // blue side
    )
)

@OptIn(ExperimentalComposeUiApi::class)
@Composable
fun PlayerDialog(
    onDismissRequest: () -> Unit,
    onNavigateToGameScreen: () -> Unit,
    gameViewModel: GameViewModel
) {
    var playerName by remember { mutableStateOf("") }
    val keyboardController = LocalSoftwareKeyboardController.current
    val focusManager = LocalFocusManager.current
    var showGameScreen by remember { mutableStateOf(false) }



    val textFieldColors = OutlinedTextFieldDefaults.colors(
        focusedBorderColor = if (playerName.isNotEmpty()) Color.Gray else MaterialTheme.colorScheme.primary,
        unfocusedBorderColor = if (playerName.isNotEmpty()) Color.Gray else MaterialTheme.colorScheme.outline
    )

    Dialog( onDismissRequest = {
        focusManager.clearFocus()
        keyboardController?.hide()
        onDismissRequest()
    }) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight(),
            shape = RoundedCornerShape(16.dp),
        ) {
            Column(
                modifier = Modifier
                    .padding(vertical = 15.dp, horizontal = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.End,
                ) {
                    IconButton(onClick = onDismissRequest, modifier = Modifier.size(20.dp)) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close Player Dialog",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
                Text(
                    "Add New Player",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                )
                Spacer(modifier = Modifier.width(30.dp))

                Text(
                    "Enter the player's name to add them to the game.",
                    fontSize = 12.sp,
                    color = Color.Gray
                )
                Column(
                    modifier = Modifier
                        .fillMaxWidth(),
                ) {
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        "Player Name",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                    )
                    OutlinedTextField(
                        value = playerName,
                        onValueChange = { playerName = it },
                        label = { Text("Enter player Name", color = Color.Gray) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(8.dp),
                        colors = textFieldColors,
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                        keyboardActions = KeyboardActions(
                            onDone = {
                                keyboardController?.hide()
                            }
                        )
                    )

                    Spacer(modifier = Modifier.height(5.dp))
                    Box(
                        modifier = Modifier
                            .height(35.dp)
                            .graphicsLayer(alpha = 0.65f)
                            .background(
                                brush = PurpleBlueGradient,
                                shape = RoundedCornerShape(8.dp)
                            ),

                    ) {
                        Button(
                            onClick = {
                                if (playerName.isNotBlank()) {
                                    gameViewModel.addPlayer(Player(name = playerName, score = 0))
                                    onNavigateToGameScreen()
                                }
                               },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(8.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color.Transparent,
                                contentColor = Color.White
                            ),
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Text("Add player")
                            }
                        }
                    }

                    Button(
                        onClick = { showGameScreen = true  },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Transparent,
                            contentColor = Color.Black
                        ),
                        border = BorderStroke(1.dp, Color.Black)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Text("Cancel")
                        }
                    }
                }
            }
        }
    }
}