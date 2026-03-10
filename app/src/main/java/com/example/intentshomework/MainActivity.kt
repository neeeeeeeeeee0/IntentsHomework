package com.example.intentshomework

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val input = findViewById<EditText>(R.id.myInput)

        val btnOpen = findViewById<Button>(R.id.btnOpenSecond)
        val btnCall = findViewById<Button>(R.id.btnCall)
        val btnShare = findViewById<Button>(R.id.btnShare)


        btnOpen.setOnClickListener {
            val text = input.text.toString()

            if (text.isEmpty()) {
                input.error = "Напишите что-нибудь!"
            } else {

                val intent = Intent(this, SecondActivity::class.java)
                intent.putExtra("MY_KEY", text)
                startActivity(intent)
            }
        }


        btnCall.setOnClickListener {
            val phone = input.text.toString()


            if (phone.isEmpty()) {
                input.error = "Введите номер"
            } else if (!phone.matches(Regex("^[+]?[0-9]{5,15}$"))) {
                input.error = "Введите корректный номер телефона (5-15 цифр, опционально '+')"
            }
            else {
                val intent = Intent(Intent.ACTION_DIAL)
                intent.data = Uri.parse("tel:$phone")

                if (intent.resolveActivity(packageManager) != null) {
                    startActivity(intent)
                } else {
                    Toast.makeText(this, "Не найдено приложение для звонков", Toast.LENGTH_SHORT).show()
                }
            }
        }


        btnShare.setOnClickListener {
            val text = input.text.toString()

            if (text.isEmpty()) {
                input.error = "Нечем делиться"

                Toast.makeText(this, "Пожалуйста, введите текст для отправки", Toast.LENGTH_SHORT).show()
            } else {
                val sendIntent = Intent().apply {
                    action = Intent.ACTION_SEND
                    putExtra(Intent.EXTRA_TEXT, text)
                    type = "text/plain"
                }

                val shareIntent = Intent.createChooser(sendIntent, "Поделиться через...")

                if (shareIntent.resolveActivity(packageManager) != null) {
                    startActivity(shareIntent)
                } else {
                    Toast.makeText(this, "Не найдено приложение для обмена", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}
