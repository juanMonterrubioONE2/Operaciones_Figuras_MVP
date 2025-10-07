package com.example.operaciones_figuras_mvp.Vista

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.operaciones_figuras_mvp.Contrato.CirculoContrato
import com.example.operaciones_figuras_mvp.Presentador.CirculoPresentador
import com.example.operaciones_figuras_mvp.R

class CirculoVista : AppCompatActivity(), CirculoContrato.CirculoVista {

    private lateinit var edtRadio: EditText
    private lateinit var btnArea: Button
    private lateinit var btnDiametro: Button
    private lateinit var txtArea: TextView
    private lateinit var txtDiametro: TextView

    private lateinit var presentador: CirculoContrato.CirculoPresentador

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_circulo_vista)

        inicializarVistas()
        presentador = CirculoPresentador(this)

        configurarListeners()
    }

    private fun inicializarVistas() {
        edtRadio = findViewById(R.id.edtRadio)
        btnArea = findViewById(R.id.btnArea)
        btnDiametro = findViewById(R.id.btnDiametro)
        txtArea = findViewById(R.id.txtArea)
        txtDiametro = findViewById(R.id.txtDiametro)
    }

    private fun configurarListeners() {
        btnArea.setOnClickListener {
            val radio = obtenerFloatSeguro(edtRadio)
            if (radio != null) {
                presentador.calcularArea(radio)
            } else {
                showError("Error: Ingrese un valor válido para el radio")
            }
        }

        btnDiametro.setOnClickListener {
            val radio = obtenerFloatSeguro(edtRadio)
            if (radio != null) {
                presentador.calcularDiametro(radio)
            } else {
                showError("Error: Ingrese un valor válido para el radio")
            }
        }
    }

    private fun obtenerFloatSeguro(editText: EditText): Float? {
        return try {
            editText.text.toString().toFloat()
        } catch (e: NumberFormatException) {
            null
        }
    }

    override fun showArea(area: Float) {
        txtArea.text = "Área: ${String.format("%.2f", area)} unidades²"
        limpiarErrores()
    }

    override fun showDiametro(diametro: Float) {
        txtDiametro.text = "Diámetro: ${String.format("%.2f", diametro)} unidades"
        limpiarErrores()
    }

    override fun showError(mensaje: String) {
        txtArea.text = mensaje
        txtDiametro.text = mensaje
        edtRadio.error = "Valor inválido"
    }

    private fun limpiarErrores() {
        edtRadio.error = null
    }
}