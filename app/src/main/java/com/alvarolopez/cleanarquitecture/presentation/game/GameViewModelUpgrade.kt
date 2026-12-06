package com.alvarolopez.cleanarquitecture.presentation.game

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.alvarolopez.cleanarquitecture.domain.model.GameState
import com.alvarolopez.cleanarquitecture.domain.usecase.GetDiamondPickaxeUseCase
import com.alvarolopez.cleanarquitecture.domain.usecase.GetGameStateUseCase
import com.alvarolopez.cleanarquitecture.domain.usecase.GetGoldPickaxeUseCase
import com.alvarolopez.cleanarquitecture.domain.usecase.GetIronPickaxeUseCase
import com.alvarolopez.cleanarquitecture.domain.usecase.GetStonePickaxeUseCase
import com.alvarolopez.cleanarquitecture.domain.usecase.GetWoodPickaxeUseCase

class GameViewModelUpgrade(
    private val getGameState: GetGameStateUseCase,
    private val getWoodPickaxe: GetWoodPickaxeUseCase,
    private val getStonePickaxe: GetStonePickaxeUseCase,
    private val getIronPickaxe: GetIronPickaxeUseCase,
    private val getGoldPickaxe: GetGoldPickaxeUseCase,
    private val getDiamondPickaxe: GetDiamondPickaxeUseCase

) : ViewModel() {

    private val _uiState = MutableLiveData<GameUiState>()

    val uiState: LiveData<GameUiState>
        get() = _uiState

    init {
        updateUi(getGameState())
    }

    fun onGetWoodPickaxe(){
        updateUi(
            getWoodPickaxe()
        )
    }

    fun onGetStonePickaxe(){
        updateUi(
            getStonePickaxe()
        )
    }

    fun onGetIronPickaxe(){
        updateUi(
            getIronPickaxe()
        )
    }

    fun onGetGoldPickaxe(){
        updateUi(
            getGoldPickaxe()
        )
    }

    fun onGetDiamondPickaxe(){
        updateUi(
            getDiamondPickaxe()
        )
    }

    private fun updateUi(gameState: GameState){
        _uiState.value = GameUiState(
            playerName = gameState.player.name,
            pickaxe = gameState.pickaxe.type,
            durability = gameState.pickaxe.durability,
            wood = gameState.inventory.wood,
            stone = gameState.inventory.stone,
            iron = gameState.inventory.iron,
            gold = gameState.inventory.gold,
            diamond = gameState.inventory.diamond
        )
    }
}