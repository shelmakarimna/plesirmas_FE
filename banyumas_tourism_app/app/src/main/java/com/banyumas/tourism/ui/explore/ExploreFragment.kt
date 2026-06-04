package com.banyumas.tourism.ui.explore

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.banyumas.tourism.adapter.CategoryAdapter
import com.banyumas.tourism.adapter.WisataAdapter
import com.banyumas.tourism.databinding.FragmentExploreBinding
import com.banyumas.tourism.viewmodel.HomeViewModel
import com.banyumas.tourism.viewmodel.ViewModelFactory
import com.banyumas.tourism.ui.detail.DetailActivity

class ExploreFragment : Fragment() {
    private var _binding: FragmentExploreBinding? = null
    private val binding get() = _binding!!

    private val viewModel: HomeViewModel by viewModels {
        ViewModelFactory(requireActivity().application)
    }

    private lateinit var categoryAdapter: CategoryAdapter
    private lateinit var wisataAdapter: WisataAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentExploreBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerViews()
        observeViewModel()
    }

    private fun setupRecyclerViews() {
        categoryAdapter = CategoryAdapter { category ->
            viewModel.filterByCategory(category)
        }
        binding.rvCategory.adapter = categoryAdapter

        wisataAdapter = WisataAdapter(
            onItemClick = { wisata ->
                navigateToDetail(wisata.id)
            },
            onFavoriteClick = { }
        )
        binding.rvWisata.adapter = wisataAdapter
    }

    private fun observeViewModel() {
        viewModel.allCategories.observe(viewLifecycleOwner) { categories ->
            categoryAdapter.submitList(categories)
        }

        viewModel.allWisata.observe(viewLifecycleOwner) { wisataList ->
            wisataAdapter.submitList(wisataList)
        }

        viewModel.searchResults.observe(viewLifecycleOwner) { results ->
            wisataAdapter.submitList(results)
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
