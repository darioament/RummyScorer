package com.rummyscorer.domain

import android.R.attr.value

data class Player(val name: String? = null, var index: Int? = 0,var score: Int? = 0){
    fun addPoints(points: Int) {
        this.score = this.score?.plus(points)
    }
}