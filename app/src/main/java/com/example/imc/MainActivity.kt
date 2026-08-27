package com.example.imc

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.imc.databinding.ActivityMainBinding
import kotlin.math.pow
import kotlin.toString

class MainActivity : AppCompatActivity() {


    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.btCalc.setOnClickListener {
            calcularIMC()
        }

    }



    private fun calcularIMC(){
        val peso = binding.EditPeso.text.toString().toFloatOrNull()
        val altura = binding.Editaltura.text.toString().toFloatOrNull()

        if (peso != null && altura != null && altura > 0 ) {
            val imc = peso / (altura).pow(n = 2)
            val imcResultado = String.format("%.2f", imc)

            val imcCategoria = when {
                imc < 18.5 -> "Abaixo do peso"
                imc < 24.9 -> "peso normal"
                imc < 29.9 -> "Sobrepeso"
                imc < 34.9 -> "obesidade Grau I"
                imc < 40.0 -> "Obesidade Grau II"

                else -> "obesidade grau III"
            }

            binding.txtResultado.text = "IMC: $imcResultado\nCategoria: $imcCategoria"

        }else{

            binding.txtResultado.text = "Entrada invalida"



        }
    }
}