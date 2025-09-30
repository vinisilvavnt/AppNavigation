package com.ppiflutter.appnavigation.ui.activity

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.ppiflutter.appnavigation.R
import com.ppiflutter.appnavigation.databinding.ActivitySecondaryBinding
import com.ppiflutter.appnavigation.ui.activity.utils.applyInsets
import com.ppiflutter.appnavigation.ui.activity.utils.extraMain

class SecondaryActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySecondaryBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivitySecondaryBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applyInsets(binding)

        val stringExtra = intent.getStringExtra(extraMain)
        if (stringExtra != null && !stringExtra.isEmpty()) {
            binding.txtExtraMain.text = stringExtra
        } else {
            binding.txtExtraMain.text = getString(R.string.secondary_default_text)
        }
    }
}