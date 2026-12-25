package com.daniel.jarvis

import android.content.Intent
import android.os.Bundle
import android.speech.RecognizerIntent
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var texto: TextView

    private val ouvir = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { resposta ->
        val frase = resposta.data
            ?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
            ?.firstOrNull()
        texto.text = if (frase != null) "Você disse: $frase"
            else "Não entendi, tente de novo"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        texto = TextView(this)
        texto.text = "Jarvis online"
        texto.textSize = 28f

        val botao = Button(this)
        botao.text = "Falar"
        botao.setOnClickListener {
            val pedido = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH)
            pedido.putExtra(
                RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                RecognizerIntent.LANGUAGE_MODEL_FREE_FORM
            )
            pedido.putExtra(RecognizerIntent.EXTRA_LANGUAGE, "pt-BR")
            try {
                ouvir.launch(pedido)
            } catch (e: Exception) {
                texto.text = "Não achei o reconhecimento de voz"
            }
        }

        val tela = LinearLayout(this)
        tela.orientation = LinearLayout.VERTICAL
        tela.setPadding(48, 96, 48, 48)
        tela.addView(texto)
        tela.addView(botao)
        setContentView(tela)
    }
}
