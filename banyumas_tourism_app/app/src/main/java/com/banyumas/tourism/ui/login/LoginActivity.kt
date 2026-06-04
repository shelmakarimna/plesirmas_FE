package com.banyumas.tourism.ui.login

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.banyumas.tourism.databinding.ActivityLoginBinding
import com.banyumas.tourism.network.ApiClient
import com.banyumas.tourism.ui.main.MainActivity
import com.banyumas.tourism.ui.register.RegisterActivity
import com.banyumas.tourism.datastore.SessionManager
import kotlinx.coroutines.launch

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnLogin.setOnClickListener {
            loginUser()
        }

        binding.textRegisterPrompt.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
            finish()
        }
    }

    private fun loginUser() {
        val email = binding.etEmail.text.toString().trim()
        val password = binding.etPassword.text.toString().trim()

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Email dan password wajib diisi", Toast.LENGTH_SHORT).show()
            return
        }

        binding.progressBar.visibility = View.VISIBLE

        lifecycleScope.launch {
            try {
                val response = ApiClient.apiService.login(email, password)
                binding.progressBar.visibility = View.GONE

                if (response.isSuccessful && response.body()?.success == true) {
                    val result = response.body()!!

                    // ==========================================
                    // 1. SIMPAN KE SHAREDPREFERENCES (Kunci Lokal)
                    // ==========================================
                    val sharedPref = getSharedPreferences("USER_PREF", MODE_PRIVATE)
                    sharedPref.edit()
                        .putBoolean("is_logged_in", true)
                        .putInt("user_id", result.user.id)
                        .putString("user_name", result.user.name)
                        .putString("user_email", email)
                        .commit()

                    // ==========================================
                    // 2. SIMPAN KE DATASTORE (Tanpa Double Launch)
                    // ==========================================
                    val sessionManager = SessionManager(this@LoginActivity)
                    sessionManager.login(email, result.user.name) // Menunggu proses tulis selesai

                    Toast.makeText(this@LoginActivity, "Login berhasil", Toast.LENGTH_SHORT).show()

                    // ==========================================
                    // 3. CEK REDIRECT ALUR SETELAH LOGIN
                    // ==========================================
                    val fromFavorite = intent.getBooleanExtra("FROM_FAVORITE", false)
                    if (fromFavorite) {
                        setResult(RESULT_OK) // Kirim sinyal sukses ke DetailActivity
                        finish() // Tutup halaman login, kembali ke Detail
                    } else {
                        startActivity(Intent(this@LoginActivity, MainActivity::class.java))
                        finish()
                    }

                } else {
                    Toast.makeText(this@LoginActivity, "Email atau password salah", Toast.LENGTH_SHORT).show()
                }

            } catch (e: Exception) {
                binding.progressBar.visibility = View.GONE
                Toast.makeText(this@LoginActivity, e.message, Toast.LENGTH_LONG).show()
            }
        }
    }
}