package com.example.calculadora

import android.media.MediaPlayer
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.view.animation.Animation
import android.view.animation.ScaleAnimation
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.text.DecimalFormat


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

        val imgBob = findViewById<ImageView>(R.id.imgBob)
        val imgStuart = findViewById<ImageView>(R.id.imgStuart)
        //minuns
        val btnBob = findViewById<Button>(R.id.btnBob)
        val btnStuart = findViewById<Button>(R.id.btnStuart)

        fun mostrarImagemComSom(imagemResId: Int, audioResId: Int) {

            val mediaPlayer = MediaPlayer.create(this, audioResId)
            mediaPlayer.start()

            imgBob.setImageResource(imagemResId)
            imgBob.visibility = View.VISIBLE
            imgBob.bringToFront()

            val zoomIn = ScaleAnimation(
                0f, 1f,
                0f, 1f,
                Animation.RELATIVE_TO_SELF, 0.5f,
                Animation.RELATIVE_TO_SELF, 0.5f
            )
            zoomIn.duration = 400
            zoomIn.fillAfter = true

            imgBob.startAnimation(zoomIn)

            Handler(Looper.getMainLooper()).postDelayed({

                val zoomOut = ScaleAnimation(
                    1f, 0f,
                    1f, 0f,
                    Animation.RELATIVE_TO_SELF, 0.5f,
                    Animation.RELATIVE_TO_SELF, 0.5f
                )
                zoomOut.duration = 400
                zoomOut.fillAfter = true

                imgBob.startAnimation(zoomOut)

                Handler(Looper.getMainLooper()).postDelayed({
                    imgBob.visibility = View.GONE
                    mediaPlayer.release()
                }, 400)

            }, 4500)
        }









        //Visor
        val textResultado = findViewById<TextView>(R.id.textResultado)

        //Botao Funcao
        val btnIgual = findViewById<Button>(R.id.btnIgual)
        val btnAC = findViewById<Button>(R.id.btnAC)
        val btnVirgula = findViewById<Button>(R.id.btnVirgula)

        //Operadores
        val bntMais = findViewById<Button>(R.id.btnMais)
        val btnMenos = findViewById<Button>(R.id.btnMenos)
        val btnMultiplicar = findViewById<Button>(R.id.btnMultiplicar)
        val btnDividir = findViewById<Button>(R.id.btnDividir)

        //Botao numericos
        val btn0 = findViewById<Button>(R.id.btn0)
        val btn1 = findViewById<Button>(R.id.btn1)
        val btn2 = findViewById<Button>(R.id.btn2)
        val btn3 = findViewById<Button>(R.id.btn3)
        val btn4 = findViewById<Button>(R.id.btn4)
        val btn5 = findViewById<Button>(R.id.btn5)
        val btn6 = findViewById<Button>(R.id.btn6)
        val btn7 = findViewById<Button>(R.id.btn7)
        val btn8 = findViewById<Button>(R.id.btn8)
        val btn9 = findViewById<Button>(R.id.btn9)


        val formato = DecimalFormat("#.########")





        var numeroAtual = ""
        var numero1 = 0.0
        var operador = ""


        fun limparTudo() {
            numeroAtual = ""
            numero1 = 0.0
            operador = ""
            textResultado.text = "0"


        }

        fun adicionarNumero(numero: String) {
            numeroAtual += numero
            textResultado.text = numeroAtual.replace(".", ",")
        }

        fun adicionarVirgula() {
            if (!numeroAtual.contains(".")) {
                if (numeroAtual.isEmpty()) {
                    numeroAtual = "0."
                } else {
                    numeroAtual += "."
                }
                textResultado.text = numeroAtual.replace(".", ",")
            }
        }

        fun calcular() {

            if (numeroAtual.isEmpty()) return

            val numero2 = numeroAtual.toDouble()
            var resultado = 0.0

            when (operador) {
                "+" -> resultado = numero1 + numero2
                "-" -> resultado = numero1 - numero2
                "×" -> resultado = numero1 * numero2
                "÷" -> {
                    if (numero2 != 0.0) {
                        resultado = numero1 / numero2
                    } else {
                        textResultado.text = "Erro"
                        return
                    }
                }
            }

            // Remove infinito e limita casas decimais
            val resultadoFormatado = formato.format(resultado)

            //Remove .0 automaticamente se for inteiro
            val textoResultado = if (resultadoFormatado.endsWith(".0")) {
                resultadoFormatado.dropLast(2)
            } else {
                resultadoFormatado
            }

            textResultado.text = textoResultado.replace(".", ",")
            numeroAtual = textoResultado
            operador = ""
        }

        fun selecionarOperador(op: String) {

            if (numeroAtual.isEmpty()) return

            if (operador.isNotEmpty()) {
                calcular()
            }

            numero1 = numeroAtual.toDouble()
            operador = op
            numeroAtual = ""
        }



        btn0.setOnClickListener { adicionarNumero("0") }
        btn1.setOnClickListener { adicionarNumero("1") }
        btn2.setOnClickListener { adicionarNumero("2") }
        btn3.setOnClickListener { adicionarNumero("3") }
        btn4.setOnClickListener { adicionarNumero("4") }
        btn5.setOnClickListener { adicionarNumero("5") }
        btn6.setOnClickListener { adicionarNumero("6") }
        btn7.setOnClickListener { adicionarNumero("7") }
        btn8.setOnClickListener { adicionarNumero("8") }
        btn9.setOnClickListener { adicionarNumero("9") }


        btnVirgula.setOnClickListener { adicionarVirgula() }

        btnIgual.setOnClickListener { calcular() }
        btnAC.setOnClickListener { limparTudo() }


        bntMais.setOnClickListener { selecionarOperador("+") }
        btnMenos.setOnClickListener { selecionarOperador("-") }
        btnMultiplicar.setOnClickListener { selecionarOperador("×") }
        btnDividir.setOnClickListener { selecionarOperador("÷") }

        btnBob.setOnClickListener { mostrarImagemComSom(R.drawable.bob, R.raw.bob) }
        btnStuart.setOnClickListener { mostrarImagemComSom(R.drawable.stuart, R.raw.bob_intro) }





    }
}