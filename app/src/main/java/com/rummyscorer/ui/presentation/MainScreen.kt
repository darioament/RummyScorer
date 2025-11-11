package com.rummyscorer.ui.presentation

import android.view.RoundedCorner
import androidx.compose.animation.core.copy
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.rummyscorer.ui.components.AddButton
import com.rummyscorer.ui.components.TopContent
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun MainScreen(gameViewModel: GameViewModel, onNavigateToGame: () -> Unit) {
    var showPlayerDialog by remember { mutableStateOf(false) }


    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        val PurpleBlueGradient = Brush.linearGradient(
            colors = listOf(
                Color(0xFF9966CC),

                Color(0xFF6395EE)  // blue side
            )
        )
        TopContent()
        Spacer(modifier = Modifier.height(25.dp))
        AddButton(1f,"Add Player", {showPlayerDialog = true}, Modifier)
        Spacer(modifier = Modifier.height(100.dp))
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(100.dp)) // Clip the Box to get rounded corners
                .background(PurpleBlueGradient),
            contentAlignment = Alignment.Center
        ) {
            Card(
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(
                    // 2. Make the Card's background transparent to see the gradient
                    containerColor = Color.Transparent
                )
            ) {
                Icon(
                    imageVector = Icons.Filled.PersonAdd,
                    contentDescription = "Rummy Scorer Icon",
                    // 3. Set the icon's tint to a solid color like White
                    tint = Color.White,
                    modifier = Modifier
                        .size(150.dp) // The size of the icon itself
                        .padding(35.dp) // Padding inside the Card
                )

            }
        }

        Spacer(modifier = Modifier.height(5.dp))
        Text(
            "No Players Yet",
            fontSize = 17.sp,
            fontWeight = FontWeight.Thin,
            color = Color.Black
        )

        Text(
            "Add your first player to start tracking scores",
            modifier = Modifier,
            fontSize = 10.sp,
            color = Color.Gray
        )
        Spacer(modifier = Modifier.height(20.dp))
        AddButton(0.6f, "Add First Player",{showPlayerDialog = true}, Modifier)
    }
    if(showPlayerDialog){
        PlayerDialog(
            onDismissRequest = { showPlayerDialog = false },
            onNavigateToGameScreen = onNavigateToGame,
            gameViewModel
        )
    }
}
