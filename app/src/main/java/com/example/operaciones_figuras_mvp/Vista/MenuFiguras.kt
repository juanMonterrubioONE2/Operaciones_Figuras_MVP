package com.example.operaciones_figuras_mvp.Vista

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity
import com.example.operaciones_figuras_mvp.R

class MenuFiguras : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu_figuras)

        val spinner = findViewById<Spinner>(R.id.spnOpcion)
        val boton = findViewById<Button>(R.id.btnIr)

        // Define menu options
        val opciones = arrayOf("Triangulo", "Rectangulo", "Circulo", "Trapecio")

        // Create adapter with proper Android resource
        val adaptador = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,  // Standard Android layout
            opciones
        )

        // Set dropdown layout
        adaptador.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adaptador

        // Button click handler
        boton.setOnClickListener {
            when (spinner.selectedItem.toString()) {
                "Triangulo" -> {
                    val intent = Intent(this, MainActivity::class.java)
                    startActivity(intent)
                }
                "Rectangulo" -> {
                    val intent = Intent(this, RectanguloVista::class.java)
                    startActivity(intent)
                }
                "Circulo" -> {
                    val intent = Intent(this, CirculoVista::class.java)
                    startActivity(intent)
                }
                "Trapecio" -> {
                    val intent = Intent(this, TrapecioVista::class.java)
                    startActivity(intent)
                }
            }
        }
    }
}