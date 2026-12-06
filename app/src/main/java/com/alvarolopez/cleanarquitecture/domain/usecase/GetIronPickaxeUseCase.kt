package com.alvarolopez.cleanarquitecture.domain.usecase

import com.alvarolopez.cleanarquitecture.domain.model.GameState
import com.alvarolopez.cleanarquitecture.domain.model.Pickaxe
import com.alvarolopez.cleanarquitecture.domain.repository.GameRepository


class GetIronPickaxeUseCase(
    private val repository: GameRepository
) {
    operator fun invoke(): GameState {
        val gameState = repository.getGameState()

        if(gameState.inventory.iron < 20){
            return gameState
        }

        val newInventory = gameState.inventory.copy(
            iron = gameState.inventory.iron - 20
        )
        val newPickaxe = Pickaxe(
            type = "iron",
            durability = 100
        )

        val newGameState = gameState.copy(
            inventory = newInventory,
            pickaxe = newPickaxe
        )

        repository.saveGameState(newGameState)

        return newGameState
    }
}