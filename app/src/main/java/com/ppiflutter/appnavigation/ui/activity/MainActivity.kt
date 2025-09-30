package com.ppiflutter.appnavigation.ui.activity

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.ppiflutter.appnavigation.databinding.ActivityMainBinding
import com.ppiflutter.appnavigation.ui.activity.utils.applyInsets
import com.ppiflutter.appnavigation.ui.fragment.MainFragment

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applyInsets(binding)

        supportFragmentManager.beginTransaction().apply {
            add(binding.containerActivity.id, MainFragment())
        }.commit()
    }
}