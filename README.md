# News TV App

An Android TV application that displays animated news headlines from various RSS feeds. Built with Kotlin and Jetpack Compose for TV.

## Features

- **RSS Feed Integration**
  - Configurable RSS feeds with categories and regions
  - Priority-based feed ordering
  - Automatic news fetching and caching

- **Animated News Display**
  - Smooth transitions between headlines
  - Category-based background colors
  - Configurable display duration
  - Pause/Play functionality

- **User Preferences**
  - Select preferred news categories
  - Choose preferred regions
  - Adjust headline display duration
  - Toggle dark mode
  - Control animation playback

- **Offline Support**
  - Local caching of news headlines
  - Persistent user preferences
  - Room database integration

## Technical Stack

- **Language:** Kotlin
- **UI Framework:** Jetpack Compose for TV
- **Architecture:** MVVM with Clean Architecture
- **Dependencies:**
  - AndroidX TV Foundation
  - Room Database
  - Hilt for DI
  - Kotlin Coroutines
  - RSS Parser
  - Retrofit for networking

## Setup

1. Clone the repository
2. Open in Android Studio
3. Sync Gradle dependencies
4. Run on an Android TV device or emulator

## Development

The project follows MVVM architecture with the following components:

- **Data Layer**
  - Room Database
  - Repository Pattern
  - Data Models

- **Domain Layer**
  - Use Cases
  - Business Logic

- **UI Layer**
  - Compose UI Components
  - ViewModel
  - State Management

## Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## License

This project is licensed under the MIT License - see the LICENSE file for details. 