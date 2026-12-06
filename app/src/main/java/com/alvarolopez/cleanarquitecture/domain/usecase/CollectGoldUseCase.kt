package com.alvarolopez.cleanarquitecture.domain.usecase

import com.alvarolopez.cleanarquitecture.domain.model.GameState
import com.alvarolopez.cleanarquitecture.domain.model.Inventory
import com.alvarolopez.cleanarquitecture.domain.repository.GameRepository

class CollectGoldUseCase(
    private val repository: GameRepository
) {
    operator fun invoke(): GameState {
        val gameState = repository.getGameState()

        if(gameState.pickaxe.durability == 0){
            return gameState
        }

        var newInventory: Inventory

        if (gameState.pickaxe.type == "iron"){
            newInventory = gameState.inventory.copy(
                gold = gameState.inventory.gold + 1
            )
        }else if (gameState.pickaxe.type == "gold"){
            newInventory = gameState.inventory.copy(
                gold = gameState.inventory.gold + 8
            )
        }else if (gameState.pickaxe.type == "diamond"){
            newInventory = gameState.inventory.copy(
                gold = gameState.inventory.gold + 5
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