package com.daniel.jarvis

import android.content.Intent
import android.graphics.BitmapFactory
import android.os.Bundle
import android.speech.RecognizerIntent
import android.view.Gravity
import android.widget.Button
import android.widget.ImageView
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
        supportActionBar?.hide()
        val d = resources.displayMetrics.density

        val titulo = TextView(this)
        titulo.text = "J.A.R.V.I.S."
        titulo.textSize = 36f
        titulo.gravity = Gravity.CENTER

        // reduz fotos grandes para o app não travar
        val op = BitmapFactory.Options()
        op.inJustDecodeBounds = true
        BitmapFactory.decodeResource(resources, R.drawable.jarvis, op)
        op.inSampleSize = maxOf(1, maxOf(op.outWidth, op.outHeight) / 800)
        op.inJustDecodeBounds = false
        op.inScaled = false

        val foto = ImageView(this)
        foto.setImageBitmap(
            BitmapFactory.decodeResource(resources, R.drawable.jarvis, op)
        )
        foto.scaleType = ImageView.ScaleType.CENTER_CROP

        texto = TextView(this)
        texto.text = "Jarvis online"
        texto.textSize = 22f
        texto.gravity = Gravity.CENTER

        val botao = Button(this)
        botao.text = "Falar"
        botao.textSize = 22f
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
        tela.gravity = Gravity.CENTER
        tela.setPadding(48, 48, 48, 48)
        tela.addView(titulo)
        val tamanho = (240 * d).toInt()
        val margem = LinearLayout.LayoutParams(tamanho, tamanho)
        margem.setMargins(0, (24 * d).toInt(), 0, (24 * d).toInt())
        tela.addView(foto, margem)
        tela.addView(texto)
        tela.addView(botao, (200 * d).toInt(), (64 * d).toInt())
        setContentView(tela)
    }
}
