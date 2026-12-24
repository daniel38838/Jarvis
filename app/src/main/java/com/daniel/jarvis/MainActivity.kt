package com.daniel.jarvis

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val texto = TextView(this)
        texto.text = "Jarvis online"
        texto.textSize = 28f
        texto.setPadding(48, 96, 48, 48)
        setContentView(texto)
    }
}
