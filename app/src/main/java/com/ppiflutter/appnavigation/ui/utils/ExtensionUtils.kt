package com.ppiflutter.appnavigation.ui.utils

import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.FragmentManager
import androidx.fragment.app.FragmentTransaction
import androidx.viewbinding.ViewBinding

const val extraMain = "TEXT_FROM_MAIN"

fun AppCompatActivity.applyInsets(binding: ViewBinding) {
    ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
        val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
        v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
        insets
    }
}

fun FragmentManager.transaction(
    transactionBlock: FragmentTransaction.() -> Unit
) {
    beginTransaction().apply {
        transactionBlock()
    }.commit()
}