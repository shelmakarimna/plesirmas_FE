package com.banyumas.tourism.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.banyumas.tourism.datastore.SessionManager
import com.banyumas.tourism.model.Promo
import com.banyumas.tourism.model.Wisata
import com.banyumas.tourism.network.ApiClient
import com.banyumas.tourism.repository.WisataRepository
import com.google.firebase.appdistribution.gradle.ApiService
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.first
import android.util.Log

// Home ViewModel
class HomeViewModel(application: Application) : AndroidViewModel(application) {
    private val sessionManager = SessionManager(application)

    val allWisata: LiveData<List<Wisata>> = MutableLiveData(WisataRepository.getAllWisata())
    val allCategories = MutableLiveData(WisataRepository.getAllCategories())
    val allPromos = MutableLiveData(WisataRepository.getAllPromos())

    private val _searchQuery = MutableLiveData("")
    val searchQuery: LiveData<String> = _searchQuery

    private val _searchResults = MutableLiveData<List<Wisata>>()
    val searchResults: LiveData<List<Wisata>> = _searchResults

    private val _selectedCategory = MutableLiveData<String?>(null)
    val selectedCategory: LiveData<String?> = _selectedCategory

    fun search(query: String) {
        _searchQuery.value = query
        _searchResults.value = if (query.isEmpty()) {
            WisataRepository.getAllWisata()
        } else {
            WisataRepository.searchWisata(query)
        }
    }

    fun filterByCategory(category: String?) {
        _selectedCategory.value = category
        _searchResults.value = if (category == null) {
            WisataRepository.getAllWisata()
        } else {
            WisataRepository.getWisataByCategory(category)
        }
    }

    fun clearSearch() {
        _searchQuery.value = ""
        _selectedCategory.value = null
        _searchResults.value = WisataRepository.getAllWisata()
    }
}

// Detail ViewModel
class DetailViewModel(application: Application) : AndroidViewModel(application) {

    private val sessionManager =
        SessionManager(application)

    val isLoggedIn =
        sessionManager.isLoggedInFlow.asLiveData()

    private val _wisata =
        MutableLiveData<Wisata?>()

    val wisata:
            LiveData<Wisata?> = _wisata

    private val _isFavorite =
        MutableLiveData(false)

    val isFavorite:
            LiveData<Boolean> = _isFavorite

    private val _showLoginDialog =
        MutableLiveData(false)

    val showLoginDialog:
            LiveData<Boolean> = _showLoginDialog

    fun loadWisata(wisataId: Int) {

        _wisata.value =
            WisataRepository.getWisataById(
                wisataId
            )

        checkFavoriteStatus(wisataId)
    }

    private fun checkFavoriteStatus(
        wisataId: Int
    ) {

        viewModelScope.launch {

            try {

                val sharedPref =
                    getApplication<Application>()
                        .getSharedPreferences(
                            "USER_PREF",
                            Application.MODE_PRIVATE
                        )

                val userId =
                    sharedPref.getInt(
                        "user_id",
                        0
                    )

                val response =
                    ApiClient.apiService.getFavorites(
                        userId
                    )

                if (response.isSuccessful) {

                    val favorites =
                        response.body()?.data ?: emptyList()

                    _isFavorite.value =
                        favorites.any {
                            it.wisata_id == wisataId
                        }
                }

            } catch (e: Exception) {

                e.printStackTrace()
            }
        }
    }

    fun toggleFavorite(wisataId: Int) {
        viewModelScope.launch {
            try {
                val sharedPref = getApplication<Application>()
                    .getSharedPreferences("USER_PREF", Application.MODE_PRIVATE)
                val userId = sharedPref.getInt("user_id", 0)

                if (_isFavorite.value == true) {
                    // ✅ Kalau sudah favorit → hapus
                    ApiClient.apiService.removeFavorite(userId, wisataId)
                    _isFavorite.value = false
                } else {
                    // ✅ Kalau belum favorit → tambah
                    ApiClient.apiService.addFavorite(userId, wisataId)
                    _isFavorite.value = true
                }

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}

// Favorite ViewModel
class FavoriteViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val _favoriteWisata =
        MutableLiveData<List<Wisata>>()

    val favoriteWisata:
            LiveData<List<Wisata>> =
        _favoriteWisata

    init {

        loadFavorites()
    }

    fun loadFavorites() {

        viewModelScope.launch {

            try {

                val sharedPref =
                    getApplication<Application>()
                        .getSharedPreferences(
                            "USER_PREF",
                            Application.MODE_PRIVATE
                        )

                val userId =
                    sharedPref.getInt(
                        "user_id",
                        0
                    )

                val response =
                    ApiClient.apiService.getFavorites(userId)

                if (response.isSuccessful) {

                    val favoriteIds =
                        response.body()?.data?.map {
                            it.wisata_id
                        } ?: emptyList()

                    val wisataList =
                        WisataRepository
                            .getAllWisata()
                            .filter {
                                favoriteIds.contains(it.id)
                            }

                    _favoriteWisata.value =
                        wisataList
                }

            } catch (e: Exception) {

                e.printStackTrace()
            }
        }
    }

    fun removeFavorite(
        wisataId: Int
    ) {

        viewModelScope.launch {

            try {

                val sharedPref =
                    getApplication<Application>()
                        .getSharedPreferences(
                            "USER_PREF",
                            Application.MODE_PRIVATE
                        )

                val userId =
                    sharedPref.getInt(
                        "user_id",
                        0
                    )

                ApiClient.apiService.removeFavorite(
                    userId,
                    wisataId
                )

                loadFavorites()

            } catch (e: Exception) {

                e.printStackTrace()
            }
        }
    }
}


// Profile ViewModel
class ProfileViewModel(application: Application) : AndroidViewModel(application) {

    private val sessionManager =
        SessionManager(application)

    val userName =
        sessionManager
            .userNameFlow
            .asLiveData()

    val userEmail =
        sessionManager
            .userEmailFlow
            .asLiveData()

    val isLoggedIn =
        sessionManager
            .isLoggedInFlow
            .asLiveData()

    private val _showLogoutConfirm =
        MutableLiveData(false)

    val showLogoutConfirm:
            LiveData<Boolean> =
        _showLogoutConfirm

    private val _logoutSuccess =
        MutableLiveData(false)

    val logoutSuccess:
            LiveData<Boolean> =
        _logoutSuccess

    fun showLogoutConfirm() {

        _showLogoutConfirm.value =
            true
    }

    fun dismissLogoutConfirm() {

        _showLogoutConfirm.value =
            false
    }

    fun logout() {

        viewModelScope.launch {

            sessionManager.logout()

            _logoutSuccess.value =
                true
        }
    }
}

// Login ViewModel
class LoginViewModel(application: Application) : AndroidViewModel(application) {

    private val sessionManager = SessionManager(application)

    private val _email = MutableLiveData("")
    val email: LiveData<String> = _email

    private val _password = MutableLiveData("")
    val password: LiveData<String> = _password

    private val _loginLoading = MutableLiveData(false)
    val loginLoading: LiveData<Boolean> = _loginLoading

    private val _loginSuccess = MutableLiveData(false)
    val loginSuccess: LiveData<Boolean> = _loginSuccess

    private val _loginError = MutableLiveData<String?>(null)
    val loginError: LiveData<String?> = _loginError

    fun setEmail(value: String) {
        _email.value = value
    }

    fun setPassword(value: String) {
        _password.value = value
    }

    fun login() {

        val currentEmail = _email.value ?: ""
        val currentPassword = _password.value ?: ""

        if (currentEmail.isEmpty() || currentPassword.isEmpty()) {

            _loginError.value =
                "Email dan password tidak boleh kosong"

            return
        }

        _loginLoading.value = true

        viewModelScope.launch {

            try {

                val response =
                    ApiClient.apiService.login(
                        currentEmail,
                        currentPassword
                    )

                if (response.isSuccessful) {

                    val result = response.body()

                    if (result?.success == true) {

                        // DATASTORE
                        sessionManager.login(
                            currentEmail,
                            result.user.name
                        )

                        // SHAREDPREFERENCES
                        val sharedPref =
                            getApplication<Application>()
                                .getSharedPreferences(
                                    "USER_PREF",
                                    Application.MODE_PRIVATE
                                )

                        sharedPref.edit()
                            .putInt(
                                "user_id",
                                result.user.id
                            )
                            .putString(
                                "user_email",
                                currentEmail
                            )
                            .putString(
                                "user_name",
                                result.user.name
                            )
                            .putBoolean(
                                "is_logged_in",
                                true
                            )
                            .commit()

                        android.util.Log.d(
                            "LOGIN_DEBUG",
                            "LOGIN BERHASIL"
                        )

                        _loginSuccess.value = true

                    } else {

                        _loginError.value =
                            result?.message
                                ?: "Login gagal"
                    }

                } else {

                    _loginError.value =
                        "Server error"
                }

            } catch (e: Exception) {

                e.printStackTrace()

                _loginError.value =
                    e.message
            }

            _loginLoading.value = false
        }
    }

    fun clearError() {
        _loginError.value = null
    }
}


// Register ViewModel
class RegisterViewModel(application: Application) : AndroidViewModel(application) {

    private val sessionManager = SessionManager(application)

    private val _name = MutableLiveData("")
    val name: LiveData<String> = _name

    private val _email = MutableLiveData("")
    val email: LiveData<String> = _email

    private val _password = MutableLiveData("")
    val password: LiveData<String> = _password

    private val _confirmPassword = MutableLiveData("")
    val confirmPassword: LiveData<String> = _confirmPassword

    private val _registerLoading = MutableLiveData(false)
    val registerLoading: LiveData<Boolean> = _registerLoading

    private val _registerSuccess = MutableLiveData(false)
    val registerSuccess: LiveData<Boolean> = _registerSuccess

    private val _registerError = MutableLiveData<String?>(null)
    val registerError: LiveData<String?> = _registerError

    fun setName(value: String) {
        _name.value = value
    }

    fun setEmail(value: String) {
        _email.value = value
    }

    fun setPassword(value: String) {
        _password.value = value
    }

    fun setConfirmPassword(value: String) {
        _confirmPassword.value = value
    }

    fun register() {

        val currentName = _name.value ?: ""
        val currentEmail = _email.value ?: ""
        val currentPassword = _password.value ?: ""
        val currentConfirmPassword = _confirmPassword.value ?: ""

        when {

            currentName.isEmpty() ||
                    currentEmail.isEmpty() ||
                    currentPassword.isEmpty() ||
                    currentConfirmPassword.isEmpty() -> {

                _registerError.value = "Semua field harus diisi"
            }

            currentPassword != currentConfirmPassword -> {

                _registerError.value = "Password tidak cocok"
            }

            else -> {

                _registerLoading.value = true

                viewModelScope.launch {

                    try {

                        val response = ApiClient.apiService.register(
                            currentName,
                            currentEmail,
                            currentPassword
                        )

                        if (response.isSuccessful) {

                            val result = response.body()

                            if (result?.success == true) {

                                _registerSuccess.value = true

                            } else {

                                _registerError.value =
                                    result?.message ?: "Register gagal"
                            }

                        } else {

                            _registerError.value = "Server error"
                        }

                    } catch (e: Exception) {

                        _registerError.value = e.message
                    }

                    _registerLoading.value = false
                }
            }
        }
    }

    fun clearError() {
        _registerError.value = null
    }
}

// Splash ViewModel
class SplashViewModel(application: Application) : AndroidViewModel(application) {

    private val sessionManager = SessionManager(application)

    val isLoggedIn = sessionManager.isLoggedInFlow.asLiveData()
}

// ViewModelFactory
class ViewModelFactory(private val application: Application) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {

        return when (modelClass) {

            HomeViewModel::class.java ->
                HomeViewModel(application) as T

            DetailViewModel::class.java ->
                DetailViewModel(application) as T

            FavoriteViewModel::class.java ->
                FavoriteViewModel(application) as T

            ProfileViewModel::class.java ->
                ProfileViewModel(application) as T

            LoginViewModel::class.java ->
                LoginViewModel(application) as T

            RegisterViewModel::class.java ->
                RegisterViewModel(application) as T

            SplashViewModel::class.java ->
                SplashViewModel(application) as T

            else ->
                throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
