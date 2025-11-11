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
            currentState.addPlayer(player)
        }
    }

    fun removePlayer(player: Player){
        _playerTracker.update{currentState ->
            currentState.removePlayer(player)

        }
    }

    fun resetGameStats(){
        _playerTracker.update { currentState ->
            val resetPlayers = currentState.players.map { player ->
                player.copy(score = 5)
            }

            currentState.copy(players = resetPlayers)
        }
    }
}