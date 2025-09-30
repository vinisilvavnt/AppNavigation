package com.ppiflutter.appnavigation.activity

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.ppiflutter.appnavigation.activity.utils.applyInsets
import com.ppiflutter.appnavigation.activity.utils.extraMain
import com.ppiflutter.appnavigation.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var bindind: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        bindind = ActivityMainBinding.inflate(layoutInflater)
        setContentView(bindind.root)
        applyInsets(bindind)

        bindind.btnSecondaryActivity.setOnClickListener {
            val intent = Intent(this, SecondaryActivity::class.java)
            intent.putExtra(extraMain, "Hello, World!")
            startActivity(intent)
        }
    }
}