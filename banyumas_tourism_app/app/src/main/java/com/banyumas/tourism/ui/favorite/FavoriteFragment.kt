package com.banyumas.tourism.ui.favorite

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.banyumas.tourism.R
import com.banyumas.tourism.adapter.FavoriteAdapter
import com.banyumas.tourism.databinding.FragmentFavoriteBinding
import com.banyumas.tourism.viewmodel.FavoriteViewModel
import com.banyumas.tourism.viewmodel.ViewModelFactory
import com.banyumas.tourism.ui.detail.DetailActivity
import com.banyumas.tourism.ui.login.LoginActivity

class FavoriteFragment : Fragment() {
    private var _binding: FragmentFavoriteBinding? = null
    private val binding get() = _binding!!

    private val viewModel: FavoriteViewModel by viewModels {
        ViewModelFactory(requireActivity().application)
    }

    private lateinit var favoriteAdapter: FavoriteAdapter

    override fun onResume() {
        super.onResume()

        viewModel.loadFavorites()
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFavoriteBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        favoriteAdapter = FavoriteAdapter(
            onItemClick = { wisata ->
                navigateToDetail(wisata.id)
            },
            onRemoveClick = { wisata ->
                viewModel.removeFavorite(wisata.id)
            }
        )
        binding.rvFavorite.adapter = favoriteAdapter
    }

    private fun observeViewModel() {
        viewModel.favoriteWisata.observe(viewLifecycleOwner) { list ->

            if (list.isEmpty()) {

                binding.layoutEmpty.visibility =
                    View.VISIBLE

                binding.rvFavorite.visibility =
                    View.GONE

            } else {

                binding.layoutEmpty.visibility =
                    View.GONE

                binding.rvFavorite.visibility =
                    View.VISIBLE

                favoriteAdapter.submitList(list)
            }
        }
    }

    private fun navigateToDetail(wisataId: Int) {
        startActivity(Intent(requireContext(), DetailActivity::class.java).apply {
            putExtra("WISATA_ID", wisataId)
        })
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
