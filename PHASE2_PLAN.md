# Phase 2: Authentication & User Management - Implementation Plan

**Duration**: 2-3 weeks | **Status**: PENDING

## Overview

Phase 2 focuses on implementing complete authentication system with Supabase and establishing user management infrastructure.

## Deliverables

### 1. Authentication Service Integration
- Supabase Authentication Setup
- Email/Password authentication
- Session management
- Token refresh logic
- Error handling & recovery

### 2. Authentication ViewModels
- AuthViewModel with login/signup states
- User session state management
- Error state handling
- Loading states

### 3. Authentication UI Screens
- Login Screen
  - Email input
  - Password input
  - Login button
  - Sign up link
  - Forgot password link
  
- Register/Signup Screen
  - Name input
  - Email input
  - Password input
  - Password confirmation
  - Role selection (Teacher/Student)
  - For students: Class and NIS input

- Role Selection Screen
  - Visual selection between Teacher and Student
  - Role description

- Reset Password Screen
  - Email input
  - Reset button
  - Success message

### 4. User Management
- User profile repository
- User preference storage
- User settings management
- User session persistence

### 5. Navigation Guard
- Role-based navigation routing
- Authentication state checking
- Automatic redirect on logout

## Key Files to Create

```
ui/
├── screens/
│   └── auth/
│       ├── LoginScreen.kt
│       ├── RegisterScreen.kt
│       ├── RoleSelectionScreen.kt
│       └── ResetPasswordScreen.kt
├── viewmodels/
│   ├── AuthViewModel.kt
│   └── UserProfileViewModel.kt

data/
├── remote/
│   ├── services/
│   │   ├── SupabaseAuthService.kt
│   │   └── AuthRemoteDataSource.kt
│   └── repositories/
│       └── AuthRepositoryImpl.kt

domain/
├── repositories/
│   └── AuthRepository.kt
├── models/
│   ├── LoginRequest.kt
│   ├── RegisterRequest.kt
│   └── AuthState.kt
└── usecases/
    ├── LoginUseCase.kt
    ├── SignUpUseCase.kt
    ├── LogoutUseCase.kt
    └── CheckAuthStatusUseCase.kt

di/
├── SupabaseModule.kt
└── AuthModule.kt
```

## Implementation Steps

### Step 1: Supabase Configuration (Week 1, Days 1-2)
- [ ] Create Supabase project
- [ ] Configure authentication settings
- [ ] Set up email verification
- [ ] Configure password reset flow
- [ ] Set up database policies (RLS)
- [ ] Generate API keys & credentials
- [ ] Add credentials to Android app

### Step 2: Remote Data Source (Week 1, Days 2-3)
- [ ] Create SupabaseAuthService wrapper
- [ ] Implement sign up method
- [ ] Implement login method
- [ ] Implement logout method
- [ ] Implement password reset
- [ ] Add error handling

### Step 3: Repository & Domain Layer (Week 1, Days 3-4)
- [ ] Create AuthRepository interface
- [ ] Implement AuthRepositoryImpl with local + remote sync
- [ ] Create use cases (Login, SignUp, Logout, CheckStatus)
- [ ] Add proper error mapping
- [ ] Implement session persistence

### Step 4: Authentication ViewModel (Week 1, Days 4-5)
- [ ] Create AuthViewModel with state management
- [ ] Implement login logic
- [ ] Implement signup logic
- [ ] Implement logout logic
- [ ] Add error state handling
- [ ] Add loading state management

### Step 5: UI Screens (Week 2, Days 1-3)
- [ ] Design LoginScreen with Material Design 3
- [ ] Design RegisterScreen with role selection
- [ ] Design RoleSelectionScreen
- [ ] Design ResetPasswordScreen
- [ ] Add form validation (email, password match)
- [ ] Add error message display
- [ ] Add success feedback

### Step 6: Navigation Integration (Week 2, Days 3-4)
- [ ] Create authentication navigation graph
- [ ] Add home navigation graph (Teacher/Student)
- [ ] Create root NavHost for routing
- [ ] Add session checking logic at startup
- [ ] Handle deep links

### Step 7: Session Management (Week 2, Days 4-5)
- [ ] Implement session persistence (SharedPreferences / DataStore)
- [ ] Auto-login on app restart with valid token
- [ ] Token refresh logic
- [ ] Logout cleanup

### Step 8: Testing & Refinement (Week 3, Days 1-4)
- [ ] Unit tests for AuthViewModel
- [ ] Unit tests for repository
- [ ] Integration tests
- [ ] UI testing
- [ ] Error scenario testing
- [ ] Performance testing

## State Models

### AuthState
```kotlin
data class AuthState(
    val isLoading: Boolean = false,
    val isAuthenticated: Boolean = false,
    val user: User? = null,
    val error: String? = null,
    val errorCode: String? = null
)

data class LoginState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val success: Boolean = false
)

data class RegisterState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val success: Boolean = false,
    val selectedRole: String = "siswa"
)

data class ResetPasswordState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val success: Boolean = false,
    val message: String? = null
)
```

## Form Validation Rules

### Email Validation
- Valid email format
- Not empty
- Max 254 characters

### Password Validation
- Minimum 8 characters
- At least 1 uppercase letter
- At least 1 lowercase letter
- At least 1 number
- At least 1 special character (!@#$%^&*)

### Name Validation
- Not empty
- 2-100 characters
- No special characters except spaces

### Student Input Validation
- Class: Valid class selection
- NIS: 5-10 digits

## Error Handling

### Error Types
```
- INVALID_EMAIL: Email format invalid or already registered
- WEAK_PASSWORD: Password doesn't meet requirements
- USER_NOT_FOUND: Account doesn't exist
- WRONG_PASSWORD: Incorrect password
- USER_ALREADY_EXISTS: Email already registered
- NETWORK_ERROR: No internet connection
- SERVER_ERROR: Server unavailable
- UNKNOWN_ERROR: Unknown error occurred
```

## Security Considerations

1. **Password Storage**
   - Never store passwords locally
   - Use Supabase Auth for password management
   - Implement secure password reset flow

2. **Token Management**
   - Store tokens securely
   - Refresh tokens before expiration
   - Clear tokens on logout

3. **Input Validation**
   - Validate all inputs client-side
   - Server-side validation by Supabase
   - SQL injection prevention

4. **Network Security**
   - HTTPS only
   - Certificate pinning (optional)
   - Request/response encryption

## Testing Plan

### Unit Tests
- AuthViewModel state changes
- Repository method calls
- Use case logic
- Form validation

### Integration Tests
- Supabase authentication flow
- Token refresh mechanism
- Session persistence
- Error handling

### UI Tests
- Screen navigation
- Form input handling
- Error message display
- Loading state display

### End-to-End Tests
- Complete login flow
- Complete signup flow
- Password reset flow
- Session timeout handling

## Performance Optimization

1. **Network Requests**
   - Cache user profile in local database
   - Minimize API calls
   - Batch requests where possible

2. **UI Responsiveness**
   - Async operations with coroutines
   - Proper scope management
   - Cancel ongoing requests on screen destroy

3. **Memory Management**
   - Proper ViewModel scope
   - Cancel observers
   - Clear references

## Dependencies to Add

```toml
androidx-datastore = "1.0.0"  # For token storage
android-crypto = "1.1.0-alpha06"  # For secure storage
```

## Sample Implementation - AuthViewModel

```kotlin
@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {
    
    private val _authState = MutableStateFlow(AuthState())
    val authState: StateFlow<AuthState> = _authState.asStateFlow()
    
    fun login(email: String, password: String) {
        viewModelScope.launch {
            try {
                _authState.update { it.copy(isLoading = true) }
                val user = authRepository.login(email, password)
                _authState.update { 
                    it.copy(
                        isLoading = false,
                        isAuthenticated = true,
                        user = user
                    )
                }
            } catch (e: Exception) {
                _authState.update { 
                    it.copy(
                        isLoading = false,
                        error = e.message ?: "Unknown error"
                    )
                }
            }
        }
    }
    
    fun signup(user: User, password: String) {
        viewModelScope.launch {
            try {
                _authState.update { it.copy(isLoading = true) }
                val newUser = authRepository.signup(user, password)
                _authState.update { 
                    it.copy(
                        isLoading = false,
                        isAuthenticated = true,
                        user = newUser
                    )
                }
            } catch (e: Exception) {
                _authState.update { 
                    it.copy(
                        isLoading = false,
                        error = e.message ?: "Unknown error"
                    )
                }
            }
        }
    }
    
    fun logout() {
        viewModelScope.launch {
            try {
                authRepository.logout()
                _authState.value = AuthState()
            } catch (e: Exception) {
                Timber.e(e, "Logout error")
            }
        }
    }
    
    fun checkAuthStatus() {
        viewModelScope.launch {
            try {
                val user = authRepository.getCurrentUser()
                _authState.update { 
                    it.copy(
                        isAuthenticated = user != null,
                        user = user
                    )
                }
            } catch (e: Exception) {
                Timber.e(e, "Auth status check failed")
            }
        }
    }
}
```

## Success Criteria

- ✅ Users can sign up with email and password
- ✅ Users can login successfully
- ✅ Users can select teacher or student role during signup
- ✅ Session persists across app restarts
- ✅ Users can logout
- ✅ Password reset via email works
- ✅ Form validation prevents invalid input
- ✅ Proper error messages displayed
- ✅ Loading states visible during requests
- ✅ All tests passing

## Known Dependencies

- Phase 1 (Foundation) - ✅ COMPLETE
- All repositories and models must be finalized

## Risk Assessment

| Risk | Impact | Mitigation |
|------|--------|-----------|
| Supabase API changes | High | Monitor deprecations, version lock |
| Token expiration handling | High | Implement refresh logic, test thoroughly |
| Network connectivity | Medium | Implement retry logic, user feedback |
| Password reset email issues | Medium | Test with multiple email providers |
| Session timeout edge cases | Medium | Comprehensive testing |

## Next Phase Dependencies

Phase 3 (Database & Supabase) depends on:
- Supabase project created
- Auth credentials available
- Database schema finalized

---

**Status**: Ready for Implementation
**Estimated Start**: After Phase 1 Completion
**Priority**: High - Core functionality

