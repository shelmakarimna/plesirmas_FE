package com.banyumas.tourism.ui.detail

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.banyumas.tourism.databinding.ActivityDetailBinding
import com.banyumas.tourism.ui.login.LoginActivity
import com.banyumas.tourism.ui.rating.RatingActivity
import com.banyumas.tourism.viewmodel.DetailViewModel
import com.banyumas.tourism.viewmodel.ViewModelFactory
import com.bumptech.glide.Glide
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class DetailActivity : AppCompatActivity() {

    // CONNECT XML
    private lateinit var binding: ActivityDetailBinding

    // VIEWMODEL
    private val viewModel: DetailViewModel by viewModels {
        ViewModelFactory(application)
    }

    // AMBIL ID WISATA
    private val wisataId by lazy {
        intent.getIntExtra("WISATA_ID", 0)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupUI()
        observeViewModel()

        if (wisataId != 0) {
            viewModel.loadWisata(wisataId)
        } else {
            finish()
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.loadWisata(wisataId)
    }

    // TOOLBAR
    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == REQUEST_LOGIN) {
            val sharedPref = getSharedPreferences("USER_PREF", MODE_PRIVATE)
            val isLoggedIn = sharedPref.getBoolean("is_logged_in", false)
            if (isLoggedIn) {
                // ✅ langsung toggle favorit tanpa login lagi
                viewModel.toggleFavorite(wisataId)
            }
        }
    }

    companion object {
        const val REQUEST_LOGIN = 100
    }

    // SEMUA BUTTON
    private fun setupUI() {
        binding.apply {
            // FAVORITE
            btnFavorite.setOnClickListener {
                val sharedPref = getSharedPreferences("USER_PREF", MODE_PRIVATE)
                val isLoggedIn = sharedPref.getBoolean("is_logged_in", false)

                if (isLoggedIn) {
                    viewModel.toggleFavorite(wisataId)
                } else {
                    MaterialAlertDialogBuilder(this@DetailActivity)
                        .setTitle("Login Diperlukan")
                        .setMessage("Anda harus login terlebih dahulu")
                        .setPositiveButton("Login") { _, _ ->
                            val intent = Intent(this@DetailActivity, LoginActivity::class.java)
                            intent.putExtra("FROM_FAVORITE", true)  // ✅ Menandai login dipicu dari favorit
                            startActivityForResult(intent, REQUEST_LOGIN)
                        }
                        .setNegativeButton("Batal", null)
                        .show()
                }
            }

            // RATING
            btnRate.setOnClickListener {
                val intent = Intent(this@DetailActivity, RatingActivity::class.java)
                intent.putExtra("WISATA_ID", wisataId)
                startActivity(intent)
            }
        }
    }

    // OBSERVE DATA
    private fun observeViewModel() {
        viewModel.wisata.observe(this) { wisata ->
            wisata?.let {
                binding.apply {
                    toolbar.title = it.name
                    textName.text = it.name
                    textDescription.text = it.description
                    textLocation.text = it.location
                    ratingBar.rating = it.rating
                    textTicketPrice.text = "Rp ${it.ticketPrice / 1000}K"
                    textCategory.text = it.category
                    textFacilities.text = it.facilities.joinToString(", ")

                    // 1. Memuat Gambar Header Utama Wisata
                    Glide.with(this@DetailActivity)
                        .load(it.imageUrl)
                        .centerCrop()
                        .into(binding.imageHeader)

                    // 2. GENERATE URL PREVIEW PETA (Format untuk Static API Yandex: Longitude,Latitude)
                    val koordinatUrl = when (wisataId) {
                        1 -> "109.232356,-7.315003"   // 1.  Lokawisata Baturraden
                        2 -> "109.215284,-7.313838"   // 2.  Curug Jenggala
                        3 -> "109.134321,-7.339398"   // 3.  Curug Cipendok
                        4 -> "109.204595,-7.327914"   // 4.  Curug Gomblang
                        5 -> "109.247502,-7.311394"   // 5.  Curug Bayan
                        6 -> "109.248643,-7.294676"   // 6.  Telaga Sunyi
                        7 -> "109.208500,-7.295800"   // 7.  Pancuran Pitu
                        8 -> "109.255856,-7.298114"   // 8.  Hutan Pinus Limpakuwus
                        9 -> "109.254181,-7.313583"   // 9.  Bukit Pangonan
                        10 -> "109.246473,-7.387532"   // 10. The Village Purwokerto
                        11 -> "109.247851,-7.336423"   // 11. Small World Purwokerto
                        12 -> "109.249266,-7.433129"   // 12. Menara Pandang Teratai
                        13 -> "109.234157,-7.423366"   // 13. Museum Jenderal Soedirman
                        14 -> "109.230752,-7.319760"   // 14. Desa Wisata Ketenger
                        15 -> "109.246061,-7.443187"   // 15. Taman Andhang Pangrenan
                        else -> ""
                    }

                    if (koordinatUrl.isNotEmpty()) {
                        val urlPetaRealtime =
                            "https://static-maps.yandex.ru/1.x/?lang=en_US&ll=$koordinatUrl&z=15&l=sat&size=600,350&pt=$koordinatUrl,pm2blm"

                        Glide.with(this@DetailActivity)
                            .load(urlPetaRealtime)
                            .centerCrop()
                            .placeholder(android.R.drawable.ic_menu_mapmode)
                            .error(android.R.drawable.ic_menu_mapmode)
                            .into(binding.imageMapsPreview)
                    }

                    // TOMBOL PETA DIKLIK KESINI
                    layoutMapsClick.setOnClickListener {
                        val koordinatGoogleMaps = when (wisataId) {
                            1 -> "-7.315003,109.232356"
                            2 -> "-7.313838,109.215284"
                            3 -> "-7.339398,109.134321"
                            4 -> "-7.327914,109.204595"
                            5 -> "-7.311394,109.247502"
                            6 -> "-7.294676,109.248643"
                            7 -> "-7.295800,109.208500"
                            8 -> "-7.298114,109.255856"
                            9 -> "-7.313583,109.254181"
                            10 -> "-7.387532,109.246473"
                            11 -> "-7.336423,109.247851"
                            12 -> "-7.433129,109.249266"
                            13 -> "-7.423366,109.234157"
                            14 -> "-7.319760,109.230752"
                            15 -> "-7.443187,109.246061"
                            else -> ""
                        }

                        if (koordinatGoogleMaps.isNotEmpty()) {
                            val gmmIntentUri =
                                android.net.Uri.parse("geo:$koordinatGoogleMaps?q=$koordinatGoogleMaps")
                            val mapIntent = android.content.Intent(
                                android.content.Intent.ACTION_VIEW,
                                gmmIntentUri
                            )
                            mapIntent.setPackage("com.google.android.apps.maps")
                            startActivity(mapIntent)
                        }
                    }
                }
            }
        }

        // PERUBAHAN: Sinkronisasi Teks & Estetika Warna Tombol Favorit
        viewModel.isFavorite.observe(this) { isFav ->
            binding.btnFavorite.apply {
                if (isFav) {
                    text = "Hapus dari Favorit"
                    // Mengubah warna teks menjadi merah terang saat item sudah masuk daftar favorit
                    setTextColor(android.graphics.Color.RED)
                } else {
                    text = "Tambah ke Favorit"
                    // Mengubah kembali menjadi putih bersih saat item belum atau dihapus dari favorit
                    setTextColor(android.graphics.Color.WHITE)
                }
            }
        }
    }
}