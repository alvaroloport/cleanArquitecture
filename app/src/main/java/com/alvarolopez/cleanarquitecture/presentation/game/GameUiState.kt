package com.alvarolopez.cleanarquitecture.presentation.game

import com.alvarolopez.cleanarquitecture.domain.model.Pickaxe

class GameUiState(
    val playerName: String = "",
    val pickaxe: String = "",
    val durability: Int = 0,
    val wood: Int = 20,
    val stone: Int = 0,
    val iron: Int = 0,
    val gold: Int = 0,
    val diamond: Int = 0

)