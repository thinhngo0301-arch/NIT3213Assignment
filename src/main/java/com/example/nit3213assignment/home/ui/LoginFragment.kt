package com.example.nit3213assignment.home.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.nit3213assignment.databinding.FragmentLoginBinding
import com.example.nit3213assignment.home.common.UiState
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@AndroidEntryPoint
class LoginFragment : Fragment() {
    private var _b: FragmentLoginBinding? = null
    private val b get() = _b!!
    private val vm: LoginViewModel by viewModels()

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?) =
        FragmentLoginBinding.inflate(i, c, false).also { _b = it }.root

    override fun onViewCreated(v: View, s: Bundle?) {
        b.btnLogin.setOnClickListener {
            val first = b.inputFirstName.text.toString().trim()
            val id = b.inputStudentId.text.toString().trim()
            vm.submit(first, id)
        }
        viewLifecycleOwner.lifecycleScope.launch {
            vm.state.collectLatest { st ->
                when (st) {
                    is UiState.Success -> findNavController()
                        .navigate(LoginFragmentDirections.actionLoginFragmentToDashboardFragment(st.data))
                    is UiState.Error   -> b.status.text = st.message
                    is UiState.Loading -> b.status.text = "Loading..."
                    else -> {}
                }
            }
        }
    }
    override fun onDestroyView() { super.onDestroyView(); _b = null }
}