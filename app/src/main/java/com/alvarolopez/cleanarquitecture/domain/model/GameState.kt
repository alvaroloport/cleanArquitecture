package com.alvarolopez.cleanarquitecture.domain.model

data class GameState(
    val player: Player,
    val inventory: Inventory,
    val pickaxe: Pickaxe
)
