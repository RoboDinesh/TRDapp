package com.spindare.truthordare.util

import android.content.Context
import android.content.Intent
import com.spindare.truthordare.data.model.Question

object ShareUtil {
    fun shareQuestion(context: Context, question: Question, playerName: String) {
        val text = buildString {
            appendLine("🎲 Spin & Dare")
            appendLine("Player: $playerName")
            appendLine("Type: ${question.type}")
            appendLine("Category: ${question.category}")
            appendLine()
            appendLine(question.text)
        }
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, text)
        }
        context.startActivity(Intent.createChooser(intent, "Share with"))
    }
}
package com.spindare.truthordare.util

import android.content.Context
import android.content.Intent
import com.spindare.truthordare.data.model.Question

/**
 * Utility class for sharing game results
 */
object ShareUtil {
    fun shareQuestion(context: Context, question: Question, playerName: String) {
        val shareText = buildString {
            append("🎲 Spin & Dare\n\n")
            append("Player: $playerName\n")
            append("Type: ${question.type.name}\n")
            append("Category: ${question.category.name}\n\n")
            append("${question.text}\n\n")
            append("Download Spin & Dare for more fun! 🔥")
        }
        
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, shareText)
            putExtra(Intent.EXTRA_SUBJECT, "Spin & Dare Challenge")
        }
        
        context.startActivity(Intent.createChooser(intent, "Share via"))
    }
}

