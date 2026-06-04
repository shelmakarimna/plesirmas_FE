package com.banyumas.tourism.ui.rating

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.banyumas.tourism.databinding.ActivityRatingBinding
import com.banyumas.tourism.network.ApiClient
import kotlinx.coroutines.launch

class RatingActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRatingBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityRatingBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val wisataId = intent.getIntExtra("WISATA_ID", 0)

        binding.btnSubmit.setOnClickListener {

            val rating = binding.ratingBarInput.rating

            val comment = binding.etComment.text.toString()

            lifecycleScope.launch {

                try {

                    val response =
                        ApiClient.apiService.submitRating(
                            1,
                            wisataId,
                            rating,
                            comment
                        )

                    if (response.isSuccessful) {

                        Toast.makeText(
                            this@RatingActivity,
                            "Rating berhasil dikirim",
                            Toast.LENGTH_SHORT
                        ).show()

                        finish()

                    } else {

                        Toast.makeText(
                            this@RatingActivity,
                            "Gagal kirim rating",
                            Toast.LENGTH_SHORT
                        ).show()
                    }

                } catch (e: Exception) {

                    Toast.makeText(
                        this@RatingActivity,
                        e.message,
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }
}