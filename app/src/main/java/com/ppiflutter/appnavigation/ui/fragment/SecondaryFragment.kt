package com.ppiflutter.appnavigation.ui.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.addCallback
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.ppiflutter.appnavigation.R
import com.ppiflutter.appnavigation.databinding.FragmentSecondaryBinding

private const val KEY_USER_TEXT = "userText"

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

        binding.txtExtraMain.text =
            arguments
                ?.getString(KEY_USER_TEXT) // if args, then try the args key
                ?.ifEmpty { getString(R.string.secondary_default_text) } // if key is empty, then use default string
                ?: "" // if this call ends up being null, then use an empty string

        requireActivity().onBackPressedDispatcher.addCallback(this) {
            findNavController().navigateUp()
        }
    }
}