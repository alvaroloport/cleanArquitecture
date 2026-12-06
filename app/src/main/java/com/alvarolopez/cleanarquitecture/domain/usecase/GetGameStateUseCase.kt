package com.alvarolopez.cleanarquitecture.domain.usecase

import com.alvarolopez.cleanarquitecture.domain.model.GameState
import com.alvarolopez.cleanarquitecture.domain.repository.GameRepository

class GetGameStateUseCase(
    private val repository: GameRepository
) {

    operator fun invoke(): GameState {
        return repository.getGameState()
    }
}