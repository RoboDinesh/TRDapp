# 🎲 Spin & Dare - Truth or Dare Game

A modern, fun, and viral Truth or Dare Android application built with Kotlin and Jetpack Compose.

## 📱 Features

### Core Features
- ✅ Add, edit, and delete player names (minimum 2 players)
- ✅ Randomly select players for each round (smart algorithm avoids repetition)
- ✅ Truth and Dare question types
- ✅ 5 Categories: Fun, Funny, Spicy, Friends, Couples
- ✅ Multi-player challenges (2+ players)
- ✅ 100+ pre-loaded questions

### Popular / Viral Features
- 🎨 Modern gradient UI with animations
- 🌙 Dark Mode & Light Mode support
- 📱 Offline support (no internet required)
- 📤 Share results to WhatsApp, Instagram, Snapchat, etc.
- 🔥 Daily streak tracking
- 📊 Game statistics (games played, streak)

### UI/UX
- Modern Material Design 3
- Smooth animations (fade, scale, slide)
- Big buttons with emoji support 😈🔥😂
- Responsive for all screen sizes
- Simple onboarding screen

## 🏗️ Project Structure

```
app/
├── src/main/
│   ├── java/com/spindare/truthordare/
│   │   ├── data/
│   │   │   ├── dao/          # Room DAOs
│   │   │   ├── database/     # Room database
│   │   │   ├── model/        # Data models
│   │   │   ├── preferences/  # DataStore preferences
│   │   │   └── repository/   # Repository pattern
│   │   ├── ui/
│   │   │   ├── screens/      # Compose screens
│   │   │   ├── theme/        # App theme
│   │   │   └── viewmodel/    # ViewModels
│   │   ├── util/             # Utility classes
│   │   ├── MainActivity.kt   # Main entry point
│   │   └── SpinAndDareApplication.kt
│   ├── res/                   # Resources
│   └── assets/
│       └── questions.json    # 100+ Truth & Dare questions
```

## 🚀 Getting Started

### Prerequisites
- Android Studio Hedgehog (2023.1.1) or later
- Android SDK 24 (Android 7.0) or higher
- Kotlin 1.9.20 or later
- JDK 17

### Installation

1. **Clone or download the project**
   ```bash
   cd TRDapp
   ```

2. **Open in Android Studio**
   - Open Android Studio
   - Select "Open an Existing Project"
   - Navigate to the `TRDapp` folder
   - Click "OK"

3. **Sync Gradle**
   - Android Studio will automatically sync Gradle
   - Wait for the sync to complete
   - If prompted, accept the Gradle sync

4. **Run the app**
   - Connect an Android device or start an emulator
   - Click the "Run" button (green play icon) or press `Shift + F10`
   - Select your device/emulator
   - The app will build and install

### Building from Command Line

```bash
# Debug build
./gradlew assembleDebug

# Release build
./gradlew assembleRelease

# Install on connected device
./gradlew installDebug
```

## 📦 Dependencies

- **Jetpack Compose** - Modern UI toolkit
- **Room** - Local database
- **DataStore** - Preferences storage
- **Navigation Compose** - Navigation between screens
- **Gson** - JSON parsing
- **Material Design 3** - UI components

## 🎮 How to Play

1. **First Launch**: You'll see the onboarding screen
2. **Add Players**: Tap the "+" icon or "Add Players" button
   - Add at least 2 players
   - You can edit or delete players anytime
3. **Start Playing**:
   - Tap "🎯 Select Player" to randomly choose a player
   - Choose "Truth" or "Dare"
   - Optionally select a category (Fun, Funny, Spicy, Friends, Couples)
   - Read the challenge and complete it!
4. **Share Results**: Tap the "Share" button to share funny moments

## 🎨 Customization

### Adding More Questions

Edit `app/src/main/assets/questions.json`:

```json
{
  "truth": [
    {"id": 51, "text": "Your new truth question", "category": "FUN", "type": "TRUTH", "playersRequired": 1}
  ],
  "dare": [
    {"id": 171, "text": "Your new dare challenge", "category": "FUNNY", "type": "DARE", "playersRequired": 1}
  ]
}
```

### Changing Colors

Edit `app/src/main/java/com/spindare/truthordare/ui/theme/Color.kt`:

```kotlin
val PrimaryLight = Color(0xFFFF6B6B) // Change this color
```

### Adding Sound Effects

1. Add sound files to `app/src/main/res/raw/`
2. Implement MediaPlayer in `GameViewModel`
3. Play sounds on button clicks

## 🔧 Architecture

- **MVVM Pattern**: Separation of concerns
- **Repository Pattern**: Data abstraction
- **Room Database**: Local storage for players
- **DataStore**: Settings and preferences
- **StateFlow**: Reactive state management
- **Jetpack Compose**: Declarative UI

## 📱 App Icon & Splash Screen

The app uses adaptive icons. To customize:

1. Replace `ic_launcher.png` files in `res/mipmap-*` folders
2. Update `ic_launcher.xml` for adaptive icon
3. Add splash screen in `MainActivity` if needed

## 🌍 Localization (Future Enhancement)

To add regional languages:

1. Create `values-hi/strings.xml` for Hindi
2. Create `values-kn/strings.xml` for Kannada
3. Create `values-ta/strings.xml` for Tamil
4. Translate all strings from `values/strings.xml`

## 📈 Play Store Optimization

### Keywords
- truth or dare game
- party game
- friends game
- offline fun
- dare challenges
- truth questions

### Screenshots Needed
- Onboarding screen
- Game screen with player selection
- Question display
- Player management
- Dark mode

## 🐛 Troubleshooting

### Build Errors
- **Gradle sync failed**: Check internet connection, invalidate caches (File → Invalidate Caches)
- **SDK not found**: Install required SDK versions in SDK Manager
- **Kotlin version mismatch**: Update Kotlin plugin in Android Studio

### Runtime Errors
- **Questions not loading**: Ensure `questions.json` is in `assets/` folder
- **Database errors**: Clear app data and reinstall
- **Navigation issues**: Check NavHost setup in MainActivity

## 🔐 Permissions

- **Internet**: For future features (currently not used)
- **Storage**: For sharing images (optional)

## 📄 License

This project is open source and available for personal and commercial use.

## 🤝 Contributing

Contributions are welcome! Feel free to:
- Add more questions
- Improve UI/UX
- Add new features
- Fix bugs
- Improve performance

## 📞 Support

For issues or questions:
1. Check the troubleshooting section
2. Review the code comments
3. Open an issue on GitHub

## 🎉 Enjoy!

Have fun playing Truth or Dare with your friends! 🔥

---

**Made with ❤️ using Kotlin & Jetpack Compose**

