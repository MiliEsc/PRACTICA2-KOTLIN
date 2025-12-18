package com.example.practica2

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.time.LocalDate
import java.time.Period
import java.time.format.DateTimeFormatter


import com.example.practica2.databinding.ActivitySecondBinding


class SecondActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySecondBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        binding = ActivitySecondBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val fechaTexto = intent.getStringExtra("FECHA_NACIMIENTO")

        if (fechaTexto != null) {

            val formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy")

            val fechaNacimiento = LocalDate.parse(fechaTexto, formatter)
            val fechaActual = LocalDate.now()

            val periodo = Period.between(fechaNacimiento, fechaActual)

            binding.tvFechaRecibida.text =
                "Edad calculada:\n\n${periodo.years} años, ${periodo.months} meses y ${periodo.days} días"
        }
    }
}