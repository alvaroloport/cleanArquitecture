package com.alvarolopez.cleanarquitecture.domain.usecase

import com.alvarolopez.cleanarquitecture.domain.model.GameState
import com.alvarolopez.cleanarquitecture.domain.model.Inventory
import com.alvarolopez.cleanarquitecture.domain.repository.GameRepository

class CollectIronUseCase(
    private val repository: GameRepository
) {
    operator fun invoke(): GameState {
        val gameState = repository.getGameState()

        if(gameState.pickaxe.durability == 0){
            return gameState
        }

        var newInventory: Inventory

        if (gameState.pickaxe.type == "stone"){
            newInventory = gameState.inventory.copy(
                iron = gameState.inventory.iron + 1
            )
        }else if (gameState.pickaxe.type == "iron"){
            newInventory = gameState.inventory.copy(
                iron = gameState.inventory.iron + 2
            )
        }else if (gameState.pickaxe.type == "gold"){
            newInventory = gameState.inventory.copy(
                iron = gameState.inventory.iron + 10
            )
        }else if (gameState.pickaxe.type == "diamond"){
            newInventory = gameState.inventory.copy(
                iron = gameState.inventory.iron + 8
            )
        } else{
            return gameState
        }

        val newPickaxe = gameState.pickaxe.copy(
            durability = gameState.pickaxe.durability - 1
        )

        val newGameState = gameState.copy(
            inventory = newInventory,
            pickaxe = newPickaxe
        )

        repository.saveGameState(newGameState)

        return newGameState
    }
}