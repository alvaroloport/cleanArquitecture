package com.alvarolopez.cleanarquitecture.presentation

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.alvarolopez.cleanarquitecture.R
import com.alvarolopez.cleanarquitecture.databinding.ActivityMainBinding
import com.alvarolopez.cleanarquitecture.presentation.game.GameViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val viewModel: GameViewModel by viewModels {
        GameViewModelFactory()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)

        setContentView(binding.root)

        observeUiState()

        setupListeners()
    }

    private fun setupListeners(){
        binding.btnWood.setOnClickListener {
            viewModel.onCollectWood()
        }

        binding.btnStone.setOnClickListener {
            viewModel.onCollectStone()
        }

        binding.btnIron.setOnClickListener {
            viewModel.onCollectIron()
        }

        binding.btnGold.setOnClickListener {
            viewModel.onCollectGold()
        }

        binding.btnDiamond.setOnClickListener {
            viewModel.onCollectDiamond()
        }

        binding.btnUpgrade.setOnClickListener {
            val intent = Intent(
                this,
                UpgradeActivity::class.java
            )
            startActivity(intent)
        }
    }

    private fun observeUiState(){
        viewModel.uiState.observe(this) { state ->
            binding.Player.text = "Jugador: ${state.playerName}"
            binding.Pickaxe.text = "Pico: ${state.pickaxe}"
            binding.Durability.text = "Durabilidad: ${state.durability}"
            binding.Wood.text = "Madera: ${state.wood}"
            binding.Stone.text = "Piedra: ${state.stone}"
            binding.Iron.text = "Hierro: ${state.iron}"
            binding.Gold.text = "Oro: ${state.gold}"
            binding.Diamond.text = "Diamante: ${state.diamond}"
        }
    }

}