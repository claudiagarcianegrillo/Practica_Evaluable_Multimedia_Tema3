package com.example.practicaevaluabletema3claudia

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.practicaevaluabletema3claudia.databinding.ActivityMaquillajeBinding

class MaquillajeActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMaquillajeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        //Inflamos el layout con Binding y los 2 fragments se van a cargar solos
        binding = ActivityMaquillajeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        //El botón volver cierra este activity y nos lleva al activity principal
        binding.btnVolver.setOnClickListener {
            finish()
        }
    }
}