package com.spindare.truthordare

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.spindare.truthordare.data.model.Player
import com.spindare.truthordare.data.model.QuestionCategory
import com.spindare.truthordare.data.model.QuestionType
import com.spindare.truthordare.data.preferences.AppPreferences
import com.spindare.truthordare.ui.theme.SpinAndDareTheme
import com.spindare.truthordare.ui.viewmodel.GameViewModel
import com.spindare.truthordare.ui.viewmodel.GameViewModelFactory
import com.spindare.truthordare.util.ShareUtil

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val prefs = AppPreferences(this)
        setContent {
            val vm: GameViewModel = viewModel(factory = GameViewModelFactory(prefs))
            val darkPref by vm.darkMode.collectAsState()
            SpinAndDareTheme(
                darkTheme = when (darkPref) {
                    1 -> true
                    0 -> false
                    else -> isSystemInDarkTheme()
                }
            ) {
                Surface(modifier = Modifier.fillMaxSize()) {
                    GameScreen(vm)
                }
            }
        }
    }
}

@Composable
fun GameScreen(vm: GameViewModel) {
    val players by vm.players.collectAsState()
    val selected by vm.selectedPlayer.collectAsState()
    val question by vm.question.collectAsState()
    val games by vm.gamesPlayed.collectAsState()
    val streak by vm.streak.collectAsState()
    val context = LocalContext.current

    var nameInput by remember { mutableStateOf("") }
    var editingPlayer by remember<Player?> { mutableStateOf(null) }
    var selectedCategory by remember { mutableStateOf<QuestionCategory?>(null) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Spin & Dare", fontWeight = FontWeight.Bold) },
                actions = {
                    IconButton(onClick = { vm.setDarkMode(1) }) { Text("🌙") }
                    IconButton(onClick = { vm.setDarkMode(0) }) { Text("☀️") }
                    IconButton(onClick = { vm.setDarkMode(-1) }) { Text("🌀") }
                }
            )
        }
    ) { padding ->
        Column(
            Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                StatCard("🎮", "Games", games.toString(), Modifier.weight(1f))
                StatCard("🔥", "Streak", "${streak}d", Modifier.weight(1f))
                StatCard("👥", "Players", players.size.toString(), Modifier.weight(1f))
            }

            PlayerCard(selectedName = selected?.name ?: "Tap spin", onSpin = { vm.selectRandomPlayer() })

            if (question != null && selected != null) {
                QuestionCard(
                    type = question!!.type,
                    category = question!!.category,
                    text = question!!.text,
                    onClose = { vm.clearQuestion() },
                    onShare = { ShareUtil.shareQuestion(context = context, question = question!!, playerName = selected.name) }
                )
            }

            CategoryRow(selectedCategory) { selectedCategory = it }

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                Button(
                    onClick = { vm.selectRandomPlayer() },
                    enabled = players.size >= 2,
                    modifier = Modifier.weight(1f)
                ) { Text("🎯 Spin Player") }

                Button(
                    onClick = { vm.pickQuestion(QuestionType.TRUTH, selectedCategory) },
                    enabled = selected != null && players.size >= 2,
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                ) { Text("💭 Truth") }

                Button(
                    onClick = { vm.pickQuestion(QuestionType.DARE, selectedCategory) },
                    enabled = selected != null && players.size >= 2,
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
                ) { Text("🔥 Dare") }
            }

            Divider()

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = nameInput,
                    onValueChange = { nameInput = it },
                    modifier = Modifier.weight(1f),
                    label = { Text(if (editingPlayer == null) "Player name" else "Edit player") },
                    singleLine = true
                )
                Button(onClick = {
                    if (editingPlayer == null) vm.addPlayer(nameInput) else vm.editPlayer(editingPlayer!!, nameInput)
                    nameInput = ""
                    editingPlayer = null
                }) { Text(if (editingPlayer == null) "Add" else "Save") }
            }

            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(players, key = { it.id }) { p ->
                    PlayerRow(
                        player = p,
                        onEdit = {
                            editingPlayer = p
                            nameInput = p.name
                        },
                        onDelete = { vm.deletePlayer(p) }
                    )
                }
            }
        }
    }
}

@Composable
fun StatCard(emoji: String, label: String, value: String, modifier: Modifier = Modifier) {
    Card(modifier = modifier, colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
        Column(Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(emoji, style = MaterialTheme.typography.titleLarge)
            Text(value, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text(label, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
        }
    }
}

@Composable
fun PlayerCard(selectedName: String, onSpin: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
    ) {
        Column(
            Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text("👤", style = MaterialTheme.typography.displaySmall)
            Text(selectedName, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            OutlinedButton(onClick = onSpin) { Text("🎯 Spin Player") }
        }
    }
}

@Composable
fun CategoryRow(selected: QuestionCategory?, onSelect: (QuestionCategory?) -> Unit) {
    val categories = listOf(
        QuestionCategory.FUN to "🎉 Fun",
        QuestionCategory.FUNNY to "😂 Funny",
        QuestionCategory.SPICY to "🔥 Spicy",
        QuestionCategory.FRIENDS to "👥 Friends",
        QuestionCategory.COUPLES to "💑 Couples"
    )
    Row(
        Modifier
            .horizontalScroll(rememberScrollState())
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        categories.forEach { (cat, label) ->
            FilterChip(
                selected = selected == cat,
                onClick = { onSelect(if (selected == cat) null else cat) },
                label = { Text(label) }
            )
        }
    }
}

@Composable
fun QuestionCard(type: QuestionType, category: QuestionCategory, text: String, onClose: () -> Unit, onShare: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                Text(if (type == QuestionType.TRUTH) "💭 Truth" else "🔥 Dare", fontWeight = FontWeight.Bold)
                Text(category.name.lowercase().replaceFirstChar { it.uppercase() })
            }
            Text(text, style = MaterialTheme.typography.titleMedium)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(onClick = onClose, modifier = Modifier.weight(1f)) { Text("Close") }
                Button(onClick = onShare, modifier = Modifier.weight(1f)) { Text("Share") }
            }
        }
    }
}

@Composable
fun PlayerRow(player: Player, onEdit: () -> Unit, onDelete: () -> Unit) {
    Card {
        Row(
            Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(player.name, fontWeight = FontWeight.Bold)
                Text("Selected ${player.timesSelected} times", style = MaterialTheme.typography.bodySmall)
            }
            Row {
                IconButton(onClick = onEdit) { Icon(Icons.Default.Edit, contentDescription = "Edit") }
                IconButton(onClick = onDelete) { Icon(Icons.Default.Delete, contentDescription = "Delete") }
            }
        }
    }
}
package com.spindare.truthordare

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.spindare.truthordare.data.database.AppDatabase
import com.spindare.truthordare.data.preferences.AppPreferences
import com.spindare.truthordare.data.repository.PlayerRepository
import com.spindare.truthordare.data.repository.QuestionRepository
import com.spindare.truthordare.ui.screens.GameScreen
import com.spindare.truthordare.ui.screens.OnboardingScreen
import com.spindare.truthordare.ui.screens.PlayerManagementScreen
import com.spindare.truthordare.ui.theme.SpinAndDareTheme
import com.spindare.truthordare.ui.viewmodel.GameViewModel
import com.spindare.truthordare.ui.viewmodel.PlayerViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

/**
 * Main Activity - Entry point of the application
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Initialize dependencies
        val database = AppDatabase.getDatabase(this)
        val playerDao = database.playerDao()
        val playerRepository = PlayerRepository(playerDao)
        val questionRepository = QuestionRepository(this)
        val appPreferences = AppPreferences(this)
        
        // Check onboarding state synchronously
        val hasSeenOnboarding = runBlocking {
            appPreferences.hasSeenOnboarding.first()
        }
        
        setContent {
            val darkMode by appPreferences.darkMode.collectAsState(initial = false)
            
            SpinAndDareTheme(darkTheme = darkMode) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    
                    // Create ViewModels with dependencies
                    val gameViewModel = remember {
                        GameViewModel(playerRepository, questionRepository, appPreferences)
                    }
                    val playerViewModel = remember {
                        PlayerViewModel(playerRepository)
                    }
                    
                    NavHost(
                        navController = navController,
                        startDestination = if (hasSeenOnboarding) "game" else "onboarding"
                    ) {
                        composable("onboarding") {
                            OnboardingScreen(
                                onGetStarted = {
                                    CoroutineScope(Dispatchers.IO).launch {
                                        appPreferences.setHasSeenOnboarding(true)
                                    }
                                    navController.navigate("game") {
                                        popUpTo("onboarding") { inclusive = true }
                                    }
                                }
                            )
                        }
                        
                        composable("game") {
                            GameScreen(
                                viewModel = gameViewModel,
                                onManagePlayers = {
                                    navController.navigate("players")
                                }
                            )
                        }
                        
                        composable("players") {
                            PlayerManagementScreen(
                                viewModel = playerViewModel,
                                onBack = {
                                    navController.popBackStack()
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
