# ✅ Project Setup Checklist & Initialization Guide

Complete guide untuk setup dan configure Banyumas Tourism Android app.

---

## 📋 Pre-Setup Requirements

### System Requirements
- [ ] Windows 10+ / macOS 10.14+ / Linux (Ubuntu 18+)
- [ ] 8GB RAM minimum (16GB recommended)
- [ ] 10GB free disk space
- [ ] Stable internet connection

### Software Requirements
- [ ] Java Development Kit (JDK) 17+
- [ ] Android Studio 2023.1+
- [ ] Git (optional, for version control)
- [ ] Android SDK 36 (installed automatically by Studio)

---

## 🚀 Step-by-Step Setup

### Step 1: Install Android Studio

**Windows/macOS/Linux:**

1. Download dari: https://developer.android.com/studio
2. Run installer dan follow wizard
3. Choose "Custom" setup
4. Select:
   - [ ] Android SDK
   - [ ] Android SDK Platform
   - [ ] Android Virtual Device
   - [ ] Performance settings enabled
5. Finish installation

**Verify Installation:**
```bash
# Cek Java version
java -version
# Output: java version "17.x.x"

# Cek Android SDK
ls $ANDROID_HOME/platforms
# Output: android-33, android-34, android-35, android-36
```

### Step 2: Extract Project Files

1. Download/Extract `banyumas_tourism_app.zip`
2. Choose location (e.g., `~/projects/banyumas_tourism_app`)
3. Ensure path tidak ada space atau special characters

```bash
# Navigate to project
cd ~/projects/banyumas_tourism_app

# Verify structure
ls -la
# Output:
# - app/
# - gradle/
# - build.gradle.kts
# - settings.gradle.kts
# - README.md
```

### Step 3: Open di Android Studio

1. **Launch Android Studio**
2. **Pilih "Open"** (atau File → Open)
3. **Pilih folder `banyumas_tourism_app`**
4. **Wait untuk Gradle sync** (2-5 minutes pertama kali)
5. **Jika ada popup:**
   - "Trust Project?" → Click "Trust"
   - "Install missing SDK?" → Click "Install"
   - "Enable Gradle Sync?" → Click "Sync Now"

**Expected Output di console:**
```
BUILD SUCCESSFUL in 2m 15s
```

### Step 4: Create/Configure Emulator

**Option A: Android Emulator**

1. **Open AVD Manager:**
   - Tools → Device Manager
   - Click "+ Create Virtual Device"

2. **Select Hardware:**
   - Choose: Pixel 4 atau Pixel 6
   - Click "Next"

3. **Select System Image:**
   - API Level: 30, 31, 32, atau 33 (newer = better)
   - Click "Download" jika belum ada
   - Click "Next"

4. **Advanced Settings:**
   - RAM: 2GB minimum
   - Heap: 512MB
   - Storage: 2GB
   - Enable "Keyboard input"
   - Click "Finish"

5. **Start Emulator:**
   - Click green play button
   - Wait untuk boot (1-2 min)
   - Emulator siap ketika ada home screen

**Option B: Physical Device**

1. **Enable Developer Mode:**
   - Settings → About Phone
   - Tap "Build Number" 7x
   - Notification: "Developer Mode Enabled"

2. **Enable USB Debugging:**
   - Settings → Developer Options
   - Toggle "USB Debugging" ON

3. **Connect via USB:**
   - Connect device ke laptop
   - Approve access di device
   - Run: `adb devices`
   - Output: device listed

---

## 🔧 Run Application

### Method 1: Direct Run (Recommended)

1. **Click green "Run" button** (top toolbar)
2. **Select device/emulator**
3. **Click "OK"**
4. **Wait untuk build & install** (1-2 min)
5. **App launches automatically**

### Method 2: Command Line

```bash
# Build APK
./gradlew build

# Install dan run
./gradlew installDebug
adb shell am start -n com.banyumas.tourism/.ui.splash.SplashActivity

# atau dengan Android Studio:
./gradlew runDebug
```

### Method 3: Debug Mode

```bash
# Run dengan debugger
./gradlew assembleDebug

# Launch debugger di Android Studio
Run → Debug 'app'
```

---

## ✅ Post-Setup Verification

### Checklist Sebelum Testing

- [ ] Project open di Android Studio
- [ ] Gradle sync successful (BUILD SUCCESSFUL)
- [ ] No red error squiggles di code
- [ ] Emulator/device running
- [ ] Run button enabled (not grayed out)

### First Launch Test

1. **App opens?**
   - ✅ Splash screen visible

2. **Auto-navigate?**
   - ✅ Goes to Login (if first time)
   - ✅ Goes to Home (if logged before)

3. **Navigation works?**
   - ✅ Bottom nav tabs clickable
   - ✅ Fragments transition smooth

4. **Login works?**
   - ✅ Try: admin@gmail.com / 123456
   - ✅ Error message for wrong credentials
   - ✅ Success → navigate to Home

5. **Home features work?**
   - ✅ Promo slider swipeable
   - ✅ Categories horizontal scroll
   - ✅ List vertical scroll
   - ✅ Search filters results

6. **Detail screen works?**
   - ✅ Click wisata → detail opens
   - ✅ Image loads
   - ✅ Info displays
   - ✅ Favorite button works

---

## 📱 Device Configuration

### Emulator Best Practices

```
- Use API 30+ for better performance
- Allocate 4GB+ RAM
- Enable KVM acceleration (Linux/Windows)
- Keep 5GB+ free disk space
- Close other apps to free up resources
```

### Physical Device Best Practices

```
- Use USB 3.0 for faster transfer
- Keep device unlocked during install
- Disable screen lock temporarily
- Clear device cache: Settings → Storage → Cache
- Use ADB over WiFi for wireless debugging
```

---

## 🧪 Testing Scenarios

### Scenario 1: Fresh Install

```
1. Uninstall app (if exists)
2. Run dari Android Studio
3. Wait untuk splash (2 sec)
4. Expect: Login screen
5. Enter: admin@gmail.com / 123456
6. Expect: Home screen dengan wisata list
```

### Scenario 2: Session Persistence

```
1. Login dengan credentials
2. Click Home tab
3. Close app (back button on launcher)
4. Re-open app
5. Expect: Goes directly to Home (session saved)
6. Go to Profile → Logout
7. Close app
8. Re-open app
9. Expect: Goes to Login (session cleared)
```

### Scenario 3: Favorite Feature

```
1. Login
2. Click wisata card → Detail
3. Click heart button → "Tambah ke Favorit"
4. Go to Favorite tab
5. Expect: Wisata appears in list
6. Click heart again → "Hapus dari Favorit"
7. Confirm wisata removed
8. Close app
9. Re-open
10. Verify: Favorite persisted
```

### Scenario 4: Search & Filter

```
1. On Home tab
2. Search: "curug"
3. Expect: Shows waterfalls
4. Clear search
5. Click "Hutan" category
6. Expect: Shows forests only
7. Click other categories
8. Verify: Results update
```

---

## 🐛 Debugging Guide

### Enable Logging

```kotlin
// Di MainActivity atau Application class
if (BuildConfig.DEBUG) {
    Logger.setDebug(true)
}

// View logs di Logcat
View → Tool Windows → Logcat
Filter: "BanyumasTourism"
```

### Set Breakpoints

```kotlin
// Click di line number untuk set breakpoint
fun loadWisata() {  // ← Click here
    viewModel.search("test")
}

// Run → Debug 'app'
// App pauses at breakpoint
```

### Monitor Performance

```
View → Tool Windows → Profiler
- CPU: Monitor saat scroll
- Memory: Check untuk leaks
- Network: Monitor API calls
- Energy: Monitor battery usage
```

---

## 🔐 Security Best Practices

### Before Release

- [ ] Remove dummy credentials dari code
- [ ] Implement real authentication
- [ ] Enable ProGuard/R8 obfuscation
- [ ] Implement certificate pinning
- [ ] Remove debug logging (BuildConfig.DEBUG)
- [ ] Use HTTPS for all API calls
- [ ] Encrypt sensitive data di DataStore
- [ ] Implement app signing

### Build Release APK

```bash
# Create keystore (if not exists)
keytool -genkey -v -keystore ~/release.keystore \
  -keyalg RSA -keysize 2048 -validity 10000

# Sign APK
./gradlew assembleRelease

# Output:
# app/build/outputs/apk/release/app-release.apk
```

---

## 📊 Project Structure After Setup

```
banyumas_tourism_app/
├── .gradle/                    # Build cache (auto-generated)
├── .idea/                      # IDE config (auto-generated)
├── app/
│   ├── .gradle/               # (auto-generated)
│   ├── build/                 # (auto-generated)
│   ├── src/
│   │   ├── main/
│   │   │   ├── AndroidManifest.xml
│   │   │   ├── java/          # Kotlin code
│   │   │   └── res/           # Resources
│   │   ├── test/              # Unit tests
│   │   └── androidTest/       # Instrumented tests
│   ├── build.gradle.kts
│   └── proguard-rules.pro
├── gradle/                    # Gradle wrapper
├── build.gradle.kts          # Root config
├── settings.gradle.kts       # Project settings
├── README.md
├── QUICKSTART.md
├── ARCHITECTURE.md
├── TROUBLESHOOTING.md
├── BACKEND_INTEGRATION.md
└── .gitignore
```

---

## 🔄 Common Setup Issues

### Issue 1: Gradle Cache Corrupt

**Symptom**: "Execution failed for task"

**Fix**:
```bash
# Clean gradle cache
rm -rf ~/.gradle
cd ~/projects/banyumas_tourism_app
./gradlew clean
./gradlew sync
```

### Issue 2: SDK Not Found

**Symptom**: "Android SDK location not found"

**Fix**:
```
File → Project Structure → SDK Location
- Android SDK Path: /path/to/SDK
- JDK Location: (embedded in Studio)
Click Apply → OK
```

### Issue 3: Emulator Slow

**Symptom**: Emulator takes 5+ min to boot

**Fix**:
- Use lower API level (30-32)
- Increase allocated RAM
- Enable KVM (Linux)/Hypervisor (Windows)
- Use physical device

---

## 📝 Project Configuration

### Customize App Name

```xml
<!-- res/values/strings.xml -->
<string name="app_name">Banyumas Tourism</string>
<!-- Change to your preferred name -->
```

### Customize App Icon

```
1. Right-click app folder
2. New → Image Asset
3. Upload your icon
4. Select all variants
5. Click "Create"
```

### Customize Package Name

```
File → Project Structure
- Build.Variants:
  - appId: "com.yourcompany.newapp"
```

---

## 🎓 Learning Resources

### Essential Reading
- [ ] Android Developer Guide
- [ ] Kotlin Documentation
- [ ] Architecture Patterns (MVVM, Clean Architecture)
- [ ] LiveData & ViewModel Guide

### Practice Projects
1. Modify existing layouts
2. Add new features
3. Integrate backend API
4. Add unit tests

### Online Resources
- Google: https://developer.android.com
- Kotlin: https://kotlinlang.org/docs
- Stack Overflow: Tag [android], [kotlin]
- Medium: Android development blogs

---

## 🚀 Next Steps After Setup

1. **Explore Code**
   - [ ] Read ARCHITECTURE.md
   - [ ] Understand MVVM pattern
   - [ ] Study adapter implementations

2. **Modify App**
   - [ ] Change colors (values/colors.xml)
   - [ ] Add new wisata (repository/WisataRepository.kt)
   - [ ] Customize screens (ui/*/...Fragment.kt)

3. **Add Features**
   - [ ] Map integration
   - [ ] Booking system
   - [ ] User reviews
   - [ ] Sharing functionality

4. **Prepare for Backend**
   - [ ] Read BACKEND_INTEGRATION.md
   - [ ] Prepare API documentation
   - [ ] Setup Retrofit services

5. **Release App**
   - [ ] Create signing key
   - [ ] Build release APK
   - [ ] Setup distribution
   - [ ] Deploy to Google Play Store

---

## 📞 Support

### If Setup Fails

1. Check TROUBLESHOOTING.md
2. Check Logcat for errors
3. Verify all requirements met
4. Search Stack Overflow
5. Check project GitHub issues

---

## ✨ Congratulations!

**Jika sampai di sini tanpa error, setup berhasil! 🎉**

Anda sekarang punya:
- ✅ Complete Android project
- ✅ MVVM architecture
- ✅ 15 tourism attractions
- ✅ Login system
- ✅ Favorite management
- ✅ Modern UI dengan Material Design 3

**Siap untuk:**
- Customize dan modify
- Integrate backend API
- Add new features
- Deploy ke app store

---

**Happy Coding! 🚀**

---

**Version**: 1.0.0  
**Last Updated**: May 2026  
**Maintainer**: Anthropic Claude
