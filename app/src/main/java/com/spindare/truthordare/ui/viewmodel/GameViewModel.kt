package com.spindare.truthordare.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.spindare.truthordare.data.model.Player
import com.spindare.truthordare.data.model.Question
import com.spindare.truthordare.data.model.QuestionCategory
import com.spindare.truthordare.data.model.QuestionType
import com.spindare.truthordare.data.preferences.AppPreferences
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class GameViewModel(
    private val prefs: AppPreferences
) : ViewModel() {

    private val _players = MutableStateFlow<List<Player>>(emptyList())
    val players: StateFlow<List<Player>> = _players.asStateFlow()

    private val _selectedPlayer = MutableStateFlow<Player?>(null)
    val selectedPlayer: StateFlow<Player?> = _selectedPlayer.asStateFlow()

    private val _question = MutableStateFlow<Question?>(null)
    val question: StateFlow<Question?> = _question.asStateFlow()

    private val _gamesPlayed = MutableStateFlow(0)
    val gamesPlayed: StateFlow<Int> = _gamesPlayed.asStateFlow()

    private val _streak = MutableStateFlow(0)
    val streak: StateFlow<Int> = _streak.asStateFlow()

    private val _darkMode = MutableStateFlow(-1) // -1 system, 0 light, 1 dark
    val darkMode: StateFlow<Int> = _darkMode.asStateFlow()

    private val recent = ArrayDeque<Long>()

    init {
        viewModelScope.launch {
            prefs.playersFlow.collect { _players.value = it }
        }
        viewModelScope.launch { prefs.gamesPlayedFlow.collect { _gamesPlayed.value = it } }
        viewModelScope.launch { prefs.currentStreakFlow.collect { _streak.value = it } }
        viewModelScope.launch { prefs.darkModeFlow.collect { _darkMode.value = it } }
    }

    fun addPlayer(name: String) {
        if (name.isBlank()) return
        val updated = _players.value + Player(name = name.trim())
        savePlayers(updated)
    }

    fun deletePlayer(player: Player) {
        savePlayers(_players.value.filterNot { it.id == player.id })
    }

    fun editPlayer(player: Player, newName: String) {
        if (newName.isBlank()) return
        savePlayers(_players.value.map { if (it.id == player.id) it.copy(name = newName.trim()) else it })
    }

    fun selectRandomPlayer() {
        val list = _players.value
        if (list.size < 2) return
        val available = list.filterNot { recent.contains(it.id) }.ifEmpty { list }
        val chosen = available.random()
        _selectedPlayer.value = chosen
        recent.addLast(chosen.id)
        if (recent.size > 3) recent.removeFirst()
    }

    fun pickQuestion(type: QuestionType, category: QuestionCategory?) {
        val list = questions.filter { it.type == type }
            .filter { category == null || it.category == category }
            .filter { it.playersRequired <= players.value.size }
            .ifEmpty { questions.filter { it.type == type } }
        if (list.isEmpty()) return
        val selected = list.random()
        _question.value = substituteNames(selected)
        viewModelScope.launch { prefs.incrementGameAndStreak() }
    }

    fun clearQuestion() {
        _question.value = null
    }

    fun setDarkMode(mode: Int) { // -1 system,0 light,1 dark
        viewModelScope.launch { prefs.setDarkMode(mode) }
    }

    private fun savePlayers(list: List<Player>) {
        viewModelScope.launch { prefs.savePlayers(list) }
        _players.value = list
    }

    private fun substituteNames(question: Question): Question {
        if (question.playersRequired <= 1 || _players.value.size < 2) return question
        val shuffled = _players.value.shuffled()
        var text = question.text
        if (shuffled.isNotEmpty()) text = text.replace("Player A", shuffled[0].name)
        if (shuffled.size > 1) text = text.replace("Player B", shuffled[1].name)
        return question.copy(text = text)
    }

    companion object {
        val questions = listOf(
            Question(1, "What is your funniest memory?", QuestionCategory.FUNNY, QuestionType.TRUTH),
            Question(2, "Who here would you swap lives with for a day?", QuestionCategory.FUN, QuestionType.TRUTH),
            Question(3, "Text Player A and tell them Player B has a crush on them", QuestionCategory.SPICY, QuestionType.DARE, playersRequired = 2),
            Question(4, "Do a 20-second dance with Player A", QuestionCategory.FRIENDS, QuestionType.DARE, playersRequired = 2),
            Question(5, "What’s a secret you have never told anyone?", QuestionCategory.SPICY, QuestionType.TRUTH),
            Question(6, "Call your crush and say hi", QuestionCategory.COUPLES, QuestionType.DARE),
            Question(7, "Compliment Player A sincerely", QuestionCategory.FRIENDS, QuestionType.TRUTH, playersRequired = 2),
            Question(8, "Let Player A post a selfie of you", QuestionCategory.FUNNY, QuestionType.DARE, playersRequired = 2),
            Question(9, "Do your best impression of Player A", QuestionCategory.FUNNY, QuestionType.DARE, playersRequired = 2),
            Question(10, "Share an embarrassing story", QuestionCategory.FUNNY, QuestionType.TRUTH)
        )
    }
}
package com.spindare.truthordare.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.spindare.truthordare.data.model.Player
import com.spindare.truthordare.data.model.Question
import com.spindare.truthordare.data.model.QuestionCategory
import com.spindare.truthordare.data.model.QuestionType
import com.spindare.truthordare.data.preferences.AppPreferences
import com.spindare.truthordare.data.repository.PlayerRepository
import com.spindare.truthordare.data.repository.QuestionRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

/**
 * ViewModel for the main game screen
 */
class GameViewModel(
    private val playerRepository: PlayerRepository,
    private val questionRepository: QuestionRepository,
    private val appPreferences: AppPreferences
) : ViewModel() {
    
    val players = playerRepository.getAllPlayers().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )
    
    val darkMode = appPreferences.darkMode.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = false
    )
    
    val soundEffects = appPreferences.soundEffects.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = true
    )
    
    val gamesPlayed = appPreferences.gamesPlayed.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = 0
    )
    
    val currentStreak = appPreferences.currentStreak.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = 0
    )
    
    private val _selectedPlayer = MutableStateFlow<Player?>(null)
    val selectedPlayer: StateFlow<Player?> = _selectedPlayer.asStateFlow()
    
    private val _selectedQuestion = MutableStateFlow<Question?>(null)
    val selectedQuestion: StateFlow<Question?> = _selectedQuestion.asStateFlow()
    
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()
    
    private val _showQuestion = MutableStateFlow(false)
    val showQuestion: StateFlow<Boolean> = _showQuestion.asStateFlow()
    
    private val _selectedCategory = MutableStateFlow<QuestionCategory?>(null)
    val selectedCategory: StateFlow<QuestionCategory?> = _selectedCategory.asStateFlow()
    
    // Track recently selected players to avoid repetition
    private val recentlySelectedPlayers = mutableListOf<Long>()
    private val maxRecentPlayers = 3
    
    /**
     * Randomly select a player, avoiding recent selections
     */
    fun selectRandomPlayer() {
        viewModelScope.launch {
            val allPlayers = players.value
            if (allPlayers.size < 2) {
                return@launch
            }
            
            // Filter out recently selected players
            val availablePlayers = if (recentlySelectedPlayers.size >= allPlayers.size) {
                // Reset if we've cycled through all players
                recentlySelectedPlayers.clear()
                allPlayers
            } else {
                allPlayers.filter { it.id !in recentlySelectedPlayers }
            }
            
            // Select random player
            val selected = availablePlayers.random()
            _selectedPlayer.value = selected
            
            // Track this selection
            recentlySelectedPlayers.add(selected.id)
            if (recentlySelectedPlayers.size > maxRecentPlayers) {
                recentlySelectedPlayers.removeAt(0)
            }
            
            // Increment selection count
            playerRepository.incrementSelectionCount(selected.id)
        }
    }
    
    /**
     * Select a random question based on type and category
     */
    fun selectQuestion(type: QuestionType, category: QuestionCategory? = null) {
        viewModelScope.launch {
            _isLoading.value = true
            _showQuestion.value = false
            
            val playerCount = players.value.size
            val question = questionRepository.getRandomQuestion(type, category, playerCount)
            
            // Replace placeholders in question text with actual player names
            val processedQuestion = question?.let { q ->
                if (q.playersRequired > 1 && players.value.size >= 2) {
                    val shuffledPlayers = players.value.shuffled()
                    var questionText = q.text
                    
                    // Replace Player A, Player B, etc. with actual names
                    if (questionText.contains("Player A")) {
                        questionText = questionText.replace("Player A", shuffledPlayers[0].name)
                    }
                    if (questionText.contains("Player B")) {
                        val secondPlayer = if (shuffledPlayers.size > 1) shuffledPlayers[1] else shuffledPlayers[0]
                        questionText = questionText.replace("Player B", secondPlayer.name)
                    }
                    if (questionText.contains("Player X")) {
                        questionText = questionText.replace("Player X", shuffledPlayers[0].name)
                    }
                    if (questionText.contains("Player Y")) {
                        val secondPlayer = if (shuffledPlayers.size > 1) shuffledPlayers[1] else shuffledPlayers[0]
                        questionText = questionText.replace("Player Y", secondPlayer.name)
                    }
                    
                    q.copy(text = questionText)
                } else {
                    q
                }
            }
            
            _selectedQuestion.value = processedQuestion
            _selectedCategory.value = category
            _isLoading.value = false
            _showQuestion.value = true
            
            // Increment games played
            appPreferences.incrementGamesPlayed()
        }
    }
    
    /**
     * Reset question display
     */
    fun resetQuestion() {
        _showQuestion.value = false
        _selectedQuestion.value = null
    }
    
    /**
     * Toggle dark mode
     */
    fun toggleDarkMode() {
        viewModelScope.launch {
            appPreferences.setDarkMode(!darkMode.value)
        }
    }
    
    /**
     * Toggle sound effects
     */
    fun toggleSoundEffects() {
        viewModelScope.launch {
            appPreferences.setSoundEffects(!soundEffects.value)
        }
    }
    
    /**
     * Check if rating popup should be shown
     */
    fun shouldShowRatingPopup(): Boolean {
        return gamesPlayed.value >= 5 && !appPreferences.hasRated.value
    }
}

