# 🆘 Troubleshooting Guide & FAQ

Panduan lengkap untuk menyelesaikan masalah umum yang mungkin dihadapi.

---

## 📋 Daftar Isi

- [Build Issues](#build-issues)
- [Runtime Errors](#runtime-errors)
- [UI/Layout Issues](#uilayout-issues)
- [Data & Storage Issues](#data--storage-issues)
- [Performance Issues](#performance-issues)
- [FAQ](#faq)

---

## 🔧 Build Issues

### ❌ Gradle Sync Failed

**Error**: `Cannot find symbol` atau `Build failed`

**Solusi**:
```bash
1. Click "File" → "Sync Now"
2. If still fails:
   - Click "Build" → "Clean Project"
   - Click "File" → "Invalidate Caches / Restart"
   - Pilih "Invalidate and Restart"
3. Tunggu Android Studio restart
4. Click "File" → "Sync Now" lagi
```

### ❌ Dependency Resolution Failed

**Error**: `Unresolved reference` atau `Cannot resolve symbol`

**Solusi**:
```bash
# Cara 1: Delete cache
1. Tutup Android Studio
2. Delete folder:
   - .gradle (di home directory)
   - .idea (di project folder)
   - build/ folder
3. Buka Android Studio
4. Sync Gradle

# Cara 2: Update Gradle Wrapper
./gradlew wrapper --gradle-version=8.2
```

### ❌ SDK/JDK Not Found

**Error**: `Android SDK location not found` atau `java.lang.NullPointerException: sdk == null`

**Solusi**:
```
1. File → Project Structure
2. SDK Location:
   - Android SDK Path: /path/to/android-sdk
   - JDK Location: /path/to/jdk (biasanya embedded di Studio)
3. Klik Apply → OK
4. Sync Gradle
```

### ❌ Kotlin Version Mismatch

**Error**: `e: java.lang.ExceptionInInitializerError` atau Kotlin error

**Solusi**:
```gradle
// Pastikan di build.gradle.kts sudah ada:
kotlin {
    jvmTarget = "17"
}

// Di app/build.gradle.kts:
compileOptions {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}
```

---

## 🚨 Runtime Errors

### ❌ App Crashes Immediately

**Error**: App launch tapi langsung crash

**Solusi**:
```
1. Buka Logcat (View → Tool Windows → Logcat)
2. Filter: Level = Error
3. Lihat error message
4. Scroll ke atas untuk lihat root cause
5. Common causes:
   - Missing activity di AndroidManifest.xml
   - Permission denied
   - NullPointerException
```

### ❌ NullPointerException pada Fragment

**Error**: `java.lang.NullPointerException`

**Solusi**:
```kotlin
// JANGAN:
val binding = binding.root.findViewById<...>(R.id.some_view)

// GUNAKAN:
private var _binding: FragmentHomeBinding? = null
private val binding get() = _binding!!

override fun onCreateView(...): View {
    _binding = FragmentHomeBinding.inflate(...)
    return binding.root
}

override fun onDestroyView() {
    _binding = null  // PENTING!
    super.onDestroyView()
}
```

### ❌ ClassNotFoundException

**Error**: `ClassNotFoundException: com.banyumas.tourism.ui.splash.SplashActivity`

**Solusi**:
```xml
<!-- Pastikan di AndroidManifest.xml ada: -->
<activity
    android:name=".ui.splash.SplashActivity"
    android:exported="true">
    <intent-filter>
        <action android:name="android.intent.action.MAIN" />
        <category android:name="android.intent.category.LAUNCHER" />
    </intent-filter>
</activity>
```

### ❌ IllegalStateException pada Adapter

**Error**: `IllegalStateException: Cannot add task, addTask() not allowed to execute at this time`

**Solusi**:
```kotlin
// Gunakan commitNow() atau executePending()
supportFragmentManager.beginTransaction()
    .replace(R.id.container, fragment)
    .commitNow()  // Immediate execution

// ATAU gunakan handler
Handler(Looper.getMainLooper()).post {
    adapter.notifyDataSetChanged()
}
```

---

## 🎨 UI/Layout Issues

### ❌ Fragment Not Displaying

**Problem**: Fragment tidak muncul di layar

**Solusi**:
```kotlin
// 1. Pastikan container ViewGroup ada di activity layout
<FrameLayout
    android:id="@+id/fragment_container"
    android:layout_width="match_parent"
    android:layout_height="match_parent" />

// 2. Pastikan transaction benar
supportFragmentManager.beginTransaction()
    .replace(R.id.fragment_container, fragment)  // ID harus benar
    .commit()

// 3. Debug: Log berapa fragment di stack
Log.d("Fragment", "Count: ${supportFragmentManager.backStackEntryCount}")
```

### ❌ RecyclerView Tidak Scrolling

**Problem**: RecyclerView shows tapi tidak bisa scroll

**Solusi**:
```xml
<!-- Jangan gunakan ScrollView untuk RecyclerView -->
<LinearLayout>
    <!-- ❌ JANGAN -->
    <ScrollView>
        <RecyclerView />
    </ScrollView>
    
    <!-- ✅ GUNAKAN -->
    <RecyclerView
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        app:layoutManager="androidx.recyclerview.widget.LinearLayoutManager" />
</LinearLayout>
```

### ❌ Images Not Loading (Glide)

**Problem**: Image placeholder terus muncul

**Solusi**:
```kotlin
// 1. Pastikan URL valid
val url = "https://..."  // harus HTTPS
Log.d("Image", "Loading: $url")

// 2. Gunakan ImageLoader utility
ImageLoader.loadImage(imageView, url)

// 3. Check permissions
<uses-permission android:name="android.permission.INTERNET" />

// 4. Enable HTTPS traffic
<!-- Di res/xml/network_security_config.xml -->
<domain-config cleartextTrafficPermitted="false">
    <domain includeSubdomains="true">example.com</domain>
</domain-config>
```

### ❌ Bottom Navigation Not Working

**Problem**: Bottom nav tidak bisa switch fragment

**Solusi**:
```kotlin
binding.bottomNav.setOnItemSelectedListener { menuItem ->
    when (menuItem.itemId) {
        R.id.nav_home -> {
            loadFragment(homeFragment)
            true  // PENTING: return true
        }
        else -> false
    }
}
```

---

## 💾 Data & Storage Issues

### ❌ Login Tidak Persisted

**Problem**: Logout terus di-redirect ke Login

**Solusi**:
```kotlin
// 1. Check SessionManager menggunakan DataStore
val isLoggedInFlow: Flow<Boolean> = context.dataStore.data.map {
    it[IS_LOGGED_IN] ?: false
}

// 2. Check di SplashActivity
viewModel.isLoggedIn.observe(this) { isLoggedIn ->
    val intent = if (isLoggedIn) {
        Intent(this, MainActivity::class.java)
    } else {
        Intent(this, LoginActivity::class.java)
    }
    startActivity(intent)
    finish()
}

// 3. Clear app data untuk reset
Settings → Apps → Banyumas Tourism → Storage → Clear Data
```

### ❌ Favorite Tidak Tersimpan

**Problem**: Tambah favorite tapi hilang saat app di-close

**Solusi**:
```kotlin
// DataStore seharusnya persist otomatis
// Check apakah code benar:

// Di SessionManager:
suspend fun addFavorite(wisataId: Int) {
    context.dataStore.edit { preferences ->
        val currentIds = preferences[FAVORITE_WISATA_IDS]
            ?.split(",")
            ?.mapNotNull { it.toIntOrNull() }
            ?.toMutableList() ?: mutableListOf()
        
        if (!currentIds.contains(wisataId)) {
            currentIds.add(wisataId)
            preferences[FAVORITE_WISATA_IDS] = currentIds.joinToString(",")
        }
    }
}

// Jika tetap tidak persist:
// 1. Check permissions di AndroidManifest.xml
// 2. Pastikan datastore bukan di read-only folder
```

### ❌ DataStore File Not Found

**Error**: `java.io.FileNotFoundException: preferences`

**Solusi**:
```kotlin
// Pastikan DataStore initialized dengan benar
private val Context.dataStore by preferencesDataStore(
    name = "banyumas_tourism_prefs"
)

// Jika error persisten:
// 1. Delete app data
// 2. Uninstall app
// 3. Clear Android Studio cache
// 4. Rebuild dan re-install
```

---

## ⚡ Performance Issues

### ❌ App Lag/Jank

**Problem**: UI terasa lambat, stutter saat scroll

**Solusi**:
```kotlin
// 1. Gunakan ViewHolder dengan proper binding
class ViewHolder(val binding: ItemWisataBinding) : 
    RecyclerView.ViewHolder(binding.root) {
    
    fun bind(item: Wisata) {
        // Set data langsung, jangan inflate lagi
        binding.apply {
            textName.text = item.name
            textPrice.text = item.price
        }
    }
}

// 2. Jangan load image di onBindViewHolder
// Gunakan Glide yang sudah optimized

// 3. Batasi dataset untuk testing
val items = repository.getAllWisata().take(50)

// 4. Use DiffUtil untuk efficient updates
submitList(newList)  // Automatically calculates diff
```

### ❌ Memory Leak

**Problem**: App RAM terus naik, eventual crash

**Solusi**:
```kotlin
// 1. Cleanup di onDestroy
override fun onDestroyView() {
    binding = null  // Release reference
    super.onDestroyView()
}

// 2. Cancel coroutines
viewModelScope.launch {
    // Otomatis di-cancel saat ViewModel cleared
}

// 3. Remove listeners
binding.someView.setOnClickListener(null)

// 4. Check dengan Android Profiler
Run → Profile → Memory Profiler
```

### ❌ Slow Network (Image Loading)

**Problem**: Gambar loading sangat lama

**Solusi**:
```kotlin
// 1. Gunakan smaller size
ImageLoader.loadImageWithSize(
    imageView, 
    url,
    width = 300,  // Jangan terlalu besar
    height = 300
)

// 2. Skip cache untuk fast loading
Glide.with(context)
    .load(url)
    .skipMemoryCache(false)  // Use memory cache
    .diskCacheStrategy(DiskCacheStrategy.ALL)
    .into(imageView)

// 3. Load thumbnail dulu
Glide.with(context)
    .load(thumbUrl)
    .thumbnail(0.1f)  // Load 10% size first
    .into(imageView)
```

---

## ❓ FAQ

### Q: Bagaimana cara mengganti login credentials?

**A:**
```kotlin
// Di LoginViewModel:
if (currentEmail == "admin@gmail.com" && currentPassword == "123456") {
    // Ubah credentials di sini
    // atau tambah validasi lebih complex
}
```

### Q: Bisakah menambah wisata baru?

**A:**
```kotlin
// Di WisataRepository.kt:
private val dummyWisata = listOf(
    Wisata(...),
    Wisata(...),
    // Tambah Wisata(...) baru di sini
)
```

### Q: Bagaimana cara integrate backend?

**A:** Lihat file `BACKEND_INTEGRATION.md`

### Q: Bisakah menambah lebih banyak tab di bottom nav?

**A:**
```xml
<!-- Di menu_bottom_navigation.xml -->
<item
    android:id="@+id/nav_new_tab"
    android:icon="@drawable/ic_new"
    android:title="New Tab" />

<!-- Di MainActivity -->
R.id.nav_new_tab -> {
    loadFragment(newFragment)
    true
}
```

### Q: Bagaimana cara membuat dark mode?

**A:**
```xml
<!-- Buat res/values-night/colors.xml -->
<color name="primary_green">#1A472A</color>
<color name="white">#1E1E1E</color>
<!-- Android otomatis pilih sesuai system theme -->
```

### Q: Apakah bisa offline tanpa internet?

**A:** Ya! App 100% offline karena semua data sudah di-embed sebagai dummy data.

### Q: Bagaimana cara release APK?

**A:**
```
1. Build → Build Bundle(s) / APK(s) → Build APK(s)
2. Tunggu build selesai
3. APK akan di: app/build/outputs/apk/debug/
4. Untuk release, gunakan:
   Build → Build Bundle(s) / APK(s) → Build App Bundle(s)
```

### Q: Bisakah menambah splash screen duration?

**A:**
```kotlin
// Di SplashActivity
lifecycleScope.launch {
    delay(5000)  // 5 detik (ganti dari 2000)
    // Navigate...
}
```

### Q: Bagaimana cara custom theme colors?

**A:**
```xml
<!-- Di values/colors.xml -->
<color name="primary_green">#YOUR_HEX_COLOR</color>
<color name="secondary_orange">#YOUR_HEX_COLOR</color>
<!-- Semua component otomatis update -->
```

### Q: Apakah ada notification system?

**A:** Belum. Untuk menambahkan:
1. Integrase Firebase Cloud Messaging
2. Setup notification channels
3. Handle push notifications di service

### Q: Bagaimana cara test app sebelum release?

**A:**
```
1. Test di emulator (minimal API 21)
2. Test di physical device
3. Test semua features:
   - Login/Register
   - Search & Filter
   - Add/Remove Favorites
   - Logout
4. Check performa dengan Profiler
```

---

## 📞 Getting More Help

1. **Check Logcat** - Buka View → Tool Windows → Logcat
2. **Android Docs** - https://developer.android.com
3. **Stack Overflow** - Tag: android, kotlin, mvvm
4. **GitHub Issues** - Cek issue tracker projects sejenis

---

## 🎯 Common Fixes Checklist

- [ ] Clean & rebuild project
- [ ] Check AndroidManifest.xml
- [ ] Verify all imports
- [ ] Check for typos di class names
- [ ] Verify layout file IDs match code
- [ ] Check permissions (if needed)
- [ ] Clear app data
- [ ] Restart Android Studio
- [ ] Update Android Studio
- [ ] Check internet connection (if loading from web)

---

**Version**: 1.0.0  
**Last Updated**: May 2026
