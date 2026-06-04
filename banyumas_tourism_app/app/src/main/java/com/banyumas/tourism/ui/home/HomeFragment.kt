package com.banyumas.tourism.ui.home

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.SearchView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.viewpager2.widget.ViewPager2
import com.banyumas.tourism.R
import com.banyumas.tourism.adapter.WisataAdapter
import com.banyumas.tourism.adapter.CategoryAdapter
import com.banyumas.tourism.adapter.PromoAdapter
import com.banyumas.tourism.databinding.FragmentHomeBinding
import com.banyumas.tourism.viewmodel.HomeViewModel
import com.banyumas.tourism.viewmodel.ViewModelFactory
import com.banyumas.tourism.ui.detail.DetailActivity

class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private val viewModel: HomeViewModel by viewModels {
        ViewModelFactory(requireActivity().application)
    }

    private lateinit var wisataAdapter: WisataAdapter
    private lateinit var categoryAdapter: CategoryAdapter
    private lateinit var promoAdapter: PromoAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerViews()
        setupSearchView()
        setupViewPager()
        observeViewModel()
        setupSwipeRefresh()
    }

    private fun setupRecyclerViews() {
        // Wisata Adapter
        wisataAdapter = WisataAdapter(
            onItemClick = { wisata ->
                navigateToDetail(wisata.id ?: 0)
            },
            onFavoriteClick = { }
        )
        binding.rvWisata.adapter = wisataAdapter

        // Category Adapter
        categoryAdapter = CategoryAdapter { category ->
            viewModel.filterByCategory(category)
        }
        binding.rvCategory.adapter = categoryAdapter

        // Promo Adapter
        promoAdapter = PromoAdapter { }
        binding.vpPromo.adapter = promoAdapter
    }

    private fun setupViewPager() {
        binding.vpPromo.orientation = ViewPager2.ORIENTATION_HORIZONTAL
    }

    private fun setupSearchView() {
        binding.searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                if (query != null) {
                    viewModel.search(query)
                }
                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                if (newText != null) {
                    viewModel.search(newText)
                }
                return true
            }
        })
    }

    private fun setupSwipeRefresh() {
        binding.swipeRefresh.setOnRefreshListener {
            viewModel.clearSearch()
            binding.swipeRefresh.isRefreshing = false
        }
    }

    private fun observeViewModel() {
        viewModel.allWisata.observe(viewLifecycleOwner) { wisataList ->
            wisataAdapter.submitList(wisataList)
        }

        viewModel.searchResults.observe(viewLifecycleOwner) { results ->
            wisataAdapter.submitList(results)
        }

        viewModel.allCategories.observe(viewLifecycleOwner) { categories ->
            categoryAdapter.submitList(categories)
        }

        viewModel.allPromos.observe(viewLifecycleOwner) { promos ->
            promoAdapter.submitList(promos)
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
