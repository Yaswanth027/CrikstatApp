package com.example.crikstats.data.repository

import com.example.crikstats.data.model.Player

interface PlayerRepository {
    suspend fun getPlayerStats(): Player
}
