package com.alvarolopez.cleanarquitecture.domain.repository

import com.alvarolopez.cleanarquitecture.domain.model.GameState

interface GameRepository {
    fun getGameState(): GameState

    fun saveGameState(gameState: GameState)
}