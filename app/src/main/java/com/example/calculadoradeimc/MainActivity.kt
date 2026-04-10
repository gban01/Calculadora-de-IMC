package com.example.calculadoradeimc


import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var editPeso: EditText
    private lateinit var editAltura: EditText
    private lateinit var textResultado: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        editPeso = findViewById(R.id.editPeso)
        editAltura = findViewById(R.id.editAltura)
        textResultado = findViewById(R.id.textResultado)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun calcularIMC(view: View) {
        val pesoStr = editPeso.text.toString()
        val alturaStr = editAltura.text.toString()

        // Validação: Campos vazios
        if (pesoStr.isEmpty() || alturaStr.isEmpty()) {
            textResultado.text = "Por favor, preencha todos os campos."
            return
        }

        val peso = pesoStr.toDouble()
        val altura = alturaStr.toDouble()

        // Validação: Divisão por zero ou altura inválida
        if (altura <= 0) {
            textResultado.text = "A altura deve ser maior que zero."
            return
        }

        // Lógica do IMC
        val imc = peso / (altura * altura)

        // Classificação do resultado
        val classificacao = when {
            imc < 18.5 -> "Abaixo do peso"
            imc < 25.0 -> "Peso normal"
            imc < 30.0 -> "Sobrepeso"
            else -> "Obesidade"
        }

        // Exibição formatada
        textResultado.text = "Seu IMC é: ${String.format("%.2f", imc)}\nStatus: $classificacao"
    }
}