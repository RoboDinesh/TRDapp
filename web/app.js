// Game State
let players = JSON.parse(localStorage.getItem('players') || '[]');
let selectedPlayer = null;
let selectedQuestion = null;
let selectedCategory = null;
let isDarkMode = localStorage.getItem('darkMode') === 'true';
let gamesPlayed = parseInt(localStorage.getItem('gamesPlayed') || '0');
let currentStreak = parseInt(localStorage.getItem('currentStreak') || '0');
let lastPlayedDate = localStorage.getItem('lastPlayedDate') || '';
let recentlySelectedPlayers = [];

// Questions Database
const questions = {
    truth: [
        {"id": 1, "text": "What's the most embarrassing thing that's ever happened to you?", "category": "FUNNY", "type": "TRUTH", "playersRequired": 1},
        {"id": 2, "text": "Who was your first crush?", "category": "FUN", "type": "TRUTH", "playersRequired": 1},
        {"id": 3, "text": "What's your biggest fear?", "category": "FUN", "type": "TRUTH", "playersRequired": 1},
        {"id": 4, "text": "Have you ever lied to get out of trouble?", "category": "FUNNY", "type": "TRUTH", "playersRequired": 1},
        {"id": 5, "text": "What's the worst thing you've ever done to a friend?", "category": "SPICY", "type": "TRUTH", "playersRequired": 1},
        {"id": 6, "text": "Who in this room would you most like to kiss?", "category": "SPICY", "type": "TRUTH", "playersRequired": 1},
        {"id": 7, "text": "What's your most embarrassing childhood memory?", "category": "FUNNY", "type": "TRUTH", "playersRequired": 1},
        {"id": 8, "text": "Have you ever cheated on a test?", "category": "FUN", "type": "TRUTH", "playersRequired": 1},
        {"id": 9, "text": "What's something you've never told your parents?", "category": "SPICY", "type": "TRUTH", "playersRequired": 1},
        {"id": 10, "text": "Who do you have a secret crush on?", "category": "SPICY", "type": "TRUTH", "playersRequired": 1},
        {"id": 11, "text": "What's the most trouble you've ever gotten into?", "category": "FUN", "type": "TRUTH", "playersRequired": 1},
        {"id": 12, "text": "What's your weirdest habit?", "category": "FUNNY", "type": "TRUTH", "playersRequired": 1},
        {"id": 13, "text": "Have you ever stolen something?", "category": "SPICY", "type": "TRUTH", "playersRequired": 1},
        {"id": 14, "text": "What's the worst lie you've ever told?", "category": "FUNNY", "type": "TRUTH", "playersRequired": 1},
        {"id": 15, "text": "Who in this room knows the most about you?", "category": "FRIENDS", "type": "TRUTH", "playersRequired": 1},
        {"id": 16, "text": "What's something you're ashamed of?", "category": "SPICY", "type": "TRUTH", "playersRequired": 1},
        {"id": 17, "text": "What's your biggest regret?", "category": "FUN", "type": "TRUTH", "playersRequired": 1},
        {"id": 18, "text": "Have you ever been in love?", "category": "COUPLES", "type": "TRUTH", "playersRequired": 1},
        {"id": 19, "text": "What's the meanest thing you've ever said to someone?", "category": "SPICY", "type": "TRUTH", "playersRequired": 1},
        {"id": 20, "text": "Who was the last person you stalked on social media?", "category": "FUNNY", "type": "TRUTH", "playersRequired": 1},
        {"id": 21, "text": "What's your most embarrassing Google search?", "category": "FUNNY", "type": "TRUTH", "playersRequired": 1},
        {"id": 22, "text": "Have you ever pretended to like someone's post?", "category": "FUNNY", "type": "TRUTH", "playersRequired": 1},
        {"id": 23, "text": "What's something you hope your family never finds out about?", "category": "SPICY", "type": "TRUTH", "playersRequired": 1},
        {"id": 24, "text": "Who do you think is the most attractive person in this room?", "category": "SPICY", "type": "TRUTH", "playersRequired": 1},
        {"id": 25, "text": "What's the longest you've gone without showering?", "category": "FUNNY", "type": "TRUTH", "playersRequired": 1},
        {"id": 26, "text": "Have you ever sent a text to the wrong person?", "category": "FUNNY", "type": "TRUTH", "playersRequired": 1},
        {"id": 27, "text": "What's your guilty pleasure?", "category": "FUN", "type": "TRUTH", "playersRequired": 1},
        {"id": 28, "text": "Who would you most like to switch lives with for a day?", "category": "FUN", "type": "TRUTH", "playersRequired": 1},
        {"id": 29, "text": "What's something you've done that you hope no one here finds out about?", "category": "SPICY", "type": "TRUTH", "playersRequired": 1},
        {"id": 30, "text": "Have you ever had a crush on a friend's boyfriend/girlfriend?", "category": "SPICY", "type": "TRUTH", "playersRequired": 1},
        {"id": 31, "text": "What's your most embarrassing moment in school?", "category": "FUNNY", "type": "TRUTH", "playersRequired": 1},
        {"id": 32, "text": "Who do you think would be the worst person to be stuck in an elevator with?", "category": "FUNNY", "type": "TRUTH", "playersRequired": 1},
        {"id": 33, "text": "What's something you're insecure about?", "category": "FUN", "type": "TRUTH", "playersRequired": 1},
        {"id": 34, "text": "Have you ever been caught doing something you shouldn't?", "category": "FUNNY", "type": "TRUTH", "playersRequired": 1},
        {"id": 35, "text": "What's the worst date you've ever been on?", "category": "FUNNY", "type": "TRUTH", "playersRequired": 1},
        {"id": 36, "text": "Who in this room would you trust with your deepest secret?", "category": "FRIENDS", "type": "TRUTH", "playersRequired": 1},
        {"id": 37, "text": "What's something you've never admitted to anyone?", "category": "SPICY", "type": "TRUTH", "playersRequired": 1},
        {"id": 38, "text": "Have you ever been in a fight?", "category": "FUN", "type": "TRUTH", "playersRequired": 1},
        {"id": 39, "text": "What's your most embarrassing nickname?", "category": "FUNNY", "type": "TRUTH", "playersRequired": 1},
        {"id": 40, "text": "Who was your worst kiss?", "category": "SPICY", "type": "TRUTH", "playersRequired": 1},
        {"id": 41, "text": "What's the most childish thing you still do?", "category": "FUNNY", "type": "TRUTH", "playersRequired": 1},
        {"id": 42, "text": "Have you ever been rejected?", "category": "FUN", "type": "TRUTH", "playersRequired": 1},
        {"id": 43, "text": "What's something you wish you could change about yourself?", "category": "FUN", "type": "TRUTH", "playersRequired": 1},
        {"id": 44, "text": "Who do you think has the worst fashion sense in this room?", "category": "FUNNY", "type": "TRUTH", "playersRequired": 1},
        {"id": 45, "text": "What's your biggest pet peeve?", "category": "FUN", "type": "TRUTH", "playersRequired": 1},
        {"id": 46, "text": "Have you ever been arrested?", "category": "SPICY", "type": "TRUTH", "playersRequired": 1},
        {"id": 47, "text": "What's the most embarrassing thing in your search history?", "category": "FUNNY", "type": "TRUTH", "playersRequired": 1},
        {"id": 48, "text": "Who would you save if everyone in this room was drowning?", "category": "FRIENDS", "type": "TRUTH", "playersRequired": 1},
        {"id": 49, "text": "What's something you're proud of but never tell anyone?", "category": "FUN", "type": "TRUTH", "playersRequired": 1},
        {"id": 50, "text": "Have you ever been in love with two people at the same time?", "category": "COUPLES", "type": "TRUTH", "playersRequired": 1}
    ],
    dare: [
        {"id": 101, "text": "Do your best impression of someone in this room", "category": "FUNNY", "type": "DARE", "playersRequired": 1},
        {"id": 102, "text": "Let someone go through your phone for one minute", "category": "SPICY", "type": "DARE", "playersRequired": 1},
        {"id": 103, "text": "Sing a song chosen by the group", "category": "FUN", "type": "DARE", "playersRequired": 1},
        {"id": 104, "text": "Dance with no music for one minute", "category": "FUNNY", "type": "DARE", "playersRequired": 1},
        {"id": 105, "text": "Call your crush and put them on speakerphone", "category": "SPICY", "type": "DARE", "playersRequired": 1},
        {"id": 106, "text": "Let the group look through your photos for 30 seconds", "category": "SPICY", "type": "DARE", "playersRequired": 1},
        {"id": 107, "text": "Eat a spoonful of a condiment", "category": "FUNNY", "type": "DARE", "playersRequired": 1},
        {"id": 108, "text": "Do 20 push-ups", "category": "FUN", "type": "DARE", "playersRequired": 1},
        {"id": 109, "text": "Text your ex and say you miss them", "category": "SPICY", "type": "DARE", "playersRequired": 1},
        {"id": 110, "text": "Let someone post a status on your social media", "category": "SPICY", "type": "DARE", "playersRequired": 1},
        {"id": 111, "text": "Do your best celebrity impression", "category": "FUNNY", "type": "DARE", "playersRequired": 1},
        {"id": 112, "text": "Call your mom and tell her you love her", "category": "FUN", "type": "DARE", "playersRequired": 1},
        {"id": 113, "text": "Let the group read your last 5 text messages", "category": "SPICY", "type": "DARE", "playersRequired": 1},
        {"id": 114, "text": "Do a cartwheel", "category": "FUNNY", "type": "DARE", "playersRequired": 1},
        {"id": 115, "text": "Text Player A and tell them Player B has a crush on them", "category": "SPICY", "type": "DARE", "playersRequired": 2, "targetPlayer": "Player A"},
        {"id": 116, "text": "Let someone draw on your face with a washable marker", "category": "FUNNY", "type": "DARE", "playersRequired": 1},
        {"id": 117, "text": "Do your best impression of a baby", "category": "FUNNY", "type": "DARE", "playersRequired": 1},
        {"id": 118, "text": "Call a random number and sing happy birthday", "category": "FUNNY", "type": "DARE", "playersRequired": 1},
        {"id": 119, "text": "Let someone look through your browser history", "category": "SPICY", "type": "DARE", "playersRequired": 1},
        {"id": 120, "text": "Do 10 squats", "category": "FUN", "type": "DARE", "playersRequired": 1},
        {"id": 121, "text": "Text Player A and say 'I think about you every day'", "category": "SPICY", "type": "DARE", "playersRequired": 2, "targetPlayer": "Player A"},
        {"id": 122, "text": "Let the group give you a new hairstyle", "category": "FUNNY", "type": "DARE", "playersRequired": 1},
        {"id": 123, "text": "Do your best animal impression", "category": "FUNNY", "type": "DARE", "playersRequired": 1},
        {"id": 124, "text": "Call your best friend and tell them a secret", "category": "FRIENDS", "type": "DARE", "playersRequired": 1},
        {"id": 125, "text": "Let someone go through your Instagram DMs", "category": "SPICY", "type": "DARE", "playersRequired": 1},
        {"id": 126, "text": "Do a TikTok dance", "category": "FUNNY", "type": "DARE", "playersRequired": 1},
        {"id": 127, "text": "Text Player A and Player B that they should date", "category": "SPICY", "type": "DARE", "playersRequired": 3},
        {"id": 128, "text": "Let someone post a photo of you on their story", "category": "SPICY", "type": "DARE", "playersRequired": 1},
        {"id": 129, "text": "Do your best robot dance", "category": "FUNNY", "type": "DARE", "playersRequired": 1},
        {"id": 130, "text": "Call a pizza place and order using a fake accent", "category": "FUNNY", "type": "DARE", "playersRequired": 1},
        {"id": 131, "text": "Let the group see your most recent selfie", "category": "FUN", "type": "DARE", "playersRequired": 1},
        {"id": 132, "text": "Do a handstand against the wall", "category": "FUN", "type": "DARE", "playersRequired": 1},
        {"id": 133, "text": "Text Player A 'I've been thinking about you'", "category": "SPICY", "type": "DARE", "playersRequired": 2, "targetPlayer": "Player A"},
        {"id": 134, "text": "Let someone control your Instagram for one hour", "category": "SPICY", "type": "DARE", "playersRequired": 1},
        {"id": 135, "text": "Do your best impression of a celebrity", "category": "FUNNY", "type": "DARE", "playersRequired": 1},
        {"id": 136, "text": "Call your dad and tell him you appreciate him", "category": "FUN", "type": "DARE", "playersRequired": 1},
        {"id": 137, "text": "Let Player A and Player B do a challenge together", "category": "FRIENDS", "type": "DARE", "playersRequired": 2},
        {"id": 138, "text": "Do your best impression of someone's laugh", "category": "FUNNY", "type": "DARE", "playersRequired": 1},
        {"id": 139, "text": "Text your crush and ask them out", "category": "SPICY", "type": "DARE", "playersRequired": 1},
        {"id": 140, "text": "Let someone read your diary/journal", "category": "SPICY", "type": "DARE", "playersRequired": 1},
        {"id": 141, "text": "Do a runway walk", "category": "FUNNY", "type": "DARE", "playersRequired": 1},
        {"id": 142, "text": "Call a friend and tell them you're thinking about them", "category": "FRIENDS", "type": "DARE", "playersRequired": 1},
        {"id": 143, "text": "Text Player A that Player B wants to talk to them", "category": "SPICY", "type": "DARE", "playersRequired": 2, "targetPlayer": "Player A"},
        {"id": 144, "text": "Let the group see your camera roll", "category": "SPICY", "type": "DARE", "playersRequired": 1},
        {"id": 145, "text": "Do your best impression of a teacher", "category": "FUNNY", "type": "DARE", "playersRequired": 1},
        {"id": 146, "text": "Call a random contact and sing a song", "category": "FUNNY", "type": "DARE", "playersRequired": 1},
        {"id": 147, "text": "Let Player A and Player B arm wrestle", "category": "FUN", "type": "DARE", "playersRequired": 2},
        {"id": 148, "text": "Do your best impression of a baby talking", "category": "FUNNY", "type": "DARE", "playersRequired": 1},
        {"id": 149, "text": "Text Player A 'You're cute'", "category": "SPICY", "type": "DARE", "playersRequired": 2, "targetPlayer": "Player A"},
        {"id": 150, "text": "Let someone control your Snapchat for 30 minutes", "category": "SPICY", "type": "DARE", "playersRequired": 1},
        {"id": 151, "text": "Do a backflip (or attempt one)", "category": "FUNNY", "type": "DARE", "playersRequired": 1},
        {"id": 152, "text": "Call your sibling and tell them you love them", "category": "FUN", "type": "DARE", "playersRequired": 1},
        {"id": 153, "text": "Text Player A and Player B that they're perfect for each other", "category": "SPICY", "type": "DARE", "playersRequired": 3},
        {"id": 154, "text": "Let the group see your search history", "category": "SPICY", "type": "DARE", "playersRequired": 1},
        {"id": 155, "text": "Do your best impression of a movie character", "category": "FUNNY", "type": "DARE", "playersRequired": 1},
        {"id": 156, "text": "Call your best friend and tell them a joke", "category": "FRIENDS", "type": "DARE", "playersRequired": 1},
        {"id": 157, "text": "Let Player A and Player B do a trust fall", "category": "FRIENDS", "type": "DARE", "playersRequired": 2},
        {"id": 158, "text": "Do your best impression of a rapper", "category": "FUNNY", "type": "DARE", "playersRequired": 1},
        {"id": 159, "text": "Text Player A 'I can't stop thinking about you'", "category": "SPICY", "type": "DARE", "playersRequired": 2, "targetPlayer": "Player A"},
        {"id": 160, "text": "Let someone post whatever they want on your story", "category": "SPICY", "type": "DARE", "playersRequired": 1},
        {"id": 161, "text": "Do a split (or attempt one)", "category": "FUNNY", "type": "DARE", "playersRequired": 1},
        {"id": 162, "text": "Call your crush and tell them you're thinking about them", "category": "COUPLES", "type": "DARE", "playersRequired": 1},
        {"id": 163, "text": "Text Player A that Player B likes them", "category": "SPICY", "type": "DARE", "playersRequired": 2, "targetPlayer": "Player A"},
        {"id": 164, "text": "Let the group see your most embarrassing photo", "category": "FUNNY", "type": "DARE", "playersRequired": 1},
        {"id": 165, "text": "Do your best impression of a news anchor", "category": "FUNNY", "type": "DARE", "playersRequired": 1},
        {"id": 166, "text": "Call a friend and tell them you miss them", "category": "FRIENDS", "type": "DARE", "playersRequired": 1},
        {"id": 167, "text": "Let Player A and Player B do a dance battle", "category": "FUN", "type": "DARE", "playersRequired": 2},
        {"id": 168, "text": "Do your best impression of a superhero", "category": "FUNNY", "type": "DARE", "playersRequired": 1},
        {"id": 169, "text": "Text Player A 'You're on my mind'", "category": "SPICY", "type": "DARE", "playersRequired": 2, "targetPlayer": "Player A"},
        {"id": 170, "text": "Let someone read your last 10 text messages out loud", "category": "SPICY", "type": "DARE", "playersRequired": 1}
    ]
};

// Initialize
function init() {
    applyDarkMode(isDarkMode);
    checkOnboarding();
    updateStats();
    renderPlayersList();
}

function checkOnboarding() {
    const hasSeenOnboarding = localStorage.getItem('hasSeenOnboarding');
    if (!hasSeenOnboarding) {
        document.getElementById('onboarding').style.display = 'block';
        document.getElementById('gameScreen').style.display = 'none';
    } else {
        document.getElementById('onboarding').style.display = 'none';
        document.getElementById('gameScreen').style.display = 'block';
    }
}

function startGame() {
    localStorage.setItem('hasSeenOnboarding', 'true');
    document.getElementById('onboarding').style.display = 'none';
    document.getElementById('gameScreen').style.display = 'block';
    updateStats();
    toast('🔥 Let’s play! Add players and spin.');
}

function updateStats() {
    document.getElementById('gamesPlayed').textContent = gamesPlayed;
    document.getElementById('streak').textContent = currentStreak;
    document.getElementById('playerCount').textContent = players.length;
    
    if (players.length < 2) {
        document.getElementById('errorMessage').style.display = 'block';
        document.getElementById('errorMessage').textContent = 'Add at least 2 players to start playing!';
        document.getElementById('playerSection').style.display = 'none';
        document.getElementById('actionButtons').style.display = 'none';
    } else {
        document.getElementById('errorMessage').style.display = 'none';
        document.getElementById('playerSection').style.display = 'flex';
        document.getElementById('actionButtons').style.display = 'block';
    }
}

function selectRandomPlayer() {
    if (players.length < 2) {
        showError('Add at least 2 players first!');
        return;
    }
    
    const playerNameEl = document.getElementById('selectedPlayerName');
    const playerSection = document.getElementById('playerSection');
    const selectPlayerBtn = document.getElementById('selectPlayerBtn');
    
    // Disable button during selection
    if (selectPlayerBtn) {
        selectPlayerBtn.disabled = true;
        selectPlayerBtn.textContent = '🎲 Spinning...';
    }
    
    // Show spinning animation
    if (playerNameEl) {
        playerNameEl.textContent = '🎲 Spinning...';
    }
    if (playerSection) {
        playerSection.style.display = 'flex';
        playerSection.classList.add('selecting');
    }
    
    // Hide buttons during selection
    document.getElementById('truthDareButtons').style.display = 'none';
    document.getElementById('categorySelector').style.display = 'none';
    
    // Filter out recently selected players
    let availablePlayers = players;
    if (recentlySelectedPlayers.length > 0 && recentlySelectedPlayers.length < players.length) {
        availablePlayers = players.filter(p => !recentlySelectedPlayers.includes(p.id));
    }
    
    if (availablePlayers.length === 0) {
        recentlySelectedPlayers = [];
        availablePlayers = players;
    }
    
    // Animate through players quickly before selecting (spinning effect)
    let spinCount = 0;
    const maxSpins = 15;
    const spinInterval = setInterval(() => {
        const randomIndex = Math.floor(Math.random() * availablePlayers.length);
        if (playerNameEl) {
            playerNameEl.textContent = availablePlayers[randomIndex].name;
        }
        spinCount++;
        
        if (spinCount >= maxSpins) {
            clearInterval(spinInterval);
            
            // Final random selection
            const finalRandomIndex = Math.floor(Math.random() * availablePlayers.length);
            selectedPlayer = availablePlayers[finalRandomIndex];
            
            // Track selection
            recentlySelectedPlayers.push(selectedPlayer.id);
            if (recentlySelectedPlayers.length > 3) {
                recentlySelectedPlayers.shift();
            }
            
            // Update display with final selection
            setTimeout(() => {
                if (playerNameEl) {
                    playerNameEl.textContent = selectedPlayer.name;
                }
                
                // Remove spinning animation
                if (playerSection) {
                    playerSection.classList.remove('selecting');
                }
                
                // Re-enable button
                if (selectPlayerBtn) {
                    selectPlayerBtn.disabled = false;
                    selectPlayerBtn.textContent = '🎯 Select Random Player';
                }
                
                // Show buttons
                document.getElementById('truthDareButtons').style.display = 'flex';
                document.getElementById('categorySelector').style.display = 'grid';
                
                selectedCategory = null;
                updateCategoryChips();
                
                // Add a subtle pulse animation
                if (playerSection) {
                    playerSection.style.animation = 'pulse 0.5s ease-in-out';
                    setTimeout(() => {
                        playerSection.style.animation = '';
                    }, 500);
                }

                confettiBurst();
                toast(`🎯 ${selectedPlayer.name} is up!`);
            }, 200);
        }
    }, 80);
}

function selectCategory(category) {
    selectedCategory = selectedCategory === category ? null : category;
    updateCategoryChips();
}

function updateCategoryChips() {
    const chips = document.querySelectorAll('.category-chip');
    chips.forEach(chip => {
        const category = chip.textContent.split(' ')[1];
        if (selectedCategory === category) {
            chip.classList.add('selected');
        } else {
            chip.classList.remove('selected');
        }
    });
}

function showCategorySelector(questionType) {
    if (!selectedPlayer) {
        showError('Select a player first!');
        return;
    }
    if (questionType !== 'TRUTH' && questionType !== 'DARE') {
        showError('Invalid choice. Please tap Truth or Dare again.');
        return;
    }
    
    // Proceed immediately with question selection
    // Category is optional - if selected, it will be used
    selectQuestion(questionType);
}

function selectQuestion(type) {
    if (!selectedPlayer) {
        showError('Select a player first!');
        return;
    }
    
    const questionList = type === 'TRUTH' ? questions.truth : questions.dare;
    let filteredQuestions = questionList;
    
    // Filter by category if selected
    if (selectedCategory) {
        filteredQuestions = filteredQuestions.filter(q => q.category === selectedCategory);
    }
    
    // Filter by player count
    filteredQuestions = filteredQuestions.filter(q => q.playersRequired <= players.length);
    
    if (filteredQuestions.length === 0) {
        filteredQuestions = questionList.filter(q => q.playersRequired <= players.length);
    }
    
    // Select random question
    const randomIndex = Math.floor(Math.random() * filteredQuestions.length);
    selectedQuestion = {...filteredQuestions[randomIndex]};
    
    // Replace player placeholders
    if (selectedQuestion.playersRequired > 1 && players.length >= 2) {
        const shuffled = [...players].sort(() => Math.random() - 0.5);
        let questionText = selectedQuestion.text;
        
        questionText = questionText.replace(/Player A/g, shuffled[0].name);
        if (shuffled.length > 1) {
            questionText = questionText.replace(/Player B/g, shuffled[1].name);
            questionText = questionText.replace(/Player X/g, shuffled[0].name);
            questionText = questionText.replace(/Player Y/g, shuffled[1].name);
        }
        
        selectedQuestion.text = questionText;
    }
    
    // Display question
    document.getElementById('questionType').textContent = 
        type === 'TRUTH' ? '💭 TRUTH' : '🔥 DARE';
    document.getElementById('questionText').textContent = selectedQuestion.text;
    document.getElementById('questionSection').classList.add('show');
    document.getElementById('playerSection').style.display = 'none';
    document.getElementById('truthDareButtons').style.display = 'none';
    document.getElementById('categorySelector').style.display = 'none';
    
    // Update stats
    gamesPlayed++;
    updateStreak();
    localStorage.setItem('gamesPlayed', gamesPlayed.toString());
    updateStats();
}

function closeQuestion() {
    document.getElementById('questionSection').classList.remove('show');
    document.getElementById('playerSection').style.display = 'flex';
    document.getElementById('truthDareButtons').style.display = 'flex';
    document.getElementById('categorySelector').style.display = 'grid';
    selectedQuestion = null;
}

function shareQuestion() {
    if (!selectedQuestion || !selectedPlayer) return;
    
    const shareText = `🎲 Spin & Dare\n\nPlayer: ${selectedPlayer.name}\nType: ${selectedQuestion.type}\nCategory: ${selectedQuestion.category}\n\n${selectedQuestion.text}\n\nDownload Spin & Dare for more fun! 🔥`;
    
    if (navigator.share) {
        navigator.share({
            title: 'Spin & Dare Challenge',
            text: shareText
        });
    } else {
        // Fallback: copy to clipboard
        navigator.clipboard.writeText(shareText).then(() => {
            alert('Question copied to clipboard!');
        });
    }
}

function updateStreak() {
    const today = new Date().toDateString();
    if (lastPlayedDate !== today) {
        const yesterday = new Date();
        yesterday.setDate(yesterday.getDate() - 1);
        if (lastPlayedDate === yesterday.toDateString()) {
            currentStreak++;
        } else {
            currentStreak = 1;
        }
        lastPlayedDate = today;
        localStorage.setItem('currentStreak', currentStreak.toString());
        localStorage.setItem('lastPlayedDate', lastPlayedDate);
    }
}

// Player Management
function showPlayerModal() {
    document.getElementById('playerModal').classList.add('show');
    renderPlayersList();
}

function closePlayerModal() {
    document.getElementById('playerModal').classList.remove('show');
    document.getElementById('playerNameInput').value = '';
}

function addPlayer() {
    const input = document.getElementById('playerNameInput');
    if (!input) {
        showError('Player input not found. Please refresh.');
        return;
    }
    
    const name = input.value.trim();
    
    if (!name) {
        alert('Please enter a player name');
        return;
    }
    
    const newPlayer = {
        id: Date.now(),
        name: name,
        timesSelected: 0,
        createdAt: Date.now()
    };
    
    players.push(newPlayer);
    savePlayers();
    input.value = '';
    renderPlayersList();
    updateStats();
    toast(`✅ Added ${name}`);
}

function deletePlayer(id) {
    if (confirm('Delete this player?')) {
        players = players.filter(p => p.id !== id);
        savePlayers();
        renderPlayersList();
        updateStats();
    }
}

function editPlayer(id) {
    const player = players.find(p => p.id === id);
    if (player) {
        const newName = prompt('Enter new name:', player.name);
        if (newName && newName.trim()) {
            player.name = newName.trim();
            savePlayers();
            renderPlayersList();
            updateStats();
        }
    }
}

function renderPlayersList() {
    const list = document.getElementById('playersList');
    list.innerHTML = '';
    
    if (players.length === 0) {
        list.innerHTML = '<p style="text-align: center; color: #666; padding: 20px;">No players yet. Add some players to get started!</p>';
        return;
    }
    
    players.forEach(player => {
        const item = document.createElement('div');
        item.className = 'player-item';
        item.innerHTML = `
            <div>
                <div class="name">${player.name}</div>
                <div style="font-size: 12px; color: #666;">Selected ${player.timesSelected} times</div>
            </div>
            <div class="actions">
                <button class="icon-btn" onclick="editPlayer(${player.id})">✏️</button>
                <button class="icon-btn" onclick="deletePlayer(${player.id})">🗑️</button>
            </div>
        `;
        list.appendChild(item);
    });
}

function savePlayers() {
    localStorage.setItem('players', JSON.stringify(players));
}

function showError(message) {
    const errorDiv = document.getElementById('errorMessage');
    errorDiv.textContent = message;
    errorDiv.style.display = 'block';
    setTimeout(() => {
        errorDiv.style.display = 'none';
    }, 3000);
}

function toast(message) {
    const el = document.getElementById('toast');
    if (!el) return;
    el.textContent = message;
    el.classList.add('show');
    setTimeout(() => el.classList.remove('show'), 1800);
}

function toggleDarkMode() {
    isDarkMode = !isDarkMode;
    localStorage.setItem('darkMode', isDarkMode ? 'true' : 'false');
    applyDarkMode(isDarkMode);
    toast(isDarkMode ? '🌙 Dark mode on' : '☀️ Light mode on');
}

function applyDarkMode(enabled) {
    document.body.classList.toggle('dark', !!enabled);
}

function resetGame() {
    const ok = confirm('Reset everything? This clears players, stats, and streak.');
    if (!ok) return;
    localStorage.removeItem('players');
    localStorage.removeItem('gamesPlayed');
    localStorage.removeItem('currentStreak');
    localStorage.removeItem('lastPlayedDate');
    localStorage.removeItem('hasSeenOnboarding');
    recentlySelectedPlayers = [];
    players = [];
    selectedPlayer = null;
    selectedQuestion = null;
    selectedCategory = null;
    gamesPlayed = 0;
    currentStreak = 0;
    lastPlayedDate = '';

    // Reset UI
    document.getElementById('questionSection').classList.remove('show');
    document.getElementById('selectedPlayerName').textContent = 'Tap to select player';
    document.getElementById('truthDareButtons').style.display = 'none';
    document.getElementById('categorySelector').style.display = 'none';
    document.getElementById('playerModal').classList.remove('show');
    document.getElementById('onboarding').style.display = 'block';
    document.getElementById('gameScreen').style.display = 'none';

    renderPlayersList();
    updateStats();
    toast('🧹 Reset done');
}

function confettiBurst() {
    // Lightweight confetti: create 24 pieces and let CSS animate them
    const colors = ['#FF6B6B', '#4ECDC4', '#FFD93D', '#A78BFA', '#FF8E53', '#FF6B9B'];
    const count = 24;
    for (let i = 0; i < count; i++) {
        const d = document.createElement('div');
        d.className = 'confetti';
        d.style.left = `${Math.random() * 100}vw`;
        d.style.background = colors[Math.floor(Math.random() * colors.length)];
        d.style.width = `${8 + Math.random() * 8}px`;
        d.style.height = `${10 + Math.random() * 10}px`;
        d.style.animationDuration = `${650 + Math.random() * 550}ms`;
        document.body.appendChild(d);
        setTimeout(() => d.remove(), 1400);
    }
}

// Initialize on load
if (document.readyState === 'loading') {
    window.addEventListener('DOMContentLoaded', init);
} else {
    // DOM is already loaded
    init();
}

