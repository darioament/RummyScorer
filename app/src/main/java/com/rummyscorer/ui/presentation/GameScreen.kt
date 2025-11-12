package com.rummyscorer.ui.presentation

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.rummyscorer.ui.components.AddButton
import com.rummyscorer.ui.components.AddPointsButton
import com.rummyscorer.ui.components.PlayerCard
import com.rummyscorer.ui.components.TopContent
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameScreen(onNavigateBack: () -> Unit,gameViewModel: GameViewModel) {
    var showPlayerDialog by remember { mutableStateOf(false) }
    val sheetState = rememberModalBottomSheetState()
    val scope = rememberCoroutineScope()
    var showBottomSheet by remember { mutableStateOf(false) }
    val playerTrackerState by gameViewModel.playerTracker.collectAsState()
    val players = playerTrackerState.players
    Scaffold(

        bottomBar = {
            AddPointsButton { showBottomSheet = true }
        }
    ){
        paddingValues ->
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            TopContent()
            Spacer(modifier = Modifier.height(8.dp))
            Row(modifier = Modifier.fillMaxWidth()) {
                AddButton(0.7f, "Add Player", { showPlayerDialog = true })
                Box(
                    modifier = Modifier.height(60.dp)
                ) {
                    Button(
                        onClick = { gameViewModel.resetGameStats()},
                        modifier = Modifier
                            .height(45.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.White.copy(alpha = 0.9f),
                            contentColor = Color.Black
                        ),
                        border = BorderStroke(1.dp, Color.Gray),
                    ) {
                        Text(text = "Reset")
                    }
                }
            }
            LazyColumn(modifier = Modifier
                .fillMaxSize(),
                contentPadding = PaddingValues(
                    bottom = 150.dp,
                    top = 8.dp // Custom top padding, ignoring the Scaffold's top
                )) {
                itemsIndexed(players) { index, player ->
                    PlayerCard(player.name, index + 1, player.score,
                        { gameViewModel.removePlayer(player) })
                }
            }

        }
    }

    if(showPlayerDialog){
        PlayerDialog(
            onDismissRequest = { showPlayerDialog = false },
            onNavigateToGameScreen = { showPlayerDialog = false },
            gameViewModel
        )
    }
    if (showBottomSheet) {
        ModalBottomSheet(
            onDismissRequest = {
                showBottomSheet = false
            },
            sheetState = sheetState
        ) {
            Box(
                // Use Modifier.fillMaxHeight(fraction) or Modifier.height(Dp)
                modifier = Modifier.fillMaxHeight(0.8f) // Takes 80% of the screen height
            ){
                Button(onClick = {
                    scope.launch { sheetState.hide() }.invokeOnCompletion {
                        if (!sheetState.isVisible) {
                            showBottomSheet = false
                        }
                    }
                }) {
                    Text("Hide bottom sheet")
                }
            }
            // Sheet content

        }
    }
}
