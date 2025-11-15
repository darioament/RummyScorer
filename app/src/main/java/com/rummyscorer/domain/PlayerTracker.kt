package com.rummyscorer.domain

import kotlinx.coroutines.flow.update


data class PlayerTracker(val players: List<Player> = emptyList()){

    fun addPlayer(player: Player): PlayerTracker {
        return copy(players = players + player)
    }

    fun removePlayer(player: Player): PlayerTracker {
        return copy(players = players - player)
    }
    fun addPointsToPlayer(name: String, points: Int): PlayerTracker{
        val player = players.find {player -> player.name == name}
        player?.addPoints(points)

        return copy(players = players)
    }
    fun sortPlayers(): PlayerTracker {
            val sortedPlayers = players.sortedBy { it.score }
            return copy(players = sortedPlayers)
        }
}



