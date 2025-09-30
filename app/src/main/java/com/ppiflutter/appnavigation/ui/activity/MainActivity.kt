package com.ppiflutter.appnavigation.ui.activity

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.ppiflutter.appnavigation.databinding.ActivityMainBinding
import com.ppiflutter.appnavigation.ui.fragment.MainFragment
import com.ppiflutter.appnavigation.ui.utils.applyInsets
import com.ppiflutter.appnavigation.ui.utils.transaction

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applyInsets(binding)

        supportFragmentManager.transaction {
            add(binding.containerActivity.id, MainFragment(), "main")
        }
    }
}