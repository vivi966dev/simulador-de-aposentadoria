package com.example.simulador

import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.simulador.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        val items = listOf("masculino", "feminino")

        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, items)

        binding.spinnerGenero.adapter = adapter

        binding.buttonCalcular.setOnClickListener {
            val sexoSelecionado = binding.spinnerGenero.selectedItem as String
            val idadeStr = binding.editTextIdade.text.toString()

            if (idadeStr.isNotEmpty()) {
                val idade = idadeStr.toInt()
                if (idade < 0) {
                    binding.textViewResultado.text = "Idade inválida"
                } else {
                    val idadeMinima = if (sexoSelecionado.trim() == "masculino") 65 else 62
                    val resultado = maxOf(0, idadeMinima - idade)

                    if (resultado == 0) {
                        binding.textViewResultado.text =
                            "Você já atingiu a idade para se aposentar!"
                    } else {
                        binding.textViewResultado.text =
                            "Faltam $resultado anos para você se aposentar"
                    }
                }
            } else {
                binding.textViewResultado.text = "Informe uma idade"
            }
        }
    }
}



