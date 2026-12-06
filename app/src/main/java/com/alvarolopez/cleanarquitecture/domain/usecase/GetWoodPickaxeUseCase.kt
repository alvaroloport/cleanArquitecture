package com.alvarolopez.cleanarquitecture.domain.usecase

import com.alvarolopez.cleanarquitecture.domain.model.GameState
import com.alvarolopez.cleanarquitecture.domain.model.Pickaxe
import com.alvarolopez.cleanarquitecture.domain.repository.GameRepository


class GetWoodPickaxeUseCase(
    private val repository: GameRepository
) {
    operator fun invoke(): GameState {
        val gameState = repository.getGameState()

        if(gameState.inventory.wood < 10){
            return gameState
        }

        val newInventory = gameState.inventory.copy(
            wood = gameState.inventory.wood - 10
        )
        val newPickaxe = Pickaxe(
            type = "wood",
            durability = 20
        )

        val newGameState = gameState.copy(
            inventory = newInventory,
            pickaxe = newPickaxe
        )

        repository.saveGameState(newGameState)

        return newGameState
    }
}