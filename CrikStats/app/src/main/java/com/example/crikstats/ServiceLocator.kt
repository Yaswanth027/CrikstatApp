package com.example.crikstats

import com.example.crikstats.data.repository.MockPlayerRepository
import com.example.crikstats.data.repository.PlayerRepository

object ServiceLocator {

    private lateinit var repository: PlayerRepository

    fun init() {
        repository = MockPlayerRepository()
    }

    fun providePlayerRepository(): PlayerRepository = repository
}
