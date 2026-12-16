package com.example.intentapp

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.TextView

class DetailActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val name = intent.getStringExtra(MainActivity.EXTRA_NAME).orEmpty()
        val nim = intent.getStringExtra(MainActivity.EXTRA_NIM).orEmpty()

        val result = TextView(this).apply {
            text = "Data diterima\n\nNama: $name\nNIM: $nim"
            textSize = 20f
            gravity = Gravity.CENTER_VERTICAL
            setPadding(32, 32, 32, 32)
        }
        setContentView(
            result,
            ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
            )
        )
    }
}
