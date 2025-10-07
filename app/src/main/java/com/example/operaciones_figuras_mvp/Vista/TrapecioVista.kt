package com.example.operaciones_figuras_mvp.Vista

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.operaciones_figuras_mvp.Contrato.TrapecioContrato
import com.example.operaciones_figuras_mvp.Presentador.TrapecioPresentador
import com.example.operaciones_figuras_mvp.R

class TrapecioVista : AppCompatActivity(), TrapecioContrato.TrapecioVista {

    private lateinit var edtBaseMayor: EditText
    private lateinit var edtBaseMenor: EditText
    private lateinit var edtAltura: EditText
    private lateinit var edtLadoIzquierdo: EditText
    private lateinit var edtLadoDerecho: EditText
    private lateinit var btnArea: Button
    private lateinit var btnPerimetro: Button
    private lateinit var txtArea: TextView
    private lateinit var txtPerimetro: TextView

    private lateinit var presentador: TrapecioContrato.TrapecioPresentador

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_trapecio_vista) // Debe ir PRIMERO:cite[2]

        inicializarVistas()
        inicializarPresentador()
        configurarListeners()
    }

    private fun inicializarVistas() {
        edtBaseMayor = findViewById(R.id.edtBaseMayor)
        edtBaseMenor = findViewById(R.id.edtBaseMenor)
        edtAltura = findViewById(R.id.edtAltura)
        edtLadoIzquierdo = findViewById(R.id.edtLadoIzquierdo)
        edtLadoDerecho = findViewById(R.id.edtLadoDerecho)
        btnArea = findViewById(R.id.btnArea)
        btnPerimetro = findViewById(R.id.btnPerimetro)
        txtArea = findViewById(R.id.txtArea)
        txtPerimetro = findViewById(R.id.txtPerimetro)
    }

    private fun inicializarPresentador() {
        presentador = TrapecioPresentador(this)
    }

    private fun configurarListeners() {
        btnArea.setOnClickListener {
            val baseMayor = obtenerNumero(edtBaseMayor)
            val baseMenor = obtenerNumero(edtBaseMenor)
            val altura = obtenerNumero(edtAltura)

            if (baseMayor != null && baseMenor != null && altura != null) {
                presentador.calcularArea(baseMayor, baseMenor, altura)
            } else {
                showError("Faltan datos para calcular el área")
            }
        }

        btnPerimetro.setOnClickListener {
            val baseMayor = obtenerNumero(edtBaseMayor)
            val baseMenor = obtenerNumero(edtBaseMenor)
            val ladoIzquierdo = obtenerNumero(edtLadoIzquierdo)
            val ladoDerecho = obtenerNumero(edtLadoDerecho)

            if (baseMayor != null && baseMenor != null && ladoIzquierdo != null && ladoDerecho != null) {
                presentador.calcularPerimetro(baseMayor, baseMenor, ladoIzquierdo, ladoDerecho)
            } else {
                showError("Faltan datos para calcular el perímetro")
            }
        }
    }

    private fun obtenerNumero(editText: EditText): Float? {
        val texto = editText.text.toString()
        if (texto.isEmpty()) return null

        return try {
            texto.toFloat()
        } catch (e: NumberFormatException) {
            null
        }
    }

    override fun showArea(area: Float) {
        txtArea.text = "Área: ${String.format("%.2f", area)}"
        txtPerimetro.text = "Perímetro: "
    }

    override fun showPerimetro(perimetro: Float) {
        txtPerimetro.text = "Perímetro: ${String.format("%.2f", perimetro)}"
        txtArea.text = "Área: "
    }

    override fun showError(mensaje: String) {
        txtArea.text = mensaje
        txtPerimetro.text = mensaje
    }
}