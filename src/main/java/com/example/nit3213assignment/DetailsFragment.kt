package com.example.nit3213assignment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.navArgs
import com.example.nit3213assignment.databinding.FragmentDetailsBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class DetailsFragment : Fragment() {
    private var _b: FragmentDetailsBinding? = null
    private val b get() = _b!!
    private val args: DetailsFragmentArgs by navArgs()

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?) =
        FragmentDetailsBinding.inflate(i, c, false).also { _b = it }.root

    override fun onViewCreated(v: View, s: Bundle?) {
        val e = args.entity
        b.tvProp1.text = e.property1
        b.tvProp2.text = e.property2
        b.tvDesc.text  = e.description
    }
    override fun onDestroyView() { super.onDestroyView(); _b = null }
}