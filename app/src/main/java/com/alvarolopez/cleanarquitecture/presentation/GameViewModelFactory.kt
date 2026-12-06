package com.alvarolopez.cleanarquitecture.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.alvarolopez.cleanarquitecture.di.AppContainter
import com.alvarolopez.cleanarquitecture.presentation.game.GameViewModel

class GameViewModelFactory : ViewModelProvider.Factory{

    override fun <T: ViewModel> create(
        modelClass: Class<T>
    ): T {
        @Suppress("UNCHECKED_CAST")
        return GameViewModel(
            AppContainter.getGameStateUseCase,
            AppContainter.collectWoodUseCase,
            AppContainter.collectStoneUseCase,
            AppContainter.collectIronUseCase,
            AppContainter.collectGoldUseCase,
            AppContainter.collectDiamondUseCase
        ) as T
    }
}