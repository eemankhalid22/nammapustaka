# 📚 NammaPustaka — Smart Library App for Rural Schools

A simple, smart library management app built in Kotlin for rural school libraries.
Uses Room Database, Google Gemini AI for Kannada summaries, and ML Kit QR scanning.

---

## 🚀 Quick Start

### Step 1: Open in Android Studio
1. Extract `NammaPustaka.zip`
2. Open Android Studio → **File → Open** → Select the `NammaPustaka` folder
3. Wait for Gradle sync to complete (requires internet)

### Step 2: Add Your Gemini API Key
1. Open: `app/src/main/java/com/nammapustaka/app/util/Constants.kt`
2. Replace `API_KEY_HERE` with your actual Gemini API key:
```kotlin
const val GEMINI_API_KEY = "YOUR_ACTUAL_KEY_HERE"
```
3. Get a **free** Gemini API key at: https://aistudio.google.com/

### Step 3: Run the App
1. Connect an Android device (API 24+) or start an emulator
2. Click the **▶ Run** button in Android Studio
3. App launches automatically!

---

## 📱 App Features

| Feature | Description |
|---|---|
| 📖 Home Screen | Grid of books (2 columns) with RecyclerView |
| 🔍 Search | Search by title or author — live filtering |
| 📝 Book Detail | English summary + Kannada AI translation |
| 🌟 Gemini AI | Generates Kannada summary using Gemini 1.5 Flash |
| ➕ Add Book | Form to add books — saved in Room Database |
| 📷 QR Scanner | ML Kit camera scanner — shows "Book Issued Successfully" |
| ⚠️ Overdue Banner | Red overdue status shown on home screen |
| 💾 Room Database | 8 hardcoded sample books pre-loaded |

---

## 🏗️ Project Structure

```
NammaPustaka/
├── app/
│   ├── build.gradle                         ← App-level dependencies
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/nammapustaka/app/
│       │   ├── adapter/
│       │   │   └── BookAdapter.kt           ← RecyclerView adapter
│       │   ├── data/
│       │   │   ├── dao/BookDao.kt           ← Room DAO
│       │   │   ├── db/AppDatabase.kt        ← Room Database + seed data
│       │   │   ├── db/BookRepository.kt     ← Repository pattern
│       │   │   └── entity/Book.kt           ← Room Entity
│       │   ├── ui/
│       │   │   ├── home/
│       │   │   │   ├── MainActivity.kt      ← Home screen
│       │   │   │   └── HomeViewModel.kt     ← Home ViewModel
│       │   │   ├── detail/
│       │   │   │   ├── BookDetailActivity.kt ← Book detail + Gemini
│       │   │   │   └── BookDetailViewModel.kt ← Gemini API logic
│       │   │   ├── addbook/
│       │   │   │   ├── AddBookActivity.kt   ← Add book form
│       │   │   │   └── AddBookViewModel.kt  ← Save to Room
│       │   │   └── scanner/
│       │   │       └── QrScannerActivity.kt ← ML Kit QR scanner
│       │   └── util/
│       │       └── Constants.kt             ← ⚠️ PASTE API KEY HERE
│       └── res/
│           ├── layout/                      ← All XML layouts
│           ├── drawable/                    ← Icons + backgrounds
│           ├── values/                      ← Colors, strings, themes
│           └── menu/                        ← Menu items
├── build.gradle                             ← Root Gradle config
└── settings.gradle
```

---

## 🔑 Where to Paste API Key

**File:** `app/src/main/java/com/nammapustaka/app/util/Constants.kt`

```kotlin
object Constants {
    // ============================================================
    // PASTE YOUR GEMINI API KEY HERE
    // Get your free API key from: https://aistudio.google.com/
    // ============================================================
    const val GEMINI_API_KEY = "API_KEY_HERE"   // ← Replace this
    ...
}
```

---

## 🛠️ How to Build APK

### Debug APK (for testing):
1. In Android Studio: **Build → Build Bundle(s) / APK(s) → Build APK(s)**
2. APK location: `app/build/outputs/apk/debug/app-debug.apk`

### Release APK (for distribution):
1. **Build → Generate Signed Bundle / APK**
2. Follow the signing wizard
3. APK location: `app/build/outputs/apk/release/`

### Command Line:
```bash
cd NammaPustaka
./gradlew assembleDebug
# APK: app/build/outputs/apk/debug/app-debug.apk
```

---

## 📦 Tech Stack

| Component | Library / Version |
|---|---|
| Language | Kotlin 1.9.22 |
| UI | XML Layouts + RecyclerView |
| Database | Room 2.6.1 |
| AI | Google Gemini 1.5 Flash (generativeai 0.7.0) |
| QR Scanner | ML Kit Barcode Scanning 17.2.0 |
| Camera | CameraX 1.3.1 |
| UI Components | Material Design 1.11.0 |
| Build | Gradle 8.4, AGP 8.2.0 |

---

## 🎨 Design Theme

- **Background:** Cream (`#FDF6EC`)
- **Toolbar:** Rich Brown (`#6D3B2E`)
- **Cards:** White with rounded corners (12dp)
- **Overdue text:** Red (`#C62828`)
- **Accent:** Light Brown/Gold (`#C49A6C`)

---

## ⚠️ Requirements

- Android Studio Hedgehog (2023.1.1) or newer
- Android SDK 34
- Min Android version: API 24 (Android 7.0)
- Internet connection for Gemini AI feature
- Physical device OR emulator with camera for QR scanner

---

## 📖 Sample Books Included

The app comes pre-loaded with 8 Indian children's books:
1. Malgudi Days — R.K. Narayan
2. Swami and Friends — R.K. Narayan
3. Panchatantra Stories — Vishnu Sharma
4. The Blue Umbrella — Ruskin Bond
5. Gopal and the Hilsa Fish — Traditional Bengali
6. Akbar and Birbal Stories — Traditional Indian Tales
7. Tenali Rama Stories — Traditional Telugu Folktales
8. Jataka Tales — Buddhist Tradition

---

*Built with ❤️ for rural school libraries in Karnataka, India*
