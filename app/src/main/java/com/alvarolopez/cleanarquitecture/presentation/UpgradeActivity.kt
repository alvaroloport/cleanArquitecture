package com.alvarolopez.cleanarquitecture.presentation

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.alvarolopez.cleanarquitecture.databinding.ActivityUpgradeBinding
import com.alvarolopez.cleanarquitecture.presentation.game.GameViewModelUpgrade
import kotlin.getValue

class UpgradeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityUpgradeBinding

    private val viewModel: GameViewModelUpgrade by viewModels {
        GameViewModelFactoryUpgrade()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityUpgradeBinding.inflate(layoutInflater)

        setContentView(binding.root)

        observeUiState()

        setupListeners()
    }

    private fun setupListeners(){
        binding.btnWoodPick.setOnClickListener {
            viewModel.onGetWoodPickaxe()
        }

        binding.btnStonePick.setOnClickListener {
            viewModel.onGetStonePickaxe()
        }

        binding.btnIronPick.setOnClickListener {
            viewModel.onGetIronPickaxe()
        }

        binding.btnGoldPick.setOnClickListener {
            viewModel.onGetGoldPickaxe()
        }

        binding.btnDiamondPick.setOnClickListener {
            viewModel.onGetDiamondPickaxe()
        }

        binding.btnBack.setOnClickListener {
            val intent = Intent(
                this,
                MainActivity::class.java
            )
            startActivity(intent)
        }
    }

    private fun observeUiState(){
        viewModel.uiState.observe(this) { state ->
            binding.Wood.text = "Madera: ${state.wood}"
            binding.Stone.text = "Piedra: ${state.stone}"
            binding.Iron.text = "Hierro: ${state.iron}"
            binding.Gold.text = "Oro: ${state.gold}"
            binding.Diamond.text = "Diamante: ${state.diamond}"
        }
    }
}