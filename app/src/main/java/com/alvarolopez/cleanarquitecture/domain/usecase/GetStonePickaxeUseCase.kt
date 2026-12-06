package com.alvarolopez.cleanarquitecture.domain.usecase

import com.alvarolopez.cleanarquitecture.domain.model.GameState
import com.alvarolopez.cleanarquitecture.domain.model.Pickaxe
import com.alvarolopez.cleanarquitecture.domain.repository.GameRepository


class GetStonePickaxeUseCase(
    private val repository: GameRepository
) {
    operator fun invoke(): GameState {
        val gameState = repository.getGameState()

        if(gameState.inventory.stone < 15){
            return gameState
        }

        val newInventory = gameState.inventory.copy(
            stone = gameState.inventory.stone - 15
        )
        val newPickaxe = Pickaxe(
            type = "stone",
            durability = 50
        )

        val newGameState = gameState.copy(
            inventory = newInventory,
            pickaxe = newPickaxe
        )

        repository.saveGameState(newGameState)

        return newGameState
    }
}