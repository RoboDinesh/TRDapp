package com.spindare.truthordare.data.model

data class Player(
    val id: Long = System.currentTimeMillis(),
    val name: String,
    val timesSelected: Int = 0
)
package com.spindare.truthordare.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Data model representing a player in the game
 */
@Entity(tableName = "players")
data class Player(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val timesSelected: Int = 0,
    val createdAt: Long = System.currentTimeMillis()
)

