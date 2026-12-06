package com.alvarolopez.cleanarquitecture.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.alvarolopez.cleanarquitecture.di.AppContainter
import com.alvarolopez.cleanarquitecture.presentation.game.GameViewModel
import com.alvarolopez.cleanarquitecture.presentation.game.GameViewModelUpgrade

class GameViewModelFactoryUpgrade : ViewModelProvider.Factory{

    override fun <T: ViewModel> create(
        modelClass: Class<T>
    ): T {
        @Suppress("UNCHECKED_CAST")
        return GameViewModelUpgrade(
            AppContainter.getGameStateUseCase,
            AppContainter.getWoodPickaxeUseCase,
            AppContainter.getStonePickaxeUseCase,
            AppContainter.getIronPickaxeUseCase,
            AppContainter.getGoldPickaxeUseCase,
            AppContainter.getDiamondPickaxeUseCase
        ) as T
    }
}