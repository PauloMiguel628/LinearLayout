package com.example.linearlayout

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Aqui conectamos o Kotlin ao layout XML do Exercício 1

       //setContentView(R.layout.activity_main)
        setContentView(R.layout.activity_seguros)
    }
}