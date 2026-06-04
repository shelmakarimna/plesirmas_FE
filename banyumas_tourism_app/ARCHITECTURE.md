# 🏗️ Architecture & Design Patterns

Dokumentasi lengkap tentang arsitektur dan design patterns yang digunakan dalam aplikasi Banyumas Tourism.

---

## 📐 Architecture Overview

### MVVM (Model-View-ViewModel)

```
┌─────────────────────────────────┐
│   UI Layer (Views)              │
│ Fragments & Activities           │
│ - HomeFragment                   │
│ - DetailActivity                 │
│ - FavoriteFragment               │
│ - ProfileFragment                │
│ - ExploreFragment                │
└──────────────────┬──────────────┘
                   │ (Observes)
                   ↓
┌─────────────────────────────────┐
│   ViewModel Layer               │
│ Business Logic & State Mgmt      │
│ - HomeViewModel                  │
│ - DetailViewModel                │
│ - FavoriteViewModel              │
│ - ProfileViewModel               │
│ - LoginViewModel                 │
│ - RegisterViewModel              │
└──────────────────┬──────────────┘
                   │ (Uses)
                   ↓
┌─────────────────────────────────┐
│   Data Layer                    │
│ Data Access & Storage            │
│ - WisataRepository               │
│ - SessionManager (DataStore)     │
│ - Local Data Sources             │
└─────────────────────────────────┘
```

### Data Flow Example: Load Wisata List

```
HomeFragment
    │
    ├─ viewModel.allWisata.observe()
    │
    ↓
HomeViewModel
    │
    ├─ val allWisata: LiveData<List<Wisata>> = 
    │     MutableLiveData(WisataRepository.getAllWisata())
    │
    ├─ fun search(query: String)
    ├─ fun filterByCategory(category: String)
    │
    ↓
WisataRepository
    │
    ├─ fun getAllWisata(): List<Wisata>
    ├─ fun getWisataById(id: Int): Wisata?
    ├─ fun searchWisata(query: String): List<Wisata>
    ├─ fun getWisataByCategory(category): List<Wisata>
    │
    ↓
Local Data Source
    │
    ├─ dummyWisata (Kotlin List)
    ├─ dummyCategories
    ├─ dummyPromos
    │
    ↓
Return to ViewModel
    │
    ↓
Update LiveData
    │
    ↓
Fragment observes & updates UI
```

---

## 🔄 Lifecycle Management

### Activity/Fragment Lifecycle dengan ViewModel

```kotlin
// Fragment
override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
    super.onViewCreated(view, savedInstanceState)
    
    // 1. Setup UI
    setupUI()
    
    // 2. Setup observers
    observeViewModel()
    
    // 3. Load initial data
    viewModel.loadData()
}

// ViewModel
class HomeViewModel : AndroidViewModel() {
    // 1. Create LiveData
    private val _wisata = MutableLiveData<List<Wisata>>()
    val wisata: LiveData<List<Wisata>> = _wisata
    
    // 2. Load data in coroutine (survives config changes)
    fun loadData() {
        viewModelScope.launch {
            _wisata.value = repository.getAllWisata()
        }
    }
    
    // 3. ViewModel cleared when fragment destroyed
    override fun onCleared() {
        super.onCleared()
        // Cleanup
    }
}
```

---

## 🎯 Design Patterns Used

### 1. **MVVM Pattern**
- **Model**: Data models (`Wisata`, `Category`, `Promo`)
- **View**: UI components (`Fragment`, `Activity`)
- **ViewModel**: State holder (`HomeViewModel`, etc)

### 2. **Repository Pattern**
```kotlin
// Abstracts data source
interface WisataRepository {
    fun getAllWisata(): List<Wisata>
    fun getWisataById(id: Int): Wisata?
}

// Implementation
object WisataRepository : WisataRepository {
    override fun getAllWisata() = dummyWisata
}
```

### 3. **Singleton Pattern**
```kotlin
object WisataRepository { // Singleton
    private val dummyWisata = listOf(...)
}

object SessionManager { // Singleton
    suspend fun login(email: String)
}
```

### 4. **Observer Pattern**
```kotlin
// ViewModel exposes data
val wisata: LiveData<List<Wisata>>

// Fragment observes
viewModel.wisata.observe(viewLifecycleOwner) { wisataList ->
    adapter.submitList(wisataList)
}
```

### 5. **Adapter Pattern**
```kotlin
// Adapters transform data for UI
class WisataAdapter(
    onItemClick: (Wisata) -> Unit
) : ListAdapter<Wisata, WisataViewHolder>()

// Each item bound separately
override fun onBindViewHolder(holder: WisataViewHolder, position: Int) {
    holder.bind(getItem(position))
}
```

### 6. **Factory Pattern**
```kotlin
// Creates ViewModels
class ViewModelFactory : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when (modelClass) {
            HomeViewModel::class.java -> HomeViewModel(app) as T
            DetailViewModel::class.java -> DetailViewModel(app) as T
            // ...
        }
    }
}
```

### 7. **Dependency Injection**
```kotlin
class ViewModelFactory(private val application: Application) {
    // Injects application context
}

val viewModel: HomeViewModel by viewModels {
    ViewModelFactory(requireActivity().application)
}
```

---

## 📦 Package Structure

```
com.banyumas.tourism/
│
├── adapter/
│   └── Adapters.kt                 # All RecyclerView adapters
│       ├── WisataAdapter
│       ├── CategoryAdapter
│       ├── PromoAdapter
│       ├── FavoriteAdapter
│       └── GalleryAdapter
│
├── datastore/
│   └── SessionManager.kt           # Session & Favorites storage
│       ├── login()
│       ├── logout()
│       ├── addFavorite()
│       └── removeFavorite()
│
├── model/
│   └── Models.kt                   # Data classes
│       ├── Wisata
│       ├── Category
│       ├── Promo
│       └── User
│
├── repository/
│   └── WisataRepository.kt         # Data source
│       ├── getAllWisata()
│       ├── getWisataById()
│       ├── searchWisata()
│       └── getAllCategories()
│
├── ui/
│   ├── splash/
│   │   └── SplashActivity.kt       # Entry point
│   │
│   ├── login/
│   │   └── LoginActivity.kt        # Authentication
│   │
│   ├── register/
│   │   └── RegisterActivity.kt     # Sign up
│   │
│   ├── main/
│   │   └── MainActivity.kt         # Container activity
│   │
│   ├── home/
│   │   └── HomeFragment.kt         # Promo + Categories + List
│   │
│   ├── favorite/
│   │   └── FavoriteFragment.kt     # Wishlist
│   │
│   ├── explore/
│   │   └── ExploreFragment.kt      # Category browser
│   │
│   ├── profile/
│   │   └── ProfileFragment.kt      # User profile
│   │
│   └── detail/
│       └── DetailActivity.kt       # Full wisata info
│
├── viewmodel/
│   └── ViewModels.kt               # All ViewModels
│       ├── HomeViewModel
│       ├── DetailViewModel
│       ├── FavoriteViewModel
│       ├── ProfileViewModel
│       ├── LoginViewModel
│       ├── RegisterViewModel
│       ├── SplashViewModel
│       └── ViewModelFactory
│
└── utils/
    ├── Extensions.kt               # Extension functions
    ├── Constants.kt                # App constants
    ├── ErrorHandler.kt             # Error handling
    ├── ImageLoader.kt              # Glide utilities
    └── Logger.kt                   # Logging utility
```

---

## 🔐 Session Management Flow

### Login Flow

```
LoginActivity
    │
    ├─ User enters credentials
    ├─ Click "Masuk" button
    │
    ↓
LoginViewModel
    │
    ├─ Validate (dummy: admin@gmail.com / 123456)
    ├─ If valid:
    │   ├─ sessionManager.login(email, name)
    │   └─ emit loginSuccess = true
    │ Else:
    │   └─ emit loginError
    │
    ↓
SessionManager (DataStore)
    │
    ├─ Save: IS_LOGGED_IN = true
    ├─ Save: USER_EMAIL = email
    ├─ Save: USER_NAME = name
    │
    ↓
LoginActivity observes loginSuccess
    │
    └─ Navigate to MainActivity
```

### Check Session Flow (Splash Screen)

```
SplashActivity (Entry Point)
    │
    ├─ Show splash for 2 seconds
    │
    ↓
SplashViewModel
    │
    ├─ Check: isLoggedInFlow from SessionManager
    │
    ↓
SessionManager (DataStore)
    │
    ├─ Read: IS_LOGGED_IN preference
    │   ├─ If true → return true
    │   └─ If false → return false
    │
    ↓
SplashActivity observes isLoggedIn
    │
    ├─ If true → Navigate to MainActivity
    └─ If false → Navigate to LoginActivity
```

### Favorite System Flow

```
DetailActivity
    │
    ├─ User clicks ❤️ button
    │
    ↓
DetailViewModel.toggleFavorite(wisataId)
    │
    ├─ Check: Is user logged in?
    │   ├─ If no → Show login prompt
    │   ├─ If yes → Proceed
    │
    ├─ Check: Is already favorited?
    │   ├─ If yes → removeFavorite()
    │   └─ If no → addFavorite()
    │
    ↓
SessionManager
    │
    ├─ addFavorite(wisataId):
    │   ├─ Read current favorites list
    │   ├─ Add new ID
    │   └─ Save: "1,2,3,4,5"
    │
    ├─ removeFavorite(wisataId):
    │   ├─ Read current favorites list
    │   ├─ Remove ID
    │   └─ Save: "1,2,4,5"
    │
    ↓
LiveData updated
    │
    └─ UI updates button state
```

---

## 🎨 Fragment Transactions

### Bottom Navigation

```kotlin
// MainActivity
binding.bottomNav.setOnItemSelectedListener { menuItem ->
    when (menuItem.itemId) {
        R.id.nav_home -> {
            loadFragment(homeFragment)
            true
        }
        R.id.nav_favorite -> {
            loadFragment(favoriteFragment)
            true
        }
        R.id.nav_explore -> {
            loadFragment(exploreFragment)
            true
        }
        R.id.nav_profile -> {
            loadFragment(profileFragment)
            true
        }
    }
}

private fun loadFragment(fragment: Fragment) {
    supportFragmentManager.beginTransaction()
        .replace(R.id.fragment_container, fragment)
        .commit()
}
```

---

## 🔄 State Management Best Practices

### LiveData State Pattern

```kotlin
class HomeViewModel : ViewModel() {
    // Private mutable, public immutable
    private val _wisata = MutableLiveData<List<Wisata>>()
    val wisata: LiveData<List<Wisata>> = _wisata
    
    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> = _loading
    
    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error
    
    // Only ViewModel can modify
    fun loadWisata() {
        _loading.value = true
        try {
            _wisata.value = repository.getAllWisata()
            _error.value = null
        } catch (e: Exception) {
            _error.value = e.message
        } finally {
            _loading.value = false
        }
    }
}

// Fragment observes
viewModel.wisata.observe(viewLifecycleOwner) { wisata ->
    adapter.submitList(wisata)
}

viewModel.loading.observe(viewLifecycleOwner) { isLoading ->
    binding.progressBar.visibility = if (isLoading) VISIBLE else GONE
}

viewModel.error.observe(viewLifecycleOwner) { error ->
    error?.let { showSnackbar(it) }
}
```

---

## 🧪 Testing Strategy

### Unit Tests (Repository)

```kotlin
class WisataRepositoryTest {
    @Test
    fun `getAllWisata returns non-empty list`() {
        val result = WisataRepository.getAllWisata()
        assertNotNull(result)
        assertTrue(result.isNotEmpty())
    }
    
    @Test
    fun `getWisataById returns correct item`() {
        val wisata = WisataRepository.getWisataById(1)
        assertNotNull(wisata)
        assertEquals(1, wisata?.id)
    }
}
```

### ViewModel Tests

```kotlin
class HomeViewModelTest : BaseUnitTest() {
    @Before
    fun setup() {
        setupCoroutineDispatchers()
    }
    
    @After
    fun teardown() {
        resetCoroutineDispatchers()
    }
    
    @Test
    fun `search updates searchResults`() {
        val viewModel = HomeViewModel(app)
        viewModel.search("baturraden")
        
        assertTrue(viewModel.searchResults.value?.isNotEmpty() ?: false)
    }
}
```

---

## 🚀 Performance Optimization

### 1. RecyclerView Optimization

```kotlin
// Use DiffUtil for efficient updates
class WisataAdapter : ListAdapter<Wisata, ViewHolder>(DiffCallback()) {
    private class DiffCallback : DiffUtil.ItemCallback<Wisata>() {
        override fun areItemsTheSame(old: Wisata, new: Wisata) = old.id == new.id
        override fun areContentsTheSame(old: Wisata, new: Wisata) = old == new
    }
}

// Submit list efficiently
adapter.submitList(newList)
```

### 2. Image Loading

```kotlin
// Glide handles caching automatically
Glide.with(context)
    .load(url)
    .diskCacheStrategy(DiskCacheStrategy.ALL)
    .into(imageView)
```

### 3. Coroutine Scope

```kotlin
// ViewModel survives config changes
viewModelScope.launch {
    val data = repository.getData()
    _liveData.value = data
}
```

---

## 📚 Further Reading

- [Android Architecture Guide](https://developer.android.com/topic/architecture)
- [MVVM Pattern](https://en.wikipedia.org/wiki/Model%E2%80%93view%E2%80%93viewmodel)
- [LiveData Guide](https://developer.android.com/topic/libraries/architecture/livedata)
- [ViewModel Guide](https://developer.android.com/topic/libraries/architecture/viewmodel)

---

**Version**: 1.0.0  
**Last Updated**: May 2026
