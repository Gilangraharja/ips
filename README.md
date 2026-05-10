# Smart IPS Learning - Android Educational Application

An adaptive learning platform for Indonesian History (IPS) based on Android with intelligent difficulty adjustment using the **Fuzzy Sugeno Algorithm**.

## 📱 Overview

**Smart IPS Learning** is designed to help junior high school (SMP) students learn Indonesian History effectively through:

- **Adaptive Quizzes**: Difficulty adjusts based on student performance
- **Smart Content**: Organized materials with 6 main categories
- **Progress Tracking**: Comprehensive statistics and learning analytics
- **Dual Roles**: Separate interfaces for Teachers and Students
- **Fuzzy Intelligence**: Sophisticated algorithm for personalized learning difficulty

## 🎯 Target Audience

- **Students**: SMP (Junior High School) grade 7-9 students
- **Teachers**: IPS subject teachers for monitoring and content management
- **Indonesia-based**: Focuses on national curriculum (Kurikulum Merdeka)

## 🏗️ Architecture

The application follows **Clean Architecture** with clear separation of concerns:

```
Presentation Layer (UI) 
    ↓
Domain Layer (Models, Repositories, Use Cases)
    ↓
Data Layer (Database, Remote Services, Repositories)
```

### Technology Stack

| Layer | Technology |
|-------|-----------|
| UI | Jetpack Compose, Material Design 3 |
| Architecture | MVVM + Clean Architecture |
| Database | Room (SQLite) |
| Dependency Injection | Hilt |
| Async Operations | Coroutines, Flow |
| Navigation | Compose Navigation |
| Logging | Timber |
| Charts | MPAndroidChart |

## 📚 Project Structure

```
com.example.adaftifapp/
├── data/
│   ├── local/
│   │   ├── dao/              # Database Access Objects
│   │   ├── entities/         # Room Entity Classes
│   │   └── SmartIPSDatabase.kt
│   ├── repositories/         # Repository Implementations
│   └── seed/                 # Sample Data
├── domain/
│   ├── models/              # Domain Models & Enums
│   ├── repositories/        # Repository Interfaces
│   └── usecases/            # Business Logic (Fuzzy Algorithm)
├── di/                      # Hilt DI Configuration
├── ui/
│   ├── navigation/          # Navigation Routes
│   ├── screens/
│   │   ├── auth/           # Login, Register
│   │   ├── student/        # Student Screens
│   │   └── teacher/        # Teacher Screens
│   ├── viewmodels/         # MVVM ViewModels
│   └── theme/              # Material Design Theme
├── utils/                   # Helper Functions & Extensions
├── MainActivity.kt
└── SmartIPSApplication.kt
```

## 🔬 Fuzzy Sugeno Algorithm

The core intelligence of the system uses **Fuzzy Logic** to determine question difficulty:

### Input Variables
1. **Nilai (Score)**: Student's current score (0-100)
2. **Waktu (Time)**: Response time in minutes (0-20)
3. **Tingkat Sebelumnya (Previous Difficulty)**: Mudah (0.3), Sedang (0.5), Sulit (0.7)

### Membership Functions
```
Nilai:
  - Rendah: 0-60
  - Sedang: 50-80
  - Tinggi: 75-100

Waktu:
  - Cepat: 0-10 minutes
  - Sedang: 8-15 minutes
  - Lama: 13-20 minutes
```

### Output Rules
- **27 Inference Rules** covering all input combinations
- **Weighted Average Defuzzification**
- Output Range: 0.0 - 1.0
  - 0.0 - 0.4 → **Mudah** (Easy)
  - 0.41 - 0.6 → **Sedang** (Medium)
  - 0.61 - 1.0 → **Sulit** (Hard)

## 📖 Learning Materials Categories

The application covers 6 main categories of Indonesian History:

1. **Penjelajahan Samudra** (Maritime Exploration)
2. **Kolonialisme** (Colonialism)
3. **Imperialisme** (Imperialism)
4. **Pergerakan Nasional** (National Movement)
5. **Nasionalisme Indonesia** (Indonesian Nationalism)
6. **Jati Diri Bangsa** (National Identity)

## 👥 User Roles

### 👨‍🎓 Student Features
- Browse learning materials
- Take adaptive quizzes
- View learning history
- Track personal progress
- Track learning statistics by category
- View recommendations for next topics

### 👨‍🏫 Teacher Features
- Create and manage learning materials
- Create and manage quiz questions
- Set up material categories
- Define question difficulty levels
- Monitor student progress
- View class statistics
- Export student reports

## 🗄️ Database Schema

### Users Table
- uid (Primary Key)
- nama, email, role (guru/siswa)
- kelas, nis (for students)
- photoUrl, phone
- createdAt

### Materi Table
- idMateri (Primary Key)
- judul, deskripsi, isiMateri
- gambar, videoUrl
- kategori, tingkatKesulitan
- createdBy, timestamps

### Soal Table
- idSoal (Primary Key)
- pertanyaan, opsiA-D, jawabanBenar
- tingkatKesulitan, pembahasan
- kategori, poin
- createdBy, timestamps

### HasilKuis Table
- idHasil (Primary Key)
- uidSiswa (Foreign Key)
- jumlahSoal, jumlahBenar, nilai
- waktuPengerjaan
- tingkatKesulitanSebelumnya, tingkatKesulitanSekarang
- hasilFuzzy, kategori
- isSynced (for offline-first)

## 🔄 State Management

The application uses **MVVM Pattern** with **StateFlow** for reactive updates:

### Key ViewModels
- **QuizViewModel**: Manages quiz state, answers, submissions
- **MaterialViewModel**: Manages material listing, filtering, search
- **StudentProgressViewModel**: Tracks progress and statistics

## 🧪 Testing

Comprehensive test suite included:

### Unit Tests
- FuzzySugenoManagerTest: 15+ test cases for algorithm validation
- Repository Tests
- ViewModel Tests

### Test Coverage
- ✅ Fuzzy algorithm boundary values
- ✅ Fuzzy algorithm consistency
- ✅ Progressive difficulty
- ✅ Speed influence on difficulty
- ✅ Edge cases and transitions

## 🚀 Build & Run

### Prerequisites
- Android Studio Koala or later
- Android SDK 36+
- Java 11+
- Gradle 9.4+

### Build Steps
```bash
# Clone the project
git clone <repository-url>

# Navigate to project
cd adaftifapp

# Build debug APK
./gradlew assembleDebug

# Run tests
./gradlew test

# Build signed APK
./gradlew assembleRelease
```

### Run in Android Studio
1. Open project in Android Studio
2. Sync Gradle files
3. Run on emulator or device: `Shift + F10`

## 📋 Dependencies

### Core Libraries
```toml
hilt = "2.48"           # Dependency Injection
room = "2.6.1"          # Database ORM
supabase = "2.2.2"      # Backend (future)
retrofit = "2.11.0"     # HTTP Client
coroutines = "1.8.0"    # Async Programming
compose = "2026.02.01"  # UI Framework
```

Full list in: `gradle/libs.versions.toml`

## 🔐 Security & Privacy

- ✅ Input validation on all forms
- ✅ SQL injection prevention (Room prepared statements)
- ✅ Local database encryption (planned)
- ✅ HTTPS for Supabase communication
- ✅ Secure token storage

## 🌐 Localization

- 🇮🇩 **Indonesian** (Primary)
- 🇬🇧 **English** (Fallback)
- Custom date/time formatting with Indonesian locale

## 📊 Sample Data

The application includes seed data with:
- 6 sample materials
- 10 sample questions across all categories
- Multiple difficulty levels
- Complete teaching aids

Access via: `SampleData.kt`

## 🔄 Offline Support

The application supports offline-first approach:
- ✅ Local database caching
- ✅ Sync flag for unsynced results
- ⏳ (Planned) Automatic sync when online via Supabase

## 🎨 UI/UX Design

- **Material Design 3** compliance
- **Modern Clean Layout**
- Color Scheme: Blue & White
- **Rounded Corners** for modern look
- **Responsive Design** for various screen sizes
- **Dark Mode Support** (planned)

## 📈 Performance

- Lazy loading for large lists
- Image caching strategy
- Database query optimization
- Coroutine scope management
- Memory-efficient data structures

## 🚧 Development Roadmap

### ✅ Phase 1 - COMPLETED
- [x] Project architecture & setup
- [x] Data models & entities
- [x] Database & DAOs
- [x] Repository pattern
- [x] Fuzzy algorithm
- [x] DI configuration
- [x] Navigation structure
- [x] Unit tests for algorithm

### 🔄 Phase 2 - IN PROGRESS
- [ ] Authentication (Supabase)
- [ ] User management
- [ ] Profile screens
- [ ] Settings implementation

### ⏳ Phase 3 - PLANNED
- [ ] Material CRUD operations
- [ ] Question CRUD operations
- [ ] Image/media support
- [ ] Supabase sync

### ⏳ Phase 4 - PLANNED
- [ ] Complete quiz UI
- [ ] Fuzzy algorithm integration
- [ ] Result calculation
- [ ] Difficulty adjustment

### ⏳ Phase 5 - PLANNED
- [ ] Student dashboard
- [ ] Progress tracking UI
- [ ] Statistics visualization
- [ ] Charts & graphs

### ⏳ Phase 6 - PLANNED
- [ ] Teacher dashboard
- [ ] Analytics screens
- [ ] Report generation
- [ ] Bulk operations

### ⏳ Phase 7 - PLANNED
- [ ] Comprehensive testing
- [ ] Performance optimization
- [ ] Security hardening
- [ ] Polish & refinement

### ⏳ Phase 8 - PLANNED
- [ ] Beta testing
- [ ] User feedback integration
- [ ] Play Store preparation
- [ ] Release & support

## 📝 Code Examples

### Using QuizViewModel
```kotlin
val quizViewModel: QuizViewModel = hiltViewModel()

// Start a quiz
quizViewModel.startQuiz(
    kategori = "nasionalisme indonesia",
    tingkatKesulitan = "sedang",
    jumlahSoal = 10
)

// Answer a question
quizViewModel.selectAnswer(questionId = "soal_001", answer = "A")

// Move to next question
quizViewModel.nextQuestion()

// Submit quiz
quizViewModel.submitQuiz()

// Observe results
quizViewModel.resultState.collect { result ->
    println("Score: ${result.nilai}, Next Difficulty: ${result.tingkatKesulitanBerikutnya}")
}
```

### Using Fuzzy Algorithm
```kotlin
val fuzzyManager = FuzzySugenoManager()

val input = FuzzyInput(
    nilai = 85.0,      // Student scored 85%
    waktu = 5.5,       // Answered in 5.5 minutes
    tingkatSebelumnya = 0.5  // Previous difficulty was Medium
)

val output = fuzzyManager.hitungTingkatKesulitan(input)
println("Recommended Difficulty: ${output.tingkatKesulitan}")
println("Fuzzy Output: ${output.hasilFuzzy}")
```

## 🤝 Contributing

Guidelines for contributing:
1. Follow Kotlin Convention
2. Write tests for new features
3. Update documentation
4. Maintain Clean Architecture

## 📞 Support & Feedback

For issues, feedback, or feature requests:
- File an issue on GitHub
- Contact: [Your Contact Info]

## 📄 License

This project is licensed under MIT License - see LICENSE file for details.

## 👨‍💼 Authors & Credits

- **Developer**: [Your Name]
- **Advisor/Researcher**: [Advisor Name]
- **Institution**: [School/University]
- **Fuzzy Logic Consultant**: [If applicable]

## 🎓 Educational Value

This project demonstrates:
- **Android Development**: Jetpack Compose, MVVM, Clean Architecture
- **Algorithm Implementation**: Fuzzy Logic, Membership Functions, Defuzzification
- **Database Design**: Room ORM, relational data modeling
- **State Management**: Coroutines, Flow, StateFlow
- **Software Engineering**: Testing, CI/CD, Documentation

## Version History

- **v1.0.0** (Current) - Initial Release with Phase 1 Complete
  - Foundation & architecture setup
  - Complete data layer
  - Fuzzy algorithm implementation
  - Navigation structure
  - Unit tests

## 📚 References

- Android Jetpack: https://developer.android.com/jetpack
- Fuzzy Logic Theory: [Insert academic resources]
- Kotlin Documentation: https://kotlinlang.org/docs/
- Material Design 3: https://m3.material.io/
- Room Database: https://developer.android.com/training/data-storage/room

---

**Last Updated**: May 8, 2026
**Status**: Active Development 🔧
**Maintenance**: Actively Supported ✅

