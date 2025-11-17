package com.example.crikstats.data.repository

import com.example.crikstats.data.model.Player
import kotlinx.coroutines.delay

class MockPlayerRepository : PlayerRepository {
    override suspend fun getPlayerStats(): Player {
        delay(700) // 🔥 simulate API call
        return Player(
            name = "Virat Kohli",
            matches = 253,
            average = 57.8
        )
    }
}
