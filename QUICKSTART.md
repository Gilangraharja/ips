# Quick Start Guide - Smart IPS Learning

## For Developers Joining the Project

Welcome to Smart IPS Learning! This guide will help you get started quickly.

---

## 🚀 Setup (First Time)

### Prerequisites
- Android Studio Koala or later
- JDK 11+
- Android SDK 36+
- Git

### Steps

1. **Clone Repository**
   ```bash
   git clone <repository-url>
   cd adaftifapp
   ```

2. **Open in Android Studio**
   - Open Android Studio
   - Select "Open an Existing Project"
   - Navigate to the cloned folder
   - Click "Open"

3. **Sync Gradle**
   - Android Studio will prompt to sync Gradle files
   - Click "Sync Now"
   - Wait for dependencies to download

4. **Build & Run**
   ```bash
   # Terminal in Android Studio
   ./gradlew assembleDebug
   
   # Or Use Android Studio
   # Click Run → Run 'app'
   ```

5. **Run Tests**
   ```bash
   ./gradlew test
   ```

---

## 📁 Project Structure Quick Reference

```
data/         → Database, entities, repositories
domain/       → Models, interfaces, business logic
di/           → Dependency injection configuration
ui/           → Screens, ViewModels, theme
utils/        → Helper functions and extensions
```

---

## 🔑 Key Files to Know

### Must Read First
1. `README.md` - Project overview
2. `PROJECT_SUMMARY.md` - Current status
3. `PHASE1_IMPLEMENTATION.md` - What's done
4. `PHASE2_PLAN.md` - What's next

### Core Architecture
- `MainActivity.kt` - App entry point
- `SmartIPSApplication.kt` - Application class with Hilt
- `di/DatabaseModule.kt` - Database setup
- `di/RepositoryModule.kt` - Repository injection

### Database
- `data/local/SmartIPSDatabase.kt` - Database definition
- `data/local/entities/` - Data models
- `data/local/dao/` - Query definitions

### Business Logic
- `domain/usecases/FuzzySugenoManager.kt` - The intelligence!
- `domain/models/Fuzzy.kt` - Algorithm data types

### Navigation
- `ui/navigation/NavScreen.kt` - All routes defined here
- `MainActivity.kt` - NavHost setup

---

## 🏗️ Architecture Overview

```
┌─────────────────────────────────────┐
│     Presentation Layer (UI)         │
│  (Screens, ViewModels, Theme)       │
└──────────────┬──────────────────────┘
               │
┌──────────────▼──────────────────────┐
│       Domain Layer (Logic)          │
│  (Models, Repositories, UseCases)   │
└──────────────┬──────────────────────┘
               │
┌──────────────▼──────────────────────┐
│       Data Layer (Storage)          │
│  (Database, Remote, Repositories)   │
└─────────────────────────────────────┘
```

**Key Principle**: Data flows DOWN, not UP!
- UI never directly accesses database
- Use repositories and use cases
- ViewModels manage state

---

## 🛠️ Development Workflow

### Adding a New Feature

1. **Define Models** (domain/models)
   ```kotlin
   data class MyModel(val id: String, val name: String)
   ```

2. **Create Database Entity** (data/local/entities)
   ```kotlin
   @Entity(tableName = "my_table")
   data class MyEntity(...)
   ```

3. **Create Repository Interface** (domain/repositories)
   ```kotlin
   interface MyRepository { ... }
   ```

4. **Implement Repository** (data/repositories)
   ```kotlin
   class MyRepositoryImpl(...) : MyRepository { ... }
   ```

5. **Create ViewModel** (ui/viewmodels)
   ```kotlin
   @HiltViewModel
   class MyViewModel(...) : ViewModel()
   ```

6. **Create UI Screen** (ui/screens)
   ```kotlin
   @Composable
   fun MyScreen(viewModel: MyViewModel) { ... }
   ```

7. **Add to Navigation** (ui/navigation/NavScreen.kt)
   ```kotlin
   object screen_name : Screen("route")
   ```

8. **Add to NavHost** (MainActivity.kt)
   ```kotlin
   composable(Screen.screen_name.route) {
       MyScreen()
   }
   ```

---

## 🧪 Testing

### Run All Tests
```bash
./gradlew test
```

### Run Specific Test
```bash
./gradlew test --tests FuzzySugenoManagerTest
```

### Add New Test
1. Create file in `app/src/test/java/...`
2. Use JUnit 4
3. Annotate with `@Test`
4. Run and verify

**Example**:
```kotlin
@Test
fun testLoginSuccess() {
    // Arrange
    val viewModel = LoginViewModel(mockRepository)
    
    // Act
    viewModel.login("email@test.com", "password123")
    
    // Assert
    assertEquals(true, viewModel.loginState.isAuthenticated)
}
```

---

## 📚 Database Operations

### Query Data
```kotlin
// In repository
materiRepository.getMateriByKategori("nasionalisme indonesia")
    .collect { materis ->
        // Handle data
    }
```

### Insert Data
```kotlin
// Using DAO directly
userDao.insertUser(userEntity)

// Or through repository
userRepository.insertUser(user)
```

### Update Data
```kotlin
val updated = user.copy(nama = "New Name")
userRepository.updateUser(updated)
```

### Delete Data
```kotlin
userRepository.deleteUser(user)
```

---

## 🎨 UI Development with Compose

### Basic Screen Template
```kotlin
@Composable
fun MyScreen(
    navController: NavHostController,
    viewModel: MyViewModel = hiltViewModel()
) {
    val state by viewModel.myState.collectAsState()
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Your UI here
    }
}
```

### Material Design 3 Components
```kotlin
// Button
Button(onClick = { }) { Text("Click me") }

// TextField
TextField(value = text, onValueChange = { text = it })

// Card
Card(modifier = Modifier.fillMaxWidth()) {
    Column { }
}

// List
LazyColumn {
    items(list) { item ->
        // Item UI
    }
}
```

---

## 🐛 Debugging Tips

### View Logs with Timber
```kotlin
Timber.d("Debug message: $variable")
Timber.e(exception, "Error occurred")
Timber.w("Warning: something")
```

### Database Inspector
- Android Studio → View → Tool Windows → Database Inspector
- Browse local database
- Execute SQL queries
- View table contents

### ViewModel State
- Use Logcat: `adb logcat | grep SmartIPS`
- Add logging in observe branches
- Use breakpoints in IDE

### Network Issues
- Check internet permission in AndroidManifest.xml
- Verify Supabase credentials (Phase 2+)
- Check request/response logs

---

## 🔄 Common Tasks

### Add New Material Category
1. Update `MateriKategori` enum in `domain/models/Materi.kt`
2. Add sample data if needed in `SampleData.kt`
3. Add UI selection in teacher dashboard (Phase 6)

### Modify Fuzzy Algorithm
1. Edit `FuzzySugenoManager.kt`
2. Add new test case in `FuzzySugenoManagerTest.kt`
3. Run tests to verify: `./gradlew test`

### Change Database Schema
1. Update entity class
2. Increment database version
3. Implement Migration (for production)
4. Run: `./gradlew test`

### Add New Screen
1. Create composable function in `ui/screens/`
2. Add route to `NavScreen.kt`
3. Add to `NavHost` in `MainActivity.kt`
4. Create associated ViewModel if needed

---

## ⚠️ Common Mistakes

❌ **Don't**:
- Access database directly from UI
- Make coroutines without using viewModelScope
- Forget to add @Composable to composable functions
- Ignore error messages in Logcat
- Commit sensitive credentials

✅ **Do**:
- Use repositories for data access
- Use ViewModel for state management
- Follow Kotlin conventions
- Check logs when things break
- Use `.gitignore` for secrets

---

## 📞 Getting Help

### Check Documentation First
1. `README.md` - General info
2. `PHASE1_IMPLEMENTATION.md` - Architecture details
3. Code comments - Implementation details
4. Test files - Usage examples

### Look at Similar Code
- Need to implement a DAO? → See `UserDao.kt`
- Need to create a ViewModel? → See `QuizViewModel.kt`
- Need to create a screen? → See `LoginScreen.kt`
- Need to test something? → See `FuzzySugenoManagerTest.kt`

### Common Questions
- **Q: How do I access data?** → Use repositories through ViewModels
- **Q: How do I navigate?** → Use NavHostController.navigate()
- **Q: How do I handle async operations?** → Use coroutines with viewModelScope
- **Q: How do I test the Fuzzy algorithm?** → See `FuzzySugenoManagerTest.kt`

---

## 🚀 Before Committing

Checklist:
- [ ] Code compiles without errors: `./gradlew clean build`
- [ ] Tests pass: `./gradlew test`
- [ ] No sensitive data in code
- [ ] Comments added for complex logic
- [ ] Kotlin conventions followed
- [ ] No unused imports
- [ ] Lint warnings addressed

Command to check:
```bash
./gradlew clean build test lint
```

---

## 📱 Testing on Device

### USB Debugging
```bash
# Enable Developer Options on device:
# Settings → About → Tap Build Number 7 times
# Settings → Developer Options → USB Debugging → Enable

# List connected devices:
adb devices

# Install and run:
./gradlew installDebug
./gradlew runDebug

# View logs:
adb logcat | grep SmartIPS
```

### Android Emulator
- Android Studio → Tools → AVD Manager
- Create virtual device
- Run app on emulator
- Easier than device for early development

---

## 📊 Current Status

**What's Done** ✅
- Data layer (database, entities, DAOs)
- Domain layer (models, repositories)
- Fuzzy Sugeno algorithm
- Navigation setup
- Unit tests
- Basic screens with placeholders

**What's Next** ⏳
- Authentication with Supabase (Phase 2)
- Complete UI screens (Phase 5-6)
- Quiz functionality (Phase 4)
- Dashboard features (Phase 6-7)

---

## 🎯 Development Tips

1. **Start small** - Make small changes, test often
2. **Read existing code** - Understand patterns before adding
3. **Use IDE features** - Autocomplete, refactoring, debugging
4. **Check tests** - Tests show expected behavior
5. **Ask questions** - Better ask than guess wrong
6. **Document changes** - Help future developers

---

## 📚 External Resources

- **Android Development**: https://developer.android.com/
- **Jetpack Compose**: https://developer.android.com/jetpack/compose
- **Hilt DI**: https://dagger.dev/hilt/
- **Room Database**: https://developer.android.com/training/data-storage/room
- **Kotlin Documentation**: https://kotlinlang.org/docs/

---

## 🎓 Final Notes

### Project Philosophy
This project demonstrates:
- Professional Android development
- Clean architecture principles
- Educational technology innovation
- Advanced algorithm implementation

### Your Role
As a developer on this project:
- Maintain code quality
- Follow established patterns
- Document your work
- Help future developers

### Success Metrics
- Code builds without errors
- Tests pass consistently
- Documentation is updated
- Features work as intended

---

**Happy coding! 💻**

For detailed information, please refer to the specific phase documentation files.

---

*Last Updated: May 8, 2026*  
*For questions or issues, check the documentation first!*

