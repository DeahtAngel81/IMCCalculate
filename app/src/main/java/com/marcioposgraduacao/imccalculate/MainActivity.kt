package com.marcioposgraduacao.imccalculate

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.text.DecimalFormat
import kotlin.math.pow

class MainActivity : AppCompatActivity() {

    private lateinit var etPeso: EditText
    private lateinit var etAltura: EditText
    private lateinit var tvResultado: TextView
    private lateinit var btCalcular: Button
    private lateinit var btlimpar: Button


    override fun onCreate(savedInstanceState: Bundle?) {
        println("Iniciando o onCreate()")
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        etPeso = findViewById(R.id.etPeso)
        etAltura = findViewById(R.id.etAltura)
        tvResultado = findViewById(R.id.tvResultado)
        btCalcular = findViewById(R.id.btCalcular)
        btlimpar = findViewById(R.id.btLimpar)

        btCalcular.setOnClickListener {
            btCalcularOnClick()
        }
        btlimpar.setOnClickListener {
            btLimparOnCLick()
        }

        btCalcular.setOnLongClickListener {
            Toast.makeText(
                this,
                "Botão para Calcular o IMC",
                Toast.LENGTH_LONG
            ).show()

            true
        }
    }

    private fun btLimparOnCLick() {
        etPeso.setText("")
        etAltura.setText("")

        tvResultado.text = "0.0"

        etPeso.requestFocus()
    }//Fim btlimparOnClick
    private fun btCalcularOnClick() {
        //entrada
        val pesoStr = etPeso.text.toString()
        val alturaStr = etAltura.text.toString()

        val peso = pesoStr.toDoubleOrNull()
        val altura = alturaStr.toDoubleOrNull()

        if (peso == null) {
            etPeso.error = "Esse campo deve ser Preenchido"
            return
        }
        if (altura == null) {
            etAltura.error = "Altura deve ser informada"
            return
        }
        if (altura == 0.0 ) {
            etAltura.error = "Sua Altura deve ser diferente de 0"
            return
        }

        //processamento
        val imc = peso / altura.pow(2)

        //saida
        tvResultado.text = "%.2f".format(imc)

    }//fim btCalcularOnClick

}//fim da Main Activity


