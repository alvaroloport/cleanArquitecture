package com.alvarolopez.cleanarquitecture.di

import com.alvarolopez.cleanarquitecture.domain.usecase.CollectDiamondUseCase
import com.alvarolopez.cleanarquitecture.domain.usecase.CollectGoldUseCase
import com.alvarolopez.cleanarquitecture.domain.usecase.CollectIronUseCase
import com.alvarolopez.cleanarquitecture.domain.usecase.CollectStoneUseCase
import com.alvarolopez.cleanarquitecture.domain.usecase.CollectWoodUseCase
import com.alvarolopez.cleanarquitecture.domain.usecase.GetDiamondPickaxeUseCase
import com.alvarolopez.cleanarquitecture.domain.usecase.GetGameStateUseCase
import com.alvarolopez.cleanarquitecture.domain.usecase.GetGoldPickaxeUseCase
import com.alvarolopez.cleanarquitecture.domain.usecase.GetIronPickaxeUseCase
import com.alvarolopez.cleanarquitecture.domain.usecase.GetStonePickaxeUseCase
import com.alvarolopez.cleanarquitecture.domain.usecase.GetWoodPickaxeUseCase
import com.alvarolopez.cleanarquitecture.repository.FakeGameRepository

object AppContainter {
    val gameRepository = FakeGameRepository()

    val getGameStateUseCase = GetGameStateUseCase(gameRepository)

    val collectWoodUseCase = CollectWoodUseCase(gameRepository)

    val collectStoneUseCase = CollectStoneUseCase(gameRepository)

    val collectIronUseCase = CollectIronUseCase(gameRepository)

    val collectGoldUseCase = CollectGoldUseCase(gameRepository)

    val collectDiamondUseCase = CollectDiamondUseCase(gameRepository)

    val getWoodPickaxeUseCase = GetWoodPickaxeUseCase(gameRepository)

    val getStonePickaxeUseCase = GetStonePickaxeUseCase(gameRepository)

    val getIronPickaxeUseCase = GetIronPickaxeUseCase(gameRepository)

    val getGoldPickaxeUseCase = GetGoldPickaxeUseCase(gameRepository)

    val getDiamondPickaxeUseCase = GetDiamondPickaxeUseCase(gameRepository)
}