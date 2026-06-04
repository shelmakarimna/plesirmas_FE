package com.banyumas.tourism.ui.profile

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.banyumas.tourism.databinding.FragmentProfileBinding
import com.banyumas.tourism.viewmodel.ProfileViewModel
import com.banyumas.tourism.viewmodel.ViewModelFactory
import com.banyumas.tourism.ui.login.LoginActivity
import com.banyumas.tourism.ui.main.MainActivity

class ProfileFragment : Fragment() {
    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    private val viewModel: ProfileViewModel by viewModels {
        ViewModelFactory(requireActivity().application)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupUI()
        observeViewModel()
    }

    private fun setupUI() {
        binding.apply {
            btnLogout.setOnClickListener {
                viewModel.showLogoutConfirm()
            }
        }
    }

    private fun observeViewModel() {
        viewModel.userName.observe(viewLifecycleOwner) { name ->

            binding.textUserName.text = name ?: "User"
        }

        viewModel.userEmail.observe(viewLifecycleOwner) { email ->

            binding.textUserEmail.text =
                email ?: "user@example.com"
        }

        viewModel.showLogoutConfirm.observe(viewLifecycleOwner) { show ->
            if (show) {
                showLogoutConfirmDialog()
                viewModel.dismissLogoutConfirm()
            }
        }

        viewModel.logoutSuccess.observe(viewLifecycleOwner) { success ->
            if (success) {
                (requireActivity() as MainActivity).navigateToLogin()
            }
        }
    }

    private fun showLogoutConfirmDialog() {
        AlertDialog.Builder(requireContext())
            .setTitle("Keluar")
            .setMessage("Apakah Anda yakin ingin keluar?")
            .setPositiveButton("Ya") { _, _ ->
                viewModel.logout()
            }
            .setNegativeButton("Tidak", null)
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
