package com.alvarolopez.cleanarquitecture.presentation.game

import android.content.Intent
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.alvarolopez.cleanarquitecture.domain.model.GameState
import com.alvarolopez.cleanarquitecture.domain.usecase.CollectDiamondUseCase
import com.alvarolopez.cleanarquitecture.domain.usecase.CollectGoldUseCase
import com.alvarolopez.cleanarquitecture.domain.usecase.CollectIronUseCase
import com.alvarolopez.cleanarquitecture.domain.usecase.CollectStoneUseCase
import com.alvarolopez.cleanarquitecture.domain.usecase.CollectWoodUseCase
import com.alvarolopez.cleanarquitecture.domain.usecase.GetGameStateUseCase
import com.alvarolopez.cleanarquitecture.presentation.UpgradeActivity

class GameViewModel(
    private val getGameState: GetGameStateUseCase,
    private val collectWood: CollectWoodUseCase,
    private val collectStone: CollectStoneUseCase,
    private val collectIron: CollectIronUseCase,
    private val collectGold: CollectGoldUseCase,
    private val collectDiamond: CollectDiamondUseCase
) : ViewModel() {

    private val _uiState = MutableLiveData<GameUiState>()

    val uiState: LiveData<GameUiState>
        get() = _uiState

    init {
        updateUi(getGameState())
    }

    fun onCollectWood(){
        updateUi(
            collectWood()
        )
    }

    fun onCollectStone(){
        updateUi(
            collectStone()
        )
    }

    fun onCollectIron(){
        updateUi(
            collectIron()
        )
    }

    fun onCollectGold(){
        updateUi(
            collectGold()
        )
    }

    fun onCollectDiamond(){
        updateUi(
            collectDiamond()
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