package com.ppiflutter.appnavigation.activity

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.ppiflutter.appnavigation.R
import com.ppiflutter.appnavigation.activity.utils.applyInsets
import com.ppiflutter.appnavigation.activity.utils.extraMain
import com.ppiflutter.appnavigation.databinding.ActivitySecondaryBinding

class SecondaryActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySecondaryBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivitySecondaryBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applyInsets(binding)

        if (intent.extras != null) binding.txtExtraMain.text = intent.getStringExtra(extraMain)
        else binding.txtExtraMain.text = getString(R.string.secondary_default_text)
    }
}