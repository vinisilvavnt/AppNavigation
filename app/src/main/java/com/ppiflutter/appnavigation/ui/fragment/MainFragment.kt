package com.ppiflutter.appnavigation.ui.fragment

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.net.toUri
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.ppiflutter.appnavigation.databinding.FragmentMainBinding

private const val NAME_SMS_BODY = "sms_body"

class MainFragment : Fragment() {

    private var _binding: FragmentMainBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentMainBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnSecondaryActivity.setOnClickListener { navigateToSecondaryFragment() }
        binding.btnSendSms.setOnClickListener { sendSms() }
    }

    private fun navigateToSecondaryFragment() {
        val editText = binding.edtUserInput.text
        val userText = if (!editText.isEmpty()) editText.toString() else ""

        val action = MainFragmentDirections.actionMainFragmentToSecondaryFragment(
            userText = userText
        )
        findNavController().navigate(action)
    }

    private fun sendSms() {
        val text = binding.edtUserInput.text.toString()
        if (!text.isEmpty()) {
            val intent = Intent(Intent.ACTION_SENDTO)
            intent.setData("smsto:$text".toUri())
            intent.putExtra(NAME_SMS_BODY, "some message to $text")
            startActivity(intent)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}