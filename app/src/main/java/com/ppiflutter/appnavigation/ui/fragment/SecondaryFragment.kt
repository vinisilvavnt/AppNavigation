package com.ppiflutter.appnavigation.ui.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.ppiflutter.appnavigation.R
import com.ppiflutter.appnavigation.databinding.FragmentSecondaryBinding
import com.ppiflutter.appnavigation.ui.activity.utils.extraMain

class SecondaryFragment : Fragment() {

    private var _binding: FragmentSecondaryBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentSecondaryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val stringExtra = requireActivity().intent.getStringExtra(extraMain)
        if (stringExtra != null && !stringExtra.isEmpty()) {
            binding.txtExtraMain.text = stringExtra
        } else {
            binding.txtExtraMain.text = getString(R.string.secondary_default_text)
        }
    }
}