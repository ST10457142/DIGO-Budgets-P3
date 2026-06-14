package com.digobudgets.ui.login

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.digobudgets.R
import com.digobudgets.databinding.FragmentLoginBinding
import com.digobudgets.utils.SessionManager

class LoginFragment : Fragment() {

    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!
    private val viewModel: LoginViewModel by viewModels { LoginViewModelFactory(requireContext()) }
    private lateinit var session: SessionManager
    private var isRegisterMode = false

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLoginBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        session = SessionManager(requireContext())

        // If already logged in skip to main
        if (session.isLoggedIn()) {
            findNavController().navigate(R.id.action_loginFragment_to_dashboardFragment)
            return
        }

        binding.btnPrimary.setOnClickListener { handlePrimary() }
        binding.tvToggle.setOnClickListener { toggleMode() }

        viewModel.result.observe(viewLifecycleOwner) { result ->
            when (result) {
                is LoginResult.Success -> {
                    session.saveSession(result.userId, result.username)
                    findNavController().navigate(R.id.action_loginFragment_to_dashboardFragment)
                }
                is LoginResult.Error -> {
                    Toast.makeText(requireContext(), result.message, Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    private fun handlePrimary() {
        val username = binding.etUsername.text.toString().trim()
        val password = binding.etPassword.text.toString().trim()

        if (username.isEmpty() || password.isEmpty()) {
            Toast.makeText(requireContext(), "Please fill in all fields", Toast.LENGTH_SHORT).show()
            return
        }

        if (isRegisterMode) {
            val confirm = binding.etConfirmPassword.text.toString().trim()
            if (confirm.isEmpty()) {
                Toast.makeText(requireContext(), "Please confirm your password", Toast.LENGTH_SHORT).show()
                return
            }
            if (password != confirm) {
                Toast.makeText(requireContext(), "Passwords do not match", Toast.LENGTH_SHORT).show()
                return
            }
            viewModel.register(username, password)
        } else {
            viewModel.login(username, password)
        }
    }

    private fun toggleMode() {
        isRegisterMode = !isRegisterMode
        if (isRegisterMode) {
            binding.tvTitle.text = "Create Account"
            binding.tilConfirmPassword.visibility = View.VISIBLE
            binding.btnPrimary.text = "Sign Up"
            binding.tvToggle.text = "Already have an account? Log in"
        } else {
            binding.tvTitle.text = "Welcome Back"
            binding.tilConfirmPassword.visibility = View.GONE
            binding.btnPrimary.text = "Log In"
            binding.tvToggle.text = "Don't have an account? Sign up"
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
