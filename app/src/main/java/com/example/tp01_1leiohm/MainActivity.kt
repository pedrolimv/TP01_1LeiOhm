package com.example.tp01_1leiohm

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.EditText
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    private lateinit var calculaohm: CalculaOhm
    private lateinit var edtNum1: EditText
    private lateinit var edtNum2: EditText
    private lateinit var btnCalcular: Button
    private lateinit var btnLimpar: Button
    private lateinit var txtResultado: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        calculaohm = CalculaOhm()

        edtNum1 = findViewById(R.id.edtNum1)
        edtNum2 = findViewById(R.id.edtNum2)
        btnCalcular = findViewById(R.id.btnCalcular)
        btnLimpar = findViewById(R.id.btnLimpar)
        txtResultado = findViewById(R.id.txtResultado)

        btnCalcular.setOnClickListener {
            try {
                val num1 = edtNum1.text.toString().toDouble()
                val num2 = edtNum2.text.toString().toDouble()
                val resultado = calculaohm.calcularPrimeiraLei(num1, num2)
                txtResultado.text = "Tensão (V): $resultado V"
            } catch (e: NumberFormatException) {
                txtResultado.text = "Digite a tensão e a resistência."
            }
        }

        btnLimpar.setOnClickListener {
            edtNum1.text.clear()
            edtNum2.text.clear()
            txtResultado.text = ""
        }
    }
}