# NewsApp Android Studio Import Guide

## Project Overview
This is a complete Android TV News Application built with Kotlin and Jetpack Compose for TV. The app displays animated news headlines from RSS feeds with customizable categories, regions, and display preferences.

## Features Implemented
- ✅ RSS Feed Integration (Times of India top stories included)
- ✅ Animated News Display with category-based colors
- ✅ User Preferences (categories, regions, duration, dark mode)
- ✅ Offline Support with Room Database
- ✅ MVVM Architecture with Clean Architecture
- ✅ Hilt Dependency Injection
- ✅ Android TV Optimized UI

## Prerequisites
- Android Studio Hedgehog (2023.1.1) or later
- Android SDK 34
- JDK 17
- Android TV Emulator or physical device

## Import Steps

### 1. Open Android Studio
1. Launch Android Studio
2. Click **"Open"** or **"File → Open"**
3. Navigate to the project root directory (`NewsApp/`)
4. Click **"OK"**

### 2. Sync Project
1. Android Studio will automatically detect the Gradle configuration
2. Click **"Sync Now"** when prompted in the notification bar
3. Wait for Gradle sync to complete (may take 2-5 minutes)

### 3. Configure SDK
1. Go to **File → Project Structure → SDK Location**
2. Ensure **JDK 17** is selected
3. Verify **Android SDK Location** is set correctly

### 4. Build Project
1. Click **Build → Make Project** (or Ctrl+F9)
2. Wait for build to complete successfully

### 5. Run Configuration
1. Click **Run → Edit Configurations**
2. Create new **Android App** configuration
3. Select **app** module
4. Choose target device:
   - **Android TV Emulator** (recommended)
   - Physical Android TV device

### 6. Create Android TV Emulator (if needed)
1. Open **Device Manager**
2. Click **Create Device**
3. Select **TV** category
4. Choose **Android TV (1080p)** or **Android TV (4K)**
5. Select **API 34** system image
6. Complete emulator setup

### 7. Run Application
1. Click **Run** button (or Shift+F10)
2. Select your target device
3. The app will install and launch automatically

## Project Structure
```
NewsApp/
├── app/
│   ├── src/main/java/com/newsapp/tv/
│   │   ├── MainActivity.kt          # Main TV activity
│   │   ├── NewsApp.kt              # Application class
│   │   ├── data/                   # Data layer
│   │   │   ├── model/              # Data models
│   │   │   ├── db/                 # Room database
│   │   │   └── repository/         # Repository pattern
│   │   ├── di/                     # Dependency injection
│   │   └── ui/                     # UI layer
│   │       ├── NewsViewModel.kt    # ViewModel
│   │       └── screens/            # Compose screens
│   ├── src/main/res/               # Resources
│   └── build.gradle.kts           # App-level build config
├── build.gradle.kts               # Project-level build config
├── gradle.properties              # Gradle settings
└── settings.gradle.kts            # Project settings
```

## Key Dependencies
- **Jetpack Compose for TV**: UI framework
- **Room Database**: Local data storage
- **Hilt**: Dependency injection
- **Rome Tools**: RSS feed parsing
- **Coroutines**: Async programming

## Troubleshooting

### Build Issues
1. **JDK Version**: Ensure JDK 17 is installed and configured
2. **Gradle Sync**: Try **File → Invalidate Caches and Restart**
3. **Dependencies**: Check internet connection for dependency downloads

### Runtime Issues
1. **Network Permission**: App requires internet for RSS feeds
2. **TV Compatibility**: Ensure running on Android TV emulator/device
3. **RSS Feed**: Default Times of India feed included, add more via Settings

### Common Fixes
```bash
# Clean and rebuild
./gradlew clean build

# Refresh dependencies
./gradlew --refresh-dependencies
```

## Testing
- **Unit Tests**: Located in `app/src/test/java/`
- **UI Tests**: Use Android TV emulator for manual testing
- **RSS Testing**: Verify internet connection and RSS feed URLs

## Development Tips
1. **Settings Screen**: Press Menu button or use D-pad to access settings
2. **RSS Feeds**: Add custom feeds via Settings → Add Custom RSS Feed
3. **Categories**: Filter news by categories and regions
4. **Animation**: Control animation speed and pause/play

## Next Steps
1. Add more RSS feeds for different news sources
2. Implement additional news categories
3. Add news search functionality
4. Enhance animations and transitions
5. Add voice search support for Android TV

## Support
For issues or questions:
1. Check build logs in Android Studio
2. Verify all dependencies are properly synced
3. Ensure Android TV emulator is properly configured
