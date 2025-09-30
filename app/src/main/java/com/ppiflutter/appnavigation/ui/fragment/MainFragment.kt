package com.ppiflutter.appnavigation.ui.fragment

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.net.toUri
import androidx.fragment.app.Fragment
import com.ppiflutter.appnavigation.R
import com.ppiflutter.appnavigation.databinding.FragmentMainBinding
import com.ppiflutter.appnavigation.ui.utils.extraMain
import com.ppiflutter.appnavigation.ui.utils.transaction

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


        binding.btnSecondaryActivity.setOnClickListener {
            val editText = binding.edtUserInput.text
            val userText = if (!editText.isEmpty()) editText.toString() else ""

            val fragment = SecondaryFragment().apply {
                arguments = Bundle().apply {
                    putString(extraMain, userText)
                }
            }

            parentFragmentManager.transaction {
                addToBackStack("main")
                replace(R.id.container_activity, fragment)
            }
        }

        binding.btnSendSms.setOnClickListener {
            sendSms(binding.edtUserInput.text.toString())
        }
    }

    private fun sendSms(text: String) {
        if (!text.isEmpty()) {
            val intent = Intent(Intent.ACTION_SENDTO)
            intent.setData("smsto:$text".toUri())
            intent.putExtra("sms_body", "some message to $text")
            startActivity(intent)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}