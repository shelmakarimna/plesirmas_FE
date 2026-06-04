package com.banyumas.tourism.ui.register

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.addTextChangedListener
import com.banyumas.tourism.databinding.ActivityRegisterBinding
import com.banyumas.tourism.viewmodel.RegisterViewModel
import com.banyumas.tourism.viewmodel.ViewModelFactory
import com.banyumas.tourism.ui.login.LoginActivity
import com.banyumas.tourism.ui.main.MainActivity
import com.google.android.material.snackbar.Snackbar

class RegisterActivity : AppCompatActivity() {
    private lateinit var binding: ActivityRegisterBinding
    private val viewModel: RegisterViewModel by viewModels {
        ViewModelFactory(application)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupUI()
        observeViewModel()
    }

    private fun setupUI() {
        binding.apply {
            editName.addTextChangedListener { text ->
                viewModel.setName(text.toString())
            }

            editEmail.addTextChangedListener { text ->
                viewModel.setEmail(text.toString())
            }

            editPassword.addTextChangedListener { text ->
                viewModel.setPassword(text.toString())
            }

            editConfirmPassword.addTextChangedListener { text ->
                viewModel.setConfirmPassword(text.toString())
            }

            btnRegister.setOnClickListener {
                viewModel.register()
            }

            textLoginPrompt.setOnClickListener {
                setResult(RESULT_OK)  // ✅ kasih sinyal ke DetailActivity bahwa login berhasil
                finish()
            }
        }
    }

    private fun observeViewModel() {
        viewModel.apply {

            registerSuccess.observe(this@RegisterActivity) { success ->

                if (success) {

                    Snackbar.make(
                        binding.root,
                        "Pendaftaran berhasil! Silakan login",
                        Snackbar.LENGTH_SHORT
                    ).show()

                    startActivity(
                        Intent(
                            this@RegisterActivity,
                            LoginActivity::class.java
                        )
                    )

                    finish()
                }
            }

            registerError.observe(this@RegisterActivity) { error ->

                error?.let {

                    Snackbar.make(
                        binding.root,
                        it,
                        Snackbar.LENGTH_SHORT
                    ).show()

                    clearError()
                }
            }

            registerLoading.observe(this@RegisterActivity) { loading ->

                binding.btnRegister.isEnabled = !loading

                binding.progressBar.visibility =
                    if (loading)
                        android.view.View.VISIBLE
                    else
                        android.view.View.GONE
            }
        }
    }
}
