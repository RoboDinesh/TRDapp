# 🚀 Quick Start Guide

## Prerequisites
- Android Studio Hedgehog (2023.1.1) or later
- Android SDK 24+ installed
- JDK 17

## Steps to Run

1. **Open Project**
   - Open Android Studio
   - File → Open → Select `TRDapp` folder

2. **Sync Gradle**
   - Wait for Gradle sync to complete (bottom status bar)
   - If errors occur, click "Sync Now"

3. **Run on Device/Emulator**
   - Connect Android device (USB debugging enabled) OR
   - Create/Start an Android Virtual Device (AVD)
   - Click Run button (▶️) or press `Shift + F10`
   - Select your device

4. **First Launch**
   - You'll see the onboarding screen
   - Tap "Get Started"

5. **Add Players**
   - Tap the "+" icon in top right
   - Add at least 2 players
   - Tap "Add" for each player

6. **Play!**
   - Tap "🎯 Select Player"
   - Choose "Truth" or "Dare"
   - Complete the challenge!

## Troubleshooting

**Build fails?**
- File → Invalidate Caches → Invalidate and Restart
- Clean Project: Build → Clean Project
- Rebuild: Build → Rebuild Project

**Questions not loading?**
- Ensure `app/src/main/assets/questions.json` exists
- Check file is not corrupted

**Database errors?**
- Uninstall app from device
- Reinstall

**Navigation issues?**
- Check MainActivity.kt navigation setup
- Ensure all screens are registered in NavHost

## Project Structure Quick Reference

- `MainActivity.kt` - Entry point, navigation setup
- `ui/screens/` - All UI screens (GameScreen, PlayerManagementScreen, OnboardingScreen)
- `ui/viewmodel/` - ViewModels (GameViewModel, PlayerViewModel)
- `data/` - Database, repositories, models
- `assets/questions.json` - All Truth & Dare questions

## Next Steps

- Customize colors in `ui/theme/Color.kt`
- Add more questions in `assets/questions.json`
- Customize UI in screen files
- Add sound effects (add files to `res/raw/`)

Happy coding! 🎉

