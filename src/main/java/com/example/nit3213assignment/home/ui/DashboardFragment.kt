package com.example.nit3213assignment.home.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.nit3213assignment.databinding.FragmentDashboardBinding
import com.example.nit3213assignment.home.common.UiState
import com.example.nit3213assignment.home.ui.recyclerview.EntityAdapter
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@AndroidEntryPoint
class DashboardFragment : Fragment() {
    private var _b: FragmentDashboardBinding? = null
    private val b get() = _b!!
    private val vm: DashboardViewModel by viewModels()
    private val args: DashboardFragmentArgs by navArgs()

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?) =
        FragmentDashboardBinding.inflate(i, c, false).also { _b = it }.root

    override fun onViewCreated(v: View, s: Bundle?) {
        val adapter = EntityAdapter { e ->
            findNavController().navigate(
                DashboardFragmentDirections.actionDashboardFragmentToDetailsFragment(e)
            )
        }
        b.recycler.adapter = adapter
        vm.load(args.keypass)

        viewLifecycleOwner.lifecycleScope.launch {
            vm.entities.collectLatest { st ->
                when (st) {
                    is UiState.Success -> adapter.submitList(st.data)
                    is UiState.Error   -> b.status.text = st.message
                    is UiState.Loading -> b.status.text = "Loading..."
                    else -> {}
                }
            }
        }
    }
    override fun onDestroyView() { super.onDestroyView(); _b = null }
}