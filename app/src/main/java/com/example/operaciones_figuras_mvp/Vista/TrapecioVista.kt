package com.example.operaciones_figuras_mvp.Vista

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.operaciones_figuras_mvp.Contrato.TrapecioContrato
import com.example.operaciones_figuras_mvp.Presentador.TrapecioPresentador
import com.example.operaciones_figuras_mvp.R

class TrapecioVista : AppCompatActivity(), TrapecioContrato.TrapecioVista {

    private lateinit var txtArea: TextView
    private lateinit var txtPerimetro: TextView
    private lateinit var presentador: TrapecioContrato.TrapecioPresentador

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_trapecio_vista)

        // Inicializamos los componentes
        val edtBaseMayor = findViewById<EditText>(R.id.edtBaseMayor)
        val edtBaseMenor = findViewById<EditText>(R.id.edtBaseMenor)
        val edtAltura = findViewById<EditText>(R.id.edtAltura)
        val edtLadoIzquierdo = findViewById<EditText>(R.id.edtLadoIzquierdo)
        val edtLadoDerecho = findViewById<EditText>(R.id.edtLadoDerecho)
        val btnArea = findViewById<Button>(R.id.btnArea)
        val btnPerimetro = findViewById<Button>(R.id.btnPerimetro)
        txtArea = findViewById<TextView>(R.id.txtArea)
        txtPerimetro = findViewById<TextView>(R.id.txtPerimetro)
        val btnRetorno = findViewById<Button>(R.id.btnRetorno)

        // Inicializamos al presentador
        presentador = TrapecioPresentador(this)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        btnArea.setOnClickListener {
            val baseMayor = edtBaseMayor.text.toString().toFloatOrNull()
            val baseMenor = edtBaseMenor.text.toString().toFloatOrNull()
            val altura = edtAltura.text.toString().toFloatOrNull()

            if (baseMayor != null && baseMenor != null && altura != null) {
                presentador.calcularArea(baseMayor, baseMenor, altura)
            } else {
                showError("Faltan datos para calcular el área")
            }
        }

        btnPerimetro.setOnClickListener {
            val baseMayor = edtBaseMayor.text.toString().toFloatOrNull()
            val baseMenor = edtBaseMenor.text.toString().toFloatOrNull()
            val ladoIzquierdo = edtLadoIzquierdo.text.toString().toFloatOrNull()
            val ladoDerecho = edtLadoDerecho.text.toString().toFloatOrNull()

            if (baseMayor != null && baseMenor != null && ladoIzquierdo != null && ladoDerecho != null) {
                presentador.calcularPerimetro(baseMayor, baseMenor, ladoIzquierdo, ladoDerecho)
            } else {
                showError("Faltan datos para calcular el perímetro")
            }
        }

        btnRetorno.setOnClickListener {
            val intent = Intent(this, MenuFiguras::class.java)
            startActivity(intent)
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