package com.developer.androidcomposeplayground.androidbasics.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class ScoreViewModel: ViewModel() {
    var score by mutableStateOf(0)

    fun increment(){
        score++
    }

    fun decrement(){
        if (score > 0) {
            score--
        }
    }
}
