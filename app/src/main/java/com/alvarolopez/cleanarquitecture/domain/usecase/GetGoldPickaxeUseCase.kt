package com.alvarolopez.cleanarquitecture.domain.usecase

import com.alvarolopez.cleanarquitecture.domain.model.GameState
import com.alvarolopez.cleanarquitecture.domain.model.Pickaxe
import com.alvarolopez.cleanarquitecture.domain.repository.GameRepository


class GetGoldPickaxeUseCase(
    private val repository: GameRepository
) {
    operator fun invoke(): GameState {
        val gameState = repository.getGameState()

        if(gameState.inventory.gold < 30){
            return gameState
        }

        val newInventory = gameState.inventory.copy(
            gold = gameState.inventory.gold - 30
        )
        val newPickaxe = Pickaxe(
            type = "gold",
            durability = 30
        )

        val newGameState = gameState.copy(
            inventory = newInventory,
            pickaxe = newPickaxe
        )

        repository.saveGameState(newGameState)

        return newGameState
    }
}