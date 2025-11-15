package com.rummyscorer.ui.presentation

import androidx.lifecycle.ViewModel
import com.rummyscorer.domain.Player
import com.rummyscorer.domain.PlayerTracker
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update


class GameViewModel : ViewModel(){
    private val _playerTracker = MutableStateFlow(PlayerTracker())
    val playerTracker: StateFlow<PlayerTracker> = _playerTracker.asStateFlow()

    fun addPlayer(player: Player){
        _playerTracker.update { currentState ->
            currentState.addPlayer(player).sortPlayers()
        }
    }

    fun removePlayer(player: Player){
        _playerTracker.update{currentState ->
            currentState.removePlayer(player).sortPlayers()
        }
    }

    fun resetGameStats(){
        _playerTracker.update { currentState ->
            val resetPlayers = currentState.players.map { player ->
                player.copy(score = 0)
            }

            currentState.copy(players = resetPlayers).sortPlayers()
        }
    }
    fun AddPointsToPlayer(name: String, points: Int){
        _playerTracker.update { currentState ->
            val updatedPlayers = currentState.players.map { player ->
                if (player.name == name) {
                    player.copy(score = player.score?.plus(points))
                } else {
                    player
                }
            }

            currentState.copy(players = updatedPlayers).sortPlayers()
        }
    }

}