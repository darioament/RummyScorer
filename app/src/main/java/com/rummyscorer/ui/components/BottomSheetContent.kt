package com.rummyscorer.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color.Companion.Gray
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.rummyscorer.ui.presentation.GameViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BottomSheetContent(gameViewModel: GameViewModel,onDismissRequest: ()-> Unit) {

    val sheetState = rememberModalBottomSheetState()
    val scope = rememberCoroutineScope()

    val playerTrackerState by gameViewModel.playerTracker.collectAsState()
    val players = playerTrackerState.players

    ModalBottomSheet(
        onDismissRequest = {
            onDismissRequest()
        },
        sheetState = sheetState
    ) {
        Box(
            modifier = Modifier.fillMaxHeight(0.8f)
        ){
            Column(modifier = Modifier.padding(horizontal = 10.dp)){
                Text("Add Points", style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(5.dp))
                Text("Enter points for each player this round", style = MaterialTheme.typography.bodySmall, color = Gray)
                Spacer(modifier = Modifier.height(15.dp))
                LazyColumn(){
                    items(count = 1){
                        for(player in players){
                            PlayerScoreCard(player.name,player.score, {}, gameViewModel = gameViewModel )
                            Spacer(modifier = Modifier.height(10.dp))
                        }

                    }
                }

            }

        }

    }
}