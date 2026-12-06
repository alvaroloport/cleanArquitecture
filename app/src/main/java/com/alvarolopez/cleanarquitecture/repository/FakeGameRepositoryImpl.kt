package com.alvarolopez.cleanarquitecture.repository

import com.alvarolopez.cleanarquitecture.domain.model.GameState
import com.alvarolopez.cleanarquitecture.domain.model.Inventory
import com.alvarolopez.cleanarquitecture.domain.model.Pickaxe
import com.alvarolopez.cleanarquitecture.domain.model.Player
import com.alvarolopez.cleanarquitecture.domain.repository.GameRepository

class FakeGameRepository : GameRepository {

    private var gameState = GameState(
        player = Player(
            name = "Player 1"
        ),
        inventory = Inventory(
            wood = 0,
            stone = 0,
            iron = 0,
            gold = 0,
            diamond = 0
        ),
        pickaxe = Pickaxe(
            type = "wood",
            durability = 20
        )
    )

    override fun getGameState(): GameState {
        return gameState
    }

    override fun saveGameState(gameState: GameState) {
        this.gameState = gameState
    }

}