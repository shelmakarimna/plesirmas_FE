# 🏔️ Banyumas Tourism App

Modern Android Tourism Application for Banyumas built with Kotlin + XML, featuring offline-first architecture, MVVM pattern, and Material Design 3.

## 📱 Screenshots

- **Splash Screen** - Animated intro with session check
- **Login/Register** - Local authentication with DataStore
- **Home** - Featured promos, categories, and tourism list
- **Detail** - Comprehensive wisata information with images
- **Favorite** - Saved attractions management
- **Explore** - Browse by categories
- **Profile** - User info and logout

---

## 🚀 Features

### ✅ Core Features
- ✔ **Splash Screen** with automatic navigation
- ✔ **Authentication System** (dummy: admin@gmail.com / 123456)
- ✔ **Local Session Management** using DataStore
- ✔ **Favorite/Wishlist System** with persistent storage
- ✔ **Search & Filter** by categories and keywords
- ✔ **15 Banyumas Tourism Destinations** with detailed information
- ✔ **ViewPager2 Promo Slider** with smooth transitions
- ✔ **Horizontal Category Carousel**
- ✔ **Responsive RecyclerView Lists**
- ✔ **Bottom Navigation** with 4 main sections
- ✔ **Material Design 3** with custom colors and shapes
- ✔ **Image Loading** using Glide

### 🏗️ Architecture
- **MVVM Pattern** - ViewModel + LiveData + Repository
- **Clean Architecture** - Separated concerns with layers
- **Dependency Injection** - ViewModelFactory
- **Reactive Programming** - LiveData + Flow (DataStore)

### 📦 Technologies Used
- **Kotlin 1.9.20** - Latest stable syntax
- **AndroidX** - Modern framework components
- **Material Components** - Material Design 3 UI
- **ViewBinding** - Type-safe view access
- **DataStore** - Encrypted session storage
- **Glide** - Image loading & caching
- **LiveData** - Reactive data binding
- **Navigation Component** - Fragment management
- **Coroutines** - Async operations

---

## 📂 Project Structure

```
app/src/main/
├── java/com/banyumas/tourism/
│   ├── adapter/
│   │   └── Adapters.kt              # WisataAdapter, CategoryAdapter, PromoAdapter, FavoriteAdapter
│   ├── datastore/
│   │   └── SessionManager.kt        # DataStore + Login/Favorite management
│   ├── model/
│   │   └── Models.kt                # Wisata, Category, Promo, User data classes
│   ├── repository/
│   │   └── WisataRepository.kt      # Dummy data source (15 attractions)
│   ├── ui/
│   │   ├── splash/
│   │   │   └── SplashActivity.kt    # Intro with session check
│   │   ├── login/
│   │   │   └── LoginActivity.kt     # Email + password form
│   │   ├── register/
│   │   │   └── RegisterActivity.kt  # Sign up form
│   │   ├── main/
│   │   │   └── MainActivity.kt      # Container with bottom nav
│   │   ├── home/
│   │   │   └── HomeFragment.kt      # Promo + Categories + List
│   │   ├── favorite/
│   │   │   └── FavoriteFragment.kt  # Saved attractions
│   │   ├── explore/
│   │   │   └── ExploreFragment.kt   # Category browser
│   │   ├── profile/
│   │   │   └── ProfileFragment.kt   # User info + logout
│   │   └── detail/
│   │       └── DetailActivity.kt    # Full wisata details
│   └── viewmodel/
│       └── ViewModels.kt            # All ViewModels + Factory
│
└── res/
    ├── layout/
    │   ├── activity_*.xml           # Activity layouts
    │   ├── fragment_*.xml           # Fragment layouts
    │   └── item_*.xml               # RecyclerView item layouts
    ├── drawable/
    │   ├── ic_*.xml                 # Vector icons
    │   └── *_background.xml         # Shape drawables
    ├── menu/
    │   └── menu_bottom_navigation.xml
    ├── values/
    │   ├── colors.xml               # Material 3 palette
    │   ├── themes.xml               # Theme configuration
    │   └── strings.xml              # All text strings
    └── mipmap/
        └── ic_launcher*             # App icons
```

---

## 🔐 Dummy Login Credentials

```
Email:    admin@gmail.com
Password: 123456
```

---

## 🗂️ Banyumas Attractions Data

15 pre-loaded destinations:

1. **Baturraden** - Mountain resort with pine forest
2. **Curug Jenggala** - Hidden waterfall (30m)
3. **Curug Cipendok** - Tiered waterfall (92m)
4. **Curug Gomblang** - Waterfall with cave
5. **Curug Bayan** - Scenic cliff waterfall
6. **Telaga Sunyi** - Mountain lake
7. **Pancuran Pitu** - Seven-tiered waterfall
8. **Hutan Pinus Limpakuwus** - Pine forest trek
9. **Bukit Pangonan** - Sunset viewpoint
10. **The Village Purwokerto** - Family theme park
11. **Small World Purwokerto** - Miniature landmarks
12. **Menara Pandang Teratai** - Lotus lake tower
13. **Museum Jenderal Soedirman** - Historical museum
14. **Desa Wisata Ketenger** - Traditional village
15. **Taman Andhang Pangrenan** - Theme park

---

## 🎨 Design System (Material Design 3)

### Colors
- **Primary** - `#2D6A4F` (Nature Green)
- **Secondary** - `#FF8C42` (Warm Orange)
- **Background** - `#F8F9FA` (Light Gray)
- **Surface** - `#FFFFFF` (White)

### Shapes
- **Cards** - 16dp rounded corners
- **Buttons** - 12dp rounded corners
- **Icons** - Vector-based (24x24dp)

### Typography
- **Heading Large** - 28sp, Bold, Poppins
- **Heading Medium** - 24sp, SemiBold, Poppins
- **Body Large** - 16sp, Regular, Poppins
- **Body Medium** - 14sp, Regular, Poppins

---

## 📦 Dependencies

```kotlin
// Core Android
androidx.core:core-ktx:1.12.0
androidx.appcompat:appcompat:1.6.1
com.google.android.material:material:1.11.0
androidx.constraintlayout:constraintlayout:2.1.4

// Lifecycle & ViewModel
androidx.lifecycle:lifecycle-viewmodel-ktx:2.7.0
androidx.lifecycle:lifecycle-livedata-ktx:2.7.0

// Navigation
androidx.navigation:navigation-fragment-ktx:2.7.6
androidx.navigation:navigation-ui-ktx:2.7.6

// ViewPager2
androidx.viewpager2:viewpager2:1.0.0

// RecyclerView
androidx.recyclerview:recyclerview:1.3.2

// Image Loading
com.github.bumptech.glide:glide:4.16.0

// DataStore
androidx.datastore:datastore-preferences:1.0.0

// Shimmer Loading
com.facebook.shimmer:shimmer:0.5.0
```

---

## ⚙️ Android Configuration

```gradle
compileSdk = 36
targetSdk = 36
minSdk = 21 (Android 5.0+)
buildToolsVersion = "36.0.0"
```

---

## 🔄 Data Flow (MVVM)

```
UI Layer (Fragment/Activity)
    ↓
ViewModel (Business Logic)
    ↓
LiveData (Reactive Updates)
    ↓
Repository (Data Source)
    ↓
Local Data (WisataRepository, DataStore)
```

### Example: Home Screen
```
HomeFragment
    ↓
viewModel.allWisata.observe()
    ↓
HomeViewModel.getAllWisata()
    ↓
WisataRepository.getAllWisata()
    ↓
Returns List<Wisata> (15 items)
```

---

## 🔐 Session Management

### Login Flow
1. User enters email + password
2. LoginViewModel validates (dummy: admin@gmail.com / 123456)
3. SessionManager saves to DataStore
4. App navigates to MainActivity

### Logout Flow
1. User taps "Keluar" button
2. ProfileViewModel triggers logout dialog
3. SessionManager clears DataStore
4. App returns to LoginActivity

### Favorite System
- Stored as comma-separated IDs in DataStore
- Only accessible to logged-in users
- Persists across app restarts

---

## 🚀 Getting Started

### Prerequisites
- Android Studio 2023.1+
- JDK 17+
- Android SDK 36 or higher
- Kotlin Plugin 1.9.20+

### Setup

1. **Clone/Extract Project**
   ```bash
   cd banyumas_tourism_app
   ```

2. **Open in Android Studio**
   - File → Open → Select project folder

3. **Sync Gradle**
   - Wait for Gradle sync to complete
   - Download dependencies (first time ~2-3 min)

4. **Build & Run**
   ```bash
   ./gradlew build
   ```
   - Connect device or start emulator
   - Click "Run 'app'" or press Shift+F10

### Device Requirements
- Android 5.0 (API 21) or higher
- Minimum 2GB RAM
- No special permissions needed (offline app)

---

## 🎯 How to Use

### Login Page
1. Email: `admin@gmail.com`
2. Password: `123456`
3. Click "Masuk"
4. (Optional) Switch to Register tab

### Home Tab
- View promo slider (swipe left/right)
- Tap categories to filter
- Search using the search bar
- Tap any wisata card to see details

### Detail Page
- View full wisata information
- Swipe image for gallery
- Tap ❤️ to save to favorites
- Check facilities and location

### Favorite Tab
- See all saved attractions
- Swipe to remove from favorites
- Tap to view details

### Explore Tab
- Browse by categories
- Grid view of all categories
- Filtered results below

### Profile Tab
- View user information
- Edit profile (UI only)
- Settings (UI only)
- Logout (clears session)

---

## 🔧 Customization

### Add New Wisata
Edit `WisataRepository.kt`:
```kotlin
Wisata(
    id = 16,
    name = "New Attraction",
    category = "Hutan",
    description = "...",
    longDescription = "...",
    location = "...",
    ticketPrice = 50000,
    rating = 4.5f,
    reviewCount = 320,
    imageUrl = "https://...",
    galleryImages = listOf(...),
    facilities = listOf("Toilet", "Parkir"),
    latitude = -7.0,
    longitude = 109.2
)
```

### Change Colors
Edit `values/colors.xml`:
```xml
<color name="primary_green">#2D6A4F</color>
<color name="secondary_orange">#FF8C42</color>
```

### Change Theme
Edit `values/themes.xml` to customize Material 3 theme

---

## 📱 Screen Specifications

| Screen | Type | Purpose |
|--------|------|---------|
| Splash | Activity | App intro (2 sec) + Session check |
| Login | Activity | Email/password authentication |
| Register | Activity | New account creation |
| Home | Fragment | Featured promos + categories + list |
| Favorite | Fragment | Saved attractions |
| Explore | Fragment | Category browser |
| Profile | Fragment | User info + settings |
| Detail | Activity | Full wisata details |

---

## 🔮 Future Enhancements

- [ ] Real backend integration (Laravel/Node)
- [ ] Firebase authentication
- [ ] Google Maps integration
- [ ] Image gallery with zoom
- [ ] User reviews & ratings
- [ ] Booking system
- [ ] Push notifications
- [ ] Dark mode
- [ ] Multi-language support
- [ ] Cloud image storage

---

## 📄 License

This project is open-source for educational purposes.

---

## 👨‍💻 Developer Notes

### Important Files
- **Models**: `model/Models.kt` - Update data structures
- **Repository**: `repository/WisataRepository.kt` - Add/edit attractions
- **ViewModels**: `viewmodel/ViewModels.kt` - Business logic
- **SessionManager**: `datastore/SessionManager.kt` - Auth & favorites

### Testing Dummy Credentials
- Email: `admin@gmail.com`
- Password: `123456`
- Any other email/password will fail

### Common Issues

**Glide images not loading:**
- Images use placeholder URLs (placeholder.com)
- Replace with real image URLs in production

**DataStore not persisting:**
- Ensure app isn't force-closed
- Clear app data to reset session

**ViewBinding import errors:**
- Run "Build → Clean Project"
- Invalidate caches and restart Android Studio

---

## 📞 Support

For questions or issues:
1. Check the Architecture section
2. Review the code comments
3. Verify all dependencies are installed

---

## ✨ Credits

- Designed with Material Design 3 principles
- Uses Glide for efficient image loading
- DataStore for secure local storage
- MVVM architecture for clean code

**Version**: 1.0.0 (Release)  
**Last Updated**: May 2026  
**Target Android**: API 36 (Latest Stable)
