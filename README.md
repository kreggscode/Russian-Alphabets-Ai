# 🇷🇺 Russian Alphabets AI

[![Android](https://img.shields.io/badge/Platform-Android-green.svg)](https://www.android.com/)
[![Kotlin](https://img.shields.io/badge/Language-Kotlin-purple.svg)](https://kotlinlang.org/)
[![Jetpack Compose](https://img.shields.io/badge/UI-Jetpack%20Compose-blue.svg)](https://developer.android.com/jetpack/compose)
[![License](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

**Master the Russian language with AI-powered learning!**

A premium, visually stunning Android application that combines modern UI design with artificial intelligence to create an immersive Russian language learning experience.

## 📱 Download

<a href="https://play.google.com/store/apps/details?id=com.kreggscode.russianalphabets">
  <img src="https://play.google.com/intl/en_us/badges/static/images/badges/en_badge_web_generic.png" alt="Get it on Google Play" height="80"/>
</a>

## ✨ Features

### 🔤 Interactive Alphabets
- Learn all 33 letters of the Russian Cyrillic alphabet
- Interactive letter tracing for practice
- Pronunciation guides with phonetic examples
- Example words with translations
- Audio pronunciation (Text-to-Speech ready)

### 🤖 AI Language Expert
- Powered by **Pollinations AI** with temperature set to 1.0
- Real-time chat with Russian language expert
- Get instant answers about grammar, vocabulary, and pronunciation
- Cultural insights and historical context
- Conversation history for contextual responses

### 📸 Smart Scanner
- Point your camera at any object
- Get instant Russian translations
- ML Kit integration for object detection
- Learn vocabulary naturally in your environment

### 🎨 Premium UI Design
- **Glassmorphic design** with frosted glass effects
- Smooth animations with spring physics
- **Dark/Light mode** toggle
- Edge-to-edge immersive experience
- Floating navigation bar (hidden on Chat screen)
- Beautiful gradient buttons and cards

### 🏛️ Cultural Exploration
- Russian history from Kievan Rus' to modern times
- Traditional cuisine and famous dishes
- Literature and famous authors
- Music, ballet, and arts
- Traditions and celebrations

### 📊 Progress Tracking
- Monitor letters learned
- Track learning statistics
- Achievement system (coming soon)
- Personalized recommendations

## 🛠️ Technology Stack

### Core Technologies
- **Kotlin** - Modern, concise programming language
- **Jetpack Compose** - Declarative UI framework
- **Material Design 3** - Latest design system
- **MVVM Architecture** - Clean, maintainable code structure

### Key Libraries
- **Hilt/Dagger** - Dependency injection
- **Ktor Client** - Networking for AI integration
- **Navigation Compose** - Screen navigation
- **DataStore** - Local data persistence
- **CameraX** - Camera integration
- **ML Kit** - Object detection and text recognition
- **Coil** - Image loading

### AI Integration
- **Pollinations AI** - Text generation and translation
  - Model: OpenAI
  - Temperature: 1.0 (balanced creativity)
  - No API key required!

### Annotation Processing
- **KSP (Kotlin Symbol Processing)** - Modern, fast annotation processing
- ⚠️ **NOT using KAPT** - Ensures Java 17+ compatibility

## 🏗️ Project Structure

```
app/
├── src/main/
│   ├── java/com/kreggscode/russianalphabets/
│   │   ├── data/
│   │   │   ├── api/
│   │   │   │   └── PollinationsAIService.kt
│   │   │   └── model/
│   │   │       ├── RussianLetter.kt
│   │   │       └── ChatMessage.kt
│   │   ├── di/
│   │   │   └── AppModule.kt
│   │   ├── ui/
│   │   │   ├── components/
│   │   │   │   └── PremiumComponents.kt
│   │   │   ├── screens/
│   │   │   │   ├── HomeScreen.kt
│   │   │   │   ├── AlphabetsScreen.kt
│   │   │   │   ├── ScannerScreen.kt
│   │   │   │   ├── ChatScreen.kt
│   │   │   │   ├── ChatViewModel.kt
│   │   │   │   ├── CultureScreen.kt
│   │   │   │   ├── ScannerViewModel.kt
│   │   │   └── theme/
│   │   │       ├── Theme.kt
│   │   │       └── Type.kt
│   │   ├── MainActivity.kt
│   │   └── RussianAlphabetsApp.kt
│   └── res/
│       ├── values/
│       │   ├── strings.xml
│       │   └── themes.xml
│       └── xml/
│           ├── backup_rules.xml
│           └── data_extraction_rules.xml
├── build.gradle.kts
└── proguard-rules.pro
```

## 🎨 UI Components

### Premium Components
- **GlassmorphicCard** - Frosted glass effect with blur
- **PremiumCard** - Gradient-bordered elevated cards
- **AnimatedGradientButton** - Spring-animated gradient buttons
- **PulsingIcon** - Breathing animations for AI features
- **FloatingNavigationBar** - Glass effect bottom navigation
- **StatCard** - Metric display cards
- **AnimatedProgressBar** - Smooth gradient progress indicators

### Color Scheme
- **Primary**: Indigo (#6366F1)
- **Secondary**: Purple (#8B5CF6)
- **Tertiary**: Pink (#EC4899)
- **Accent**: Teal (#14B8A6)
- **Russian Theme**: Red (#D52B1E), Blue (#0039A6), White (#FFFFFF)

## 🚀 Getting Started

### Prerequisites
- Android Studio Hedgehog or later
- JDK 17 or higher
- Android SDK 24+ (Android 7.0+)
- Gradle 8.2+

### Installation

1. **Clone the repository**
```bash
git clone https://github.com/kreggscode/Russian-Alphabets-Ai.git
cd Russian-Alphabets-Ai
```

2. **Open in Android Studio**
   - Open Android Studio
   - Select "Open an Existing Project"
   - Navigate to the cloned directory
   - Wait for Gradle sync to complete

3. **Run the app**
   - Connect an Android device or start an emulator
   - Click the "Run" button or press Shift+F10
   - Select your device and click OK

### Build APK
```bash
./gradlew assembleRelease
```

The APK will be generated at:
```
app/build/outputs/apk/release/app-release.apk
```

## 📖 Documentation

- **Landing Page**: [https://kreggscode.github.io/Russian-Alphabets-Ai/](https://kreggscode.github.io/Russian-Alphabets-Ai/)
- **Privacy Policy**: [docs/privacy.html](docs/privacy.html)
- **Terms & Conditions**: [docs/terms.html](docs/terms.html)

## 🔑 Key Features Implementation

### AI Chat (Pollinations AI)
```kotlin
// Temperature set to 1.0 for balanced responses
val request = AIRequest(
    model = "openai",
    messages = messages,
    temperature = 1.0,
    max_tokens = 500
)
```

### Glassmorphic Design
```kotlin
Card(
    shape = RoundedCornerShape(24.dp),
    colors = CardDefaults.cardColors(
        containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.7f)
    ),
    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
)
```

### Navigation Bar Behavior
- Visible on: Home, Alphabets, Scanner, Culture screens
- Hidden on: Chat screen (for better keyboard handling)

### Back Button Handling
- Enabled `android:enableOnBackInvokedCallback="true"` in AndroidManifest
- BackHandler navigates to home screen from any page

## 🌐 API Integration

### Pollinations AI
- **Endpoint**: `https://text.pollinations.ai/openai`
- **Model**: OpenAI
- **Temperature**: 1.0
- **Features**: Text generation, translation, conversation
- **No API key required!**

### System Prompt
```
You are a friendly and knowledgeable Russian language expert and cultural ambassador. 
You help people learn Russian language, understand Cyrillic alphabet, explore Russian culture, 
history, cuisine, and traditions. You provide clear explanations, pronunciation guides, 
and interesting cultural insights. Be encouraging and patient with learners.
```

## 📱 Screens

1. **Home Screen**
   - Welcome message in Russian and English
   - Learning statistics
   - Quick action buttons
   - Category cards (Alphabets, Words, Phrases, History, Cuisine, AI Chat)

2. **Alphabets Screen**
   - 3-column grid of all 33 Russian letters
   - Tap any letter for detailed view
   - Letter detail includes: uppercase, lowercase, pronunciation, example word
   - Practice tracing area

3. **Scanner Screen**
   - Camera preview (CameraX ready)
   - Object detection with ML Kit
   - Instant Russian translation
   - English to Russian conversion

4. **Chat Screen**
   - AI-powered Russian language expert
   - Conversation history (last 5 messages)
   - Floating input box
   - No navigation bar (better keyboard handling)
   - Welcome message with feature list

5. **Culture Screen**
   - History section
   - Cuisine section
   - Literature section
   - Arts & Music section
   - Traditions section

## 🎯 Roadmap

- [ ] Text-to-Speech for pronunciation
- [ ] Quiz and flashcard system
- [ ] Achievement badges
- [ ] Offline mode with cached content
- [ ] Social sharing features
- [ ] Progress synchronization
- [ ] More cultural content
- [ ] Video lessons integration

## 🤝 Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

1. Fork the project
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 👨‍💻 Developer

**KreggsCode**
- Email: [kreg9da@gmail.com](mailto:kreg9da@gmail.com)
- GitHub: [@kreggscode](https://github.com/kreggscode)

## 🙏 Acknowledgments

- **Pollinations AI** - For providing free, open AI services
- **Google ML Kit** - For on-device machine learning
- **Jetpack Compose** - For modern Android UI development
- **Material Design** - For beautiful design guidelines
- Russian language educators and cultural experts

## 📞 Support

For support, email [kreg9da@gmail.com](mailto:kreg9da@gmail.com) or open an issue on GitHub.

## ⭐ Show Your Support

If you like this project, please give it a ⭐ on GitHub!

---

**Made with ❤️ by KreggsCode**

**Powered by Pollinations AI 🌸**
