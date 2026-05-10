# Smart IPS Learning - Architecture & Design Documentation

## System Architecture Diagram

```
┌─────────────────────────────────────────────────────────────────────┐
│                          ANDROID DEVICE                             │
├─────────────────────────────────────────────────────────────────────┤
│                                                                       │
│  ┌───────────────────────────────────────────────────────────────┐  │
│  │                    PRESENTATION LAYER                        │  │
│  │                (Jetpack Compose + Material 3)                │  │
│  ├───────────────────────────────────────────────────────────────┤  │
│  │                                                               │  │
│  │  MainActivity  ──→  NavHost  ──→  Screens                    │  │
│  │     │                 │            ├─ LoginScreen            │  │
│  │     │                 │            ├─ StudentDashboard       │  │
│  │     │                 │            ├─ TeacherDashboard       │  │
│  │     │                 │            ├─ (More coming...)       │  │
│  │     │                 │            └─ ...                    │  │
│  │     │                 │                                       │  │
│  │     └─→ StateFlow ←─→ ViewModels                             │  │
│  │         (Observable) └─ QuizViewModel                         │  │
│  │                       └─ MaterialViewModel                    │  │
│  │                       └─ StudentProgressViewModel             │  │
│  │                       └─ (More coming...)                     │  │
│  │                                                               │  │
│  └──────────────────────────┬──────────────────────────────────┘  │
│                             │ depends on                            │
│  ┌──────────────────────────▼──────────────────────────────────┐  │
│  │                    DOMAIN LAYER                            │  │
│  │         (Models, Interfaces, Business Logic)               │  │
│  ├──────────────────────────────────────────────────────────┤  │
│  │                                                            │  │
│  │  Models:                                                  │  │
│  │  ├─ User (+ UserRole enum)                               │  │
│  │  ├─ Materi (+ MateriKategori enum)                       │  │
│  │  ├─ Soal (+ JawabanOption enum)                          │  │
│  │  ├─ HasilKuis                                             │  │
│  │  ├─ QuizSession                                           │  │
│  │  └─ FuzzyInput/FuzzyOutput                               │  │
│  │                                                            │  │
│  │  Repositories (Interfaces):                              │  │
│  │  ├─ UserRepository                                        │  │
│  │  ├─ MateriRepository                                      │  │
│  │  ├─ SoalRepository                                        │  │
│  │  └─ HasilKuisRepository                                   │  │
│  │                                                            │  │
│  │  UseCases (Business Logic):                              │  │
│  │  └─ FuzzySugenoManager                                    │  │
│  │     ├─ fuzzifyNilai()                                     │  │
│  │     ├─ fuzzifyWaktu()                                     │  │
│  │     ├─ inferensi() [27 rules]                             │  │
│  │     ├─ defuzzify()                                        │  │
│  │     └─ hitungTingkatKesulitan()                           │  │
│  │                                                            │  │
│  └──────────────────────────┬──────────────────────────────┘  │
│                             │ depends on                        │
│  ┌──────────────────────────▼──────────────────────────────┐  │
│  │                    DATA LAYER                           │  │
│  │    (Repositories, Database, Remote Services)            │  │
│  ├──────────────────────────────────────────────────────┤  │
│  │                                                        │  │
│  │  Repository Implementations:                          │  │
│  │  ├─ UserRepositoryImpl                                │  │
│  │  ├─ MateriRepositoryImpl                              │  │
│  │  ├─ SoalRepositoryImpl                                │  │
│  │  └─ HasilKuisRepositoryImpl                           │  │
│  │        │                                              │  │
│  │        ├→ [Entity Mapping]                            │  │
│  │        │                                              │  │
│  │        └→ Local Database (Room/SQLite)               │  │
│  │               ├─ users table                          │  │
│  │               ├─ materi table                         │  │
│  │               ├─ soal table                           │  │
│  │               └─ hasil_kuis table                     │  │
│  │                                                        │  │
│  │  DAOs (Data Access Objects):                          │  │
│  │  ├─ UserDao                                           │  │
│  │  ├─ MateriDao                                         │  │
│  │  ├─ SoalDao                                           │  │
│  │  └─ HasilKuisDao                                      │  │
│  │                                                        │  │
│  │  [Supabase Integration - Phase 3]                     │  │
│  │  ├─ SupabaseAuthService                              │  │
│  │  ├─ SupabaseDataService                              │  │
│  │  └─ Sync Strategy                                     │  │
│  │                                                        │  │
│  └────────────────────────┬─────────────────────────────┘  │
│                           │                                  │
│  ┌────────────────────────▼─────────────────────────────┐  │
│  │         DEPENDENCY INJECTION (Hilt)                │  │
│  └────────────────────────────────────────────────────┘  │
│                                                             │
└─────────────────────────────────────────────────────────────┘
             │
             │ (Future) Network
             │
             ▼
     ┌─────────────────┐
     │   Supabase      │
     │ ├─ Auth         │
     │ ├─ PostgreSQL   │
     │ ├─ Storage      │
     │ └─ Realtime     │
     └─────────────────┘
```

---

## Data Flow Diagram

### Example: Quiz Submission Flow

```
USER ACTION (Quiz Submit)
        │
        ▼
   QuizScreen
        │
        ▼
QuizViewModel.submitQuiz()
        │
        ├─→ Calculate Score ✓
        │
        ├─→ Calculate Time Duration ✓
        │
        ├─→ Run Fuzzy Algorithm ✓
        │   ├─ fuzzifyNilai(85.0)
        │   ├─ fuzzifyWaktu(5.5)
        │   ├─ Inference (27 rules)
        │   └─ Defuzzification → 0.52 → "sedang"
        │
        ├─→ Create HasilKuis Object ✓
        │
        └─→ Save via Repository
            │
            ▼
        HasilKuisRepositoryImpl
            │
            ├─ Convert Domain → Entity
            │
            └─→ HasilKuisDao.insertHasil()
                │
                ▼
            Room Database
                │
            (SQLite)
                │
                ▼
            hasil_kuis table
                │
                ▼
        DATA PERSISTED ✓
        
        ─────────────────────────
        
        Eventually: Sync to Supabase (Phase 3)
```

---

## Entity Relationship Diagram (ERD)

```
┌─────────────┐         ┌──────────────┐
│   Users     │         │    Materi    │
├─────────────┤         ├──────────────┤
│ uid (PK)    │         │ idMateri(PK) │
│ nama        │         │ judul        │
│ email       │         │ deskripsi    │
│ role        │         │ isiMateri    │
│ kelas       │         │ gambar       │
│ nis         │         │ videoUrl     │
│ createdAt   │         │ kategori     │
└─────────────┘         │ tingkatKes.. │
        │               │ createdBy(FK)│
        │               │ createdAt    │
        │               └──────────────┘
        │                      │
        │                      │
        │                      │
    ┌───┴──────────┐      ┌────┴──────┐
    │              │      │           │
    │         ┌────▼──────▼──┐   ┌────▼──────┐
    │         │    Soal      │   │HasilKuis  │
    │         ├──────────────┤   ├───────────┤
    │         │ idSoal (PK)  │   │idHasil(PK)│
    │         │ pertanyaan   │   │uidSiswa..│
    │         │ opsiA-D      │   │jumlahSoal │
    │         │ jawabanBenar │   │jumlahBenar│
    │         │ tingkatKes.. │   │nilai      │
    │         │ kategori     │   │waktuPeng..│
    │         │ pembahasan   │   │tingkatKes.
    │         │ poin         │   │hasilFuzzy │
    │         │ createdBy(FK)│   │kategori   │
    │         │ createdAt    │   │tanggal    │
    │         └──────────────┘   │isSynced   │
    │                            └───────────┘
    │
    └──── Relationships:
         - Users creates Materi (createdBy)
         - Users creates Soal (createdBy)
         - Users creates HasilKuis (uidSiswa) ◄─── ONE-TO-MANY
         - HasilKuis references Soal (implicit)
```

---

## Fuzzy Logic Algorithm Flow

```
┌─────────────────────────────────────────────────────┐
│  Student Quiz Result                               │
│  ├─ Score: 85%                                    │
│  ├─ Time: 5.5 minutes                             │
│  └─ Previous Difficulty: Sedang (0.5)             │
└────────────────┬────────────────────────────────────┘
                 │
                 ▼
    ┌────────────────────────┐
    │   FUZZIFICATION        │
    └────────────┬───────────┘
                 │
        ┌────────┴─────────┐
        │                  │
        ▼                  ▼
    ┌──────────┐      ┌──────────┐
    │Nilai(85) │      │Waktu(5.5)│
    ├──────────┤      ├──────────┤
    │Rendah: 0 │      │Cepat: 0.3│
    │Sedang:0.8│      │Sedang:0.7│
    │Tinggi: 1 │      │Lama:  0  │
    └──────────┘      └──────────┘
        │                  │
        └────────┬─────────┘
                 │
                 ▼
    ┌────────────────────────────┐
    │   INFERENCE (27 Rules)     │
    │                            │
    │   IF Nilai=Tinggi          │
    │   AND Waktu=Cepat          │
    │   AND Kesulitan=Medium     │
    │   THEN Output=Sulit (0.7)  │
    │                            │
    │   Fire Strength = 0.78     │
    │   Output Value = 0.7       │
    └────────────┬───────────────┘
                 │
                 ▼
    ┌───────────────────────────────────────┐
    │   DEFUZZIFICATION (Weighted Average)  │
    │                                       │
    │   Z = Σ(αi × zi) / Σαi               │
    │                                       │
    │   = (Rule outputs weighted )          │
    │   = 0.58 (Fuzzy output value)         │
    │                                       │
    └────────────┬────────────────────────┘
                 │
                 ▼
    ┌──────────────────────────────────┐
    │   DIFFICULTY DETERMINATION       │
    │                                  │
    │   Output Range: 0.0 - 1.0        │
    │   ├─ 0.0-0.4  → MUDAH (Easy)    │
    │   ├─ 0.41-0.6 → SEDANG (Medium)  │
    │   └─ 0.61-1.0 → SULIT (Hard)     │
    │                                  │
    │   0.58 ∈ [0.41-0.6]              │
    │   → SEDANG ✓                     │
    └────────────┬────────────────────┘
                 │
                 ▼
    ┌──────────────────────────────┐
    │   NEXT DIFFICULTY ASSIGNED   │
    │   Student will get SEDANG    │
    │   level questions next       │
    └──────────────────────────────┘
```

---

## State Management Architecture

```
┌─────────────────────────────────────────────────────┐
│              ViewModel (MVVM)                       │
│  ┌──────────────────────────────────────────────┐  │
│  │  QuizViewModel : ViewModel()                 │  │
│  ├──────────────────────────────────────────────┤  │
│  │                                              │  │
│  │  Mutable State (Private)                    │  │
│  │  ┌────────────────────────────────────────┐ │  │
│  │  │ _quizState: MutableStateFlow<QuizState>│ │  │
│  │  │ _resultState: MutableStateFlow<Result> │ │  │
│  │  └────────────────┬───────────────────────┘ │  │
│  │                   │                          │  │
│  │  Public Flow (Immutable)                   │  │
│  │  ┌────────────────▼───────────────────────┐ │  │
│  │  │ quizState: StateFlow<QuizState>       │ │  │
│  │  │ resultState: StateFlow<Result>        │ │  │
│  │  │      (asStateFlow() conversion)       │ │  │
│  │  └────────────────────────────────────────┘ │  │
│  │                                              │  │
│  │  Methods:                                   │  │
│  │  ├─ startQuiz(...)  ─→ update _quizState   │  │
│  │  ├─ selectAnswer(..) ─→ update answers     │  │
│  │  ├─ submitQuiz()  ─→ calculate + save      │  │
│  │  ├─ nextQuestion() ─→ update index         │  │
│  │  └─ getProgress() ─→ compute progress      │  │
│  │                                              │  │
│  └─────────────────────┬──────────────────────┘  │
│                        │                         │
│                        │ viewModelScope          │
│                        │ (launches coroutines)   │
│                        │                         │
│         ┌──────────────▼──────────────────┐     │
│         │  Repositories                    │     │
│         │  (Access repositories here)     │     │
│         └──────────────┬──────────────────┘     │
│                        │                         │
└────────────────────────┼─────────────────────────┘
                         │
┌────────────────────────▼─────────────────────────┐
│      UI (Compose Screen)                        │
├─────────────────────────────────────────────────┤
│                                                  │
│ Observe State:                                  │
│ ┌──────────────────────────────────────────┐   │
│ │ val state by viewModel.quizState         │   │
│ │     .collectAsState()                    │   │
│ │                                          │   │
│ │ When state changes → Recompose           │   │
│ └──────────────────────────────────────────┘   │
│                                                  │
│ Handle Events:                                  │
│ ┌──────────────────────────────────────────┐   │
│ │ Button(onClick = {                       │   │
│ │     viewModel.selectAnswer(id, answer)   │   │
│ │ })                                       │   │
│ └──────────────────────────────────────────┘   │
│                                                  │
│ Render UI Based on State:                      │
│ ┌──────────────────────────────────────────┐   │
│ │ if (state.isLoading) {                   │   │
│ │     LoadingScreen()                      │   │
│ │ } else if (state.error != null) {        │   │
│ │     ErrorScreen(state.error)             │   │
│ │ } else {                                 │   │
│ │     ContentScreen(state)                 │   │
│ │ }                                        │   │
│ └──────────────────────────────────────────┘   │
│                                                  │
└─────────────────────────────────────────────────┘
```

---

## Navigation Graph

```
Root NavHost
│
├─ Authentication Branch
│  ├─ Splash Screen
│  │  └─ Check auth status
│  │     ├─ Authenticated → StudentDashboard or TeacherDashboard
│  │     └─ Not Authenticated → Login
│  │
│  ├─ Login Screen
│  │  └─ On success → (Role-based navigation)
│  │
│  ├─ Register Screen
│  │  ├─ Role Selection
│  │  │  ├─ If Student → register with Student fields
│  │  │  ├─ If Teacher → register with Teacher fields
│  │  │  └─ On success → Login Screen
│  │  │
│  │  └─ Reset Password
│  │
│  └─ Role Selection Screen
│
├─ Student Branch
│  ├─ StudentDashboard
│  │  ├─ Navigate to → MateriList
│  │  ├─ Navigate to → QuizList
│  │  ├─ Navigate to → Progress
│  │  └─ Navigate to → Profile
│  │
│  ├─ MateriList
│  │  ├─ Select category filter
│  │  └─ Navigate to → MateriDetail
│  │
│  ├─ MateriDetail {idMateri}
│  │  └─ Back to MateriList
│  │
│  ├─ QuizList
│  │  └─ Navigate to → QuizStart
│  │
│  ├─ QuizStart {kategori}
│  │  └─ Navigate to → QuizQuestion
│  │
│  ├─ QuizQuestion {kategori}
│  │  └─ On complete → QuizResult
│  │
│  ├─ QuizResult {idHasil}
│  │  └─ Review and navigate back
│  │
│  ├─ StudentProgress
│  │  └─ View detailed stats
│  │
│  └─ StudentProfile
│     └─ Edit profile, Settings
│
├─ Teacher Branch
│  ├─ TeacherDashboard
│  │  ├─ Navigate to → CreateMateri
│  │  ├─ Navigate to → CreateSoal
│  │  ├─ Navigate to → StudentManagement
│  │  ├─ Navigate to → Analytics
│  │  └─ Navigate to → Profile
│  │
│  ├─ CreateMateri
│  │  ├─ Add new material
│  │  └─ Back to Dashboard
│  │
│  ├─ EditMateri {idMateri}
│  │  └─ Update material
│  │
│  ├─ CreateSoal
│  │  ├─ Add new question
│  │  └─ Back to Dashboard
│  │
│  ├─ EditSoal {idSoal}
│  │  └─ Update question
│  │
│  ├─ StudentManagement
│  │  └─ Navigate to → StudentProgress
│  │
│  ├─ StudentProgress {uidSiswa}
│  │  └─ View student details
│  │
│  ├─ Analytics
│  │  └─ View statistics
│  │
│  └─ TeacherProfile
│     └─ Edit profile, Settings
│
└─ Shared Routes
   ├─ Settings
   ├─ Profile
   └─ Logout
      └─ Back to -> Login Screen
```

---

## Class Interaction Diagram

```
┌──────────────────────────────────────────────────────────┐
│                   MainActivity                           │
│                                                          │
│  ┌────────────────────────────────────────────────────┐ │
│  │ SmartIPSApp() ─ Composable Function               │ │
│  │   └─ rememberNavController()                      │ │
│  │   └─ NavHost(navController, startDestination)    │ │
│  │       ├─ composable(Login) { LoginScreen() }      │ │
│  │       ├─ composable(Student) { ... }              │ │
│  │       └─ composable(Teacher) { ... }              │ │
│  └────────────────────────────────────────────────────┘ │
└──────────────────────────────────────────────────────────┘
                      │
                      │ uses
                      ▼
┌──────────────────────────────────────────────────────────┐
│            Login Screen                                  │
│  ┌─────────────────────────────────────────────────────┐│
│  │ @Composable                                         ││
│  │ fun LoginScreen(navController: NavHostController)  ││
│  │                                                     ││
│  │  val viewModel: AuthViewModel = hiltViewModel()   ││
│  │  val state by viewModel.authState.collectAsState()││
│  │                                                     ││
│  │  Button(onClick = {                                ││
│  │      viewModel.login(email, password)              ││
│  │  })                                                 ││
│  │                                                     ││
│  │  state.isAuthenticated → {                         ││
│  │      navController.navigate(Dashboard)             ││
│  │  }                                                  ││
│  └─────────────────────────────────────────────────────┘│
└──────────────────────────────────────────────────────────┘
                      │
                      │ uses
                      ▼
┌──────────────────────────────────────────────────────────┐
│            AuthViewModel (MVVM)                          │
│  ┌─────────────────────────────────────────────────────┐│
│  │ @HiltViewModel                                      ││
│  │ class AuthViewModel                                 ││
│  │     @Inject constructor(                           ││
│  │         val authRepository: AuthRepository         ││
│  │     )                                               ││
│  │                                                     ││
│  │  fun login(email: String, password: String) {      ││
│  │      viewModelScope.launch {                       ││
│  │          try {                                     ││
│  │              val user = authRepository.login()     ││
│  │              _authState.update { ... }             ││
│  │          } catch (e: Exception) { ... }            ││
│  │      }                                              ││
│  │  }                                                  ││
│  └─────────────────────────────────────────────────────┘│
└──────────────────────────────────────────────────────────┘
                      │
                      │ depends on (injected)
                      ▼
┌──────────────────────────────────────────────────────────┐
│        AuthRepository (Interface)                        │
├──────────────────────────────────────────────────────────┤
│  suspend fun login(email: String, password: String)     │
│  suspend fun signup(user: User, password: String)       │
│  suspend fun logout()                                   │
│  suspend fun getCurrentUser(): User?                    │
└──────────────────────────────────────────────────────────┘
           │
           │ implemented by
           ▼
┌──────────────────────────────────────────────────────────┐
│     AuthRepositoryImpl : AuthRepository                   │
│  ┌─────────────────────────────────────────────────────┐│
│  │ @Inject constructor(                                ││
│  │     val userDao: UserDao,                           ││
│  │     val remoteDataSource: AuthRemoteDataSource      ││
│  │ )                                                   ││
│  │                                                     ││
│  │ override suspend fun login(...) {                   ││
│  │     // Call remote + save to local DB               ││
│  │     val user = remoteDataSource.login(...)          ││
│  │     userDao.insertUser(user.toEntity())             ││
│  │     return user                                     ││
│  │ }                                                   ││
│  └─────────────────────────────────────────────────────┘│
└──────────────────────────────────────────────────────────┘
        │                    │
        │ uses               │ uses
        ▼                    ▼
   ┌────────────┐      ┌────────────────┐
   │  UserDao   │      │ RemoteDataSource
   │(Database)  │      │(Supabase - Ph3) │
   └────────────┘      └────────────────┘
```

---

## Dependency Injection Flow (Hilt)

```
@HiltAndroidApp
class SmartIPSApplication : Application()
    │
    ├─ Initializes Hilt Container
    │
    └─ Provides:
       │
       └─ Modules (DI Configuration)
          │
          ├─ DatabaseModule
          │  ├─ provides SmartIPSDatabase singleton
          │  ├─ provides UserDao
          │  ├─ provides MateriDao
          │  ├─ provides SoalDao
          │  └─ provides HasilKuisDao
          │
          └─ RepositoryModule
             ├─ @Binds UserRepositoryImpl → UserRepository
             ├─ @Binds MateriRepositoryImpl → MateriRepository
             ├─ @Binds SoalRepositoryImpl → SoalRepository
             └─ @Binds HasilKuisRepositoryImpl → HasilKuisRepository

When you request a dependency:

@HiltViewModel
class MyViewModel @Inject constructor(
    val matRepo: MateriRepository     ◄─ Hilt provides MateriRepositoryImpl
) : ViewModel() { ... }              ◄─ (Auto-created with required DAOs)

Flow:
MyViewModel needs MateriRepository
    ↓
Hilt looks for binding
    ↓
Found: @Binds MateriRepositoryImpl : MateriRepository
    ↓
MateriRepositoryImpl needs MateriDao
    ↓
Hilt looks for MateriDao provider
    ↓
Found: DatabaseModule.provideMateriDao(database)
    ↓
That needs SmartIPSDatabase
    ↓
Hilt follows chain until all deps resolved
    ↓
Creates instance and injects it ✓
```

---

## Testing Architecture

```
┌─────────────────────────────────────┐
│       Unit Tests (Local JVM)       │
├─────────────────────────────────────┤
│                                     │
│  FuzzySugenoManagerTest             │
│  ├─ testLowScoreFastTime()          │
│  ├─ testHighScoreFastTime()         │
│  ├─ testProgressiveDifficulty()     │
│  ├─ ... (15+ tests total)           │
│  └─ testConsistency()               │
│                                     │
│  ViewModelTests (Mocking)           │
│  ├─ Mock repositories               │
│  ├─ Test state changes              │
│  └─ Test error handling             │
│                                     │
│  RepositoryTests                    │
│  ├─ Mock DAO                        │
│  └─ Test entity mapping             │
│                                     │
└─────────────────────────────────────┘
           │
           │ ./gradlew test
           │
    ┌──────▼──────┐
    │ Test Runner │
    └───────┬─────┘
            │
            ▼
    ┌─────────────────┐
    │  Test Results   │
    │  ├─ PASSED ✓    │
    │  └─ Coverage %  │
    └─────────────────┘

┌─────────────────────────────────────┐
│       Integration Tests (Android)   │ (Coming Phase 2+)
├─────────────────────────────────────┤
│                                     │
│  Database Integration Tests         │
│  ├─ DAO query tests                 │
│  └─ Single/multiple inserts         │
│                                     │
│  API Integration Tests              │
│  ├─ Supabase auth                   │
│  └─ Data sync                       │
│                                     │
│  E2E Tests                          │
│  ├─ Full quiz flow                  │
│  ├─ Login/signup                    │
│  └─ Data persistence                │
│                                     │
└─────────────────────────────────────┘
           │
           │ ./gradlew connectedAndroidTest
           │
    ┌──────▼──────┐
    │ Emulator/   │
    │ Real Device │
    └───────┬─────┘
            │
            ▼
    ┌─────────────────┐
    │   Results       │
    │   + Crashes?    │
    │   + Performance │
    └─────────────────┘
```

---

This documentation provides a comprehensive view of the system's architecture and design patterns used throughout the Smart IPS Learning application.

---

*Last Updated: May 8, 2026*

