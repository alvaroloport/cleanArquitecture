package com.alvarolopez.cleanarquitecture.domain.usecase

import com.alvarolopez.cleanarquitecture.domain.model.GameState
import com.alvarolopez.cleanarquitecture.domain.model.Pickaxe
import com.alvarolopez.cleanarquitecture.domain.repository.GameRepository


class GetDiamondPickaxeUseCase(
    private val repository: GameRepository
) {
    operator fun invoke(): GameState {
        val gameState = repository.getGameState()

        if(gameState.inventory.diamond < 60){
            return gameState
        }

        val newInventory = gameState.inventory.copy(
            diamond = gameState.inventory.diamond - 60
        )
        val newPickaxe = Pickaxe(
            type = "diamond",
            durability = 500
        )

        val newGameState = gameState.copy(
            inventory = newInventory,
            pickaxe = newPickaxe
        )

        repository.saveGameState(newGameState)

        return newGameState
    }
}