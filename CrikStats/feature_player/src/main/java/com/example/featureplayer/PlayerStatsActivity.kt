package com.example.featureplayer

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.lifecycle.lifecycleScope
import com.example.crikstats.ServiceLocator
import com.example.featureplayer.databinding.ActivityPlayerStatsBinding
import kotlinx.coroutines.launch

class PlayerStatsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPlayerStatsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPlayerStatsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        loadPlayerStats()

        binding.btnBack.setOnClickListener {
            finish()
        }
    }

    private fun loadPlayerStats() {
        lifecycleScope.launch {
            val repo = ServiceLocator.providePlayerRepository()
            val player = repo.getPlayerStats()

            binding.txtName.text = "Name: ${player.name}"
            binding.txtMatches.text = "Matches: ${player.matches}"
            binding.txtAverage.text = "Average: ${player.average}"
        }
    }
}
