package com.rummyscorer.domain


data class PlayerTracker(val players: List<Player> = emptyList()){

    fun addPlayer(player: Player): PlayerTracker {
        return copy(players = players + player)
    }

    fun removePlayer(player: Player): PlayerTracker {
        return copy(players = players - player)
    }

}