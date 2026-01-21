package com.spindare.truthordare.data.model

enum class QuestionType { TRUTH, DARE }
enum class QuestionCategory { FUN, FUNNY, SPICY, FRIENDS, COUPLES }

data class Question(
    val id: Int,
    val text: String,
    val category: QuestionCategory,
    val type: QuestionType,
    val playersRequired: Int = 1
)
package com.spindare.truthordare.data.model

import com.google.gson.annotations.SerializedName

/**
 * Data model representing a Truth or Dare question
 */
data class Question(
    @SerializedName("id")
    val id: Int,
    @SerializedName("text")
    val text: String,
    @SerializedName("category")
    val category: QuestionCategory,
    @SerializedName("type")
    val type: QuestionType,
    @SerializedName("playersRequired")
    val playersRequired: Int = 1, // Default to 1 player, can be 2+ for multi-player challenges
    @SerializedName("targetPlayer")
    val targetPlayer: String? = null // For challenges like "Player A must text Player B"
)

enum class QuestionCategory {
    FUN,
    FUNNY,
    SPICY,
    FRIENDS,
    COUPLES
}

enum class QuestionType {
    TRUTH,
    DARE
}

/**
 * Data model for the complete questions database
 */
data class QuestionsDatabase(
    @SerializedName("truth")
    val truth: List<Question>,
    @SerializedName("dare")
    val dare: List<Question>
)

