# 🔌 Backend Integration Guide

Panduan lengkap untuk mengintegrasikan aplikasi Banyumas Tourism dengan backend API.

## 📋 Daftar Isi
- [Setup Retrofit](#setup-retrofit)
- [API Endpoints](#api-endpoints)
- [Authentication](#authentication)
- [Error Handling](#error-handling)
- [Migration dari Dummy Data](#migration)

---

## 🔧 Setup Retrofit

### 1. Tambah Dependencies

Edit `app/build.gradle.kts`:

```kotlin
dependencies {
    // Retrofit
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")
    implementation("com.squareup.okhttp3:okhttp:4.11.0")
    implementation("com.squareup.okhttp3:logging-interceptor:4.11.0")
    
    // Gson
    implementation("com.google.code.gson:gson:2.10.1")
    
    // Coroutines Adapter
    implementation("com.jakewharton.retrofit:retrofit2-kotlin-coroutines-adapter:0.9.2")
}
```

### 2. Buat Retrofit Instance

File: `api/ApiClient.kt`

```kotlin
package com.banyumas.tourism.api

import com.google.gson.Gson
import com.google.gson.GsonBuilder
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import com.banyumas.tourism.utils.AppConstants
import java.util.concurrent.TimeUnit

object ApiClient {
    private val gson: Gson = GsonBuilder()
        .setDateFormat("yyyy-MM-dd'T'HH:mm:ss")
        .create()

    private val httpClient: OkHttpClient
        get() {
            val builder = OkHttpClient.Builder()

            // Logging interceptor
            val loggingInterceptor = HttpLoggingInterceptor().apply {
                level = HttpLoggingInterceptor.Level.BODY
            }
            builder.addInterceptor(loggingInterceptor)

            // Token interceptor (tambahkan auth token ke header)
            builder.addInterceptor { chain ->
                val request = chain.request().newBuilder()
                    .addHeader("Content-Type", "application/json")
                    // Tambahkan token dari SessionManager di sini
                    .build()
                chain.proceed(request)
            }

            builder.connectTimeout(AppConstants.CONNECTION_TIMEOUT, TimeUnit.SECONDS)
            builder.readTimeout(AppConstants.READ_TIMEOUT, TimeUnit.SECONDS)
            builder.writeTimeout(AppConstants.WRITE_TIMEOUT, TimeUnit.SECONDS)

            return builder.build()
        }

    fun getRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl(AppConstants.BASE_URL)
            .client(httpClient)
            .addConverterFactory(GsonConverterFactory.create(gson))
            .build()
    }

    fun <T> createService(serviceClass: Class<T>): T {
        return getRetrofit().create(serviceClass)
    }
}
```

### 3. Buat API Service Interface

File: `api/ApiService.kt`

```kotlin
package com.banyumas.tourism.api

import com.banyumas.tourism.model.Wisata
import com.banyumas.tourism.model.Category
import com.banyumas.tourism.model.Promo
import retrofit2.http.*

interface ApiService {
    
    // Wisata Endpoints
    @GET("wisata")
    suspend fun getAllWisata(): ApiResponse<List<Wisata>>
    
    @GET("wisata/{id}")
    suspend fun getWisataById(@Path("id") id: Int): ApiResponse<Wisata>
    
    @GET("wisata/category/{category}")
    suspend fun getWisataByCategory(@Path("category") category: String): ApiResponse<List<Wisata>>
    
    @GET("wisata/search")
    suspend fun searchWisata(@Query("q") query: String): ApiResponse<List<Wisata>>
    
    // Category Endpoints
    @GET("category")
    suspend fun getAllCategories(): ApiResponse<List<Category>>
    
    // Promo Endpoints
    @GET("promo")
    suspend fun getAllPromos(): ApiResponse<List<Promo>>
    
    // Authentication
    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): ApiResponse<LoginResponse>
    
    @POST("auth/register")
    suspend fun register(@Body request: RegisterRequest): ApiResponse<User>
    
    @POST("auth/logout")
    suspend fun logout(): ApiResponse<Unit>
    
    // Favorites
    @POST("favorites")
    suspend fun addFavorite(@Body request: FavoriteRequest): ApiResponse<Unit>
    
    @DELETE("favorites/{id}")
    suspend fun removeFavorite(@Path("id") wisataId: Int): ApiResponse<Unit>
    
    @GET("favorites")
    suspend fun getFavorites(): ApiResponse<List<Wisata>>
}

// Request/Response models
data class ApiResponse<T>(
    val status: String,
    val message: String,
    val data: T?
)

data class LoginRequest(
    val email: String,
    val password: String
)

data class LoginResponse(
    val token: String,
    val user: User
)

data class RegisterRequest(
    val name: String,
    val email: String,
    val password: String
)

data class FavoriteRequest(
    val wisataId: Int
)
```

---

## 🌐 API Endpoints

### Authentication

```
POST /api/auth/login
{
  "email": "user@example.com",
  "password": "password123"
}

Response:
{
  "status": "success",
  "message": "Login berhasil",
  "data": {
    "token": "eyJhbGc...",
    "user": {
      "id": 1,
      "name": "John Doe",
      "email": "user@example.com"
    }
  }
}
```

### Wisata

```
GET /api/wisata
GET /api/wisata/{id}
GET /api/wisata/category/{category}
GET /api/wisata/search?q=query
```

### Favorites

```
POST /api/favorites
{
  "wisataId": 1
}

DELETE /api/favorites/{id}

GET /api/favorites
```

---

## 🔐 Authentication

### Token Management

File: `api/TokenManager.kt`

```kotlin
package com.banyumas.tourism.api

import android.content.Context
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private const val TOKEN_STORE = "token_store"
private val Context.tokenStore by preferencesDataStore(TOKEN_STORE)

class TokenManager(private val context: Context) {
    companion object {
        private val TOKEN_KEY = stringPreferencesKey("auth_token")
    }

    val tokenFlow: Flow<String?> = context.tokenStore.data.map { 
        it[TOKEN_KEY] 
    }

    suspend fun saveToken(token: String) {
        context.tokenStore.edit { preferences ->
            preferences[TOKEN_KEY] = token
        }
    }

    suspend fun clearToken() {
        context.tokenStore.edit { preferences ->
            preferences.remove(TOKEN_KEY)
        }
    }
}
```

---

## 🛡️ Error Handling

### Custom Interceptor dengan Error Handling

```kotlin
builder.addInterceptor { chain ->
    try {
        val request = chain.request()
        val response = chain.proceed(request)
        
        if (!response.isSuccessful) {
            when (response.code) {
                401 -> {
                    // Token expired - refresh or logout
                }
                403 -> {
                    // Forbidden - logout
                }
                404 -> {
                    // Not found
                }
                500 -> {
                    // Server error
                }
            }
        }
        response
    } catch (e: Exception) {
        // Handle network errors
        throw AppException.NetworkException(e.message ?: "Network error")
    }
}
```

---

## 🔄 Migration dari Dummy Data

### Step 1: Update Repository

File: `repository/WisataRepository.kt`

```kotlin
class ApiWisataRepository(private val apiService: ApiService) : WisataRepository {
    
    override suspend fun getAllWisata(): Result<List<Wisata>> {
        return try {
            val response = apiService.getAllWisata()
            if (response.status == "success" && response.data != null) {
                Result.Success(response.data!!)
            } else {
                Result.Error(Exception(response.message))
            }
        } catch (e: Exception) {
            Result.Error(e)
        }
    }
    
    override suspend fun getWisataById(id: Int): Result<Wisata> {
        return try {
            val response = apiService.getWisataById(id)
            if (response.status == "success" && response.data != null) {
                Result.Success(response.data!!)
            } else {
                Result.Error(Exception(response.message))
            }
        } catch (e: Exception) {
            Result.Error(e)
        }
    }
}
```

### Step 2: Update ViewModel

```kotlin
class HomeViewModel(
    application: Application,
    private val repository: WisataRepository
) : AndroidViewModel(application) {
    
    private val _wisata = MutableLiveData<List<Wisata>>()
    val wisata: LiveData<List<Wisata>> = _wisata
    
    private val _loading = MutableLiveData(false)
    val loading: LiveData<Boolean> = _loading
    
    fun loadWisata() {
        viewModelScope.launch {
            _loading.value = true
            val result = repository.getAllWisata()
            when (result) {
                is Result.Success -> _wisata.value = result.data
                is Result.Error -> Logger.e("Error: ${result.exception.message}")
                is Result.Loading -> {}
            }
            _loading.value = false
        }
    }
}
```

### Step 3: Update Dependency Injection

```kotlin
class ViewModelFactory(
    private val application: Application,
    private val repository: WisataRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when (modelClass) {
            HomeViewModel::class.java -> HomeViewModel(application, repository) as T
            // ... other ViewModels
            else -> throw IllegalArgumentException("Unknown ViewModel")
        }
    }
}
```

---

## 📦 Contoh Implementasi Lengkap

### Main Activity dengan Dependency Injection

```kotlin
class MainActivity : AppCompatActivity() {
    private val apiService by lazy {
        ApiClient.createService(ApiService::class.java)
    }
    
    private val repository by lazy {
        ApiWisataRepository(apiService)
    }
    
    private val viewModelFactory by lazy {
        ViewModelFactory(application, repository)
    }
    
    // ... rest of activity code
}
```

---

## ✅ Checklist Implementasi

- [ ] Add Retrofit dependencies
- [ ] Create ApiClient with OkHttpClient
- [ ] Define ApiService interface
- [ ] Implement error interceptors
- [ ] Setup token management
- [ ] Create repository wrapper
- [ ] Update ViewModels
- [ ] Add loading states to UI
- [ ] Test dengan backend real
- [ ] Implement offline cache (Room)

---

## 🚀 Next Steps

1. Siapkan backend API sesuai endpoints
2. Test dengan Postman/Insomnia
3. Implementasi token refresh logic
4. Add caching dengan Room database
5. Implement pagination untuk large datasets
6. Setup error analytics (Crashlytics)

---

**Happy coding! 🎉**
