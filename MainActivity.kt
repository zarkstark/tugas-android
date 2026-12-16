package com.example.intentapp

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val nameInput = EditText(this).apply {
            hint = "Nama"
            isSingleLine = true
        }
        val nimInput = EditText(this).apply {
            hint = "NIM"
            isSingleLine = true
        }
        val sendButton = Button(this).apply {
            text = "Kirim data"
        }

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 32, 32, 32)
            addView(nameInput, ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT)
            addView(nimInput, ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT)
            addView(sendButton, ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT)
        }
        setContentView(layout)

        sendButton.setOnClickListener {
            val name = nameInput.text.toString().trim()
            val nim = nimInput.text.toString().trim()

            if (name.isEmpty() || nim.isEmpty()) {
                Toast.makeText(this, "Nama dan NIM harus diisi", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val intent = Intent(this, DetailActivity::class.java).apply {
                putExtra(EXTRA_NAME, name)
                putExtra(EXTRA_NIM, nim)
            }
            startActivity(intent)
        }
    }

    companion object {
        const val EXTRA_NAME = "com.example.intentapp.EXTRA_NAME"
        const val EXTRA_NIM = "com.example.intentapp.EXTRA_NIM"
    }
}