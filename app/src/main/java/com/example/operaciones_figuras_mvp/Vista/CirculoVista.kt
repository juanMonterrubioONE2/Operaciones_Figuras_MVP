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
import com.example.operaciones_figuras_mvp.Contrato.CirculoContrato
import com.example.operaciones_figuras_mvp.Presentador.CirculoPresentador
import com.example.operaciones_figuras_mvp.R

class CirculoVista : AppCompatActivity(), CirculoContrato.CirculoVista {

    private lateinit var txtArea: TextView
    private lateinit var txtDiametro: TextView
    private lateinit var presentador: CirculoContrato.CirculoPresentador

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_circulo_vista)

        // Inicializamos los componentes
        val edtRadio = findViewById<EditText>(R.id.edtRadio)
        val btnArea = findViewById<Button>(R.id.btnArea)
        val btnDiametro = findViewById<Button>(R.id.btnDiametro)
        txtArea = findViewById<TextView>(R.id.txtArea)
        txtDiametro = findViewById<TextView>(R.id.txtDiametro)
        val btnRetorno = findViewById<Button>(R.id.btnRetorno)

        // Inicializamos al presentador
        presentador = CirculoPresentador(this)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        btnArea.setOnClickListener {
            val radio = edtRadio.text.toString().toFloatOrNull()
            if (radio != null) {
                presentador.calcularArea(radio)
            } else {
                showError("Error: Ingrese un valor válido para el radio")
            }
        }

        btnDiametro.setOnClickListener {
            val radio = edtRadio.text.toString().toFloatOrNull()
            if (radio != null) {
                presentador.calcularDiametro(radio)
            } else {
                showError("Error: Ingrese un valor válido para el radio")
            }
        }

        btnRetorno.setOnClickListener {
            val intent = Intent(this, MenuFiguras::class.java)
            startActivity(intent)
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
        val edtRadio = findViewById<EditText>(R.id.edtRadio)
        edtRadio.error = "Valor inválido"
    }

    private fun limpiarErrores() {
        val edtRadio = findViewById<EditText>(R.id.edtRadio)
        edtRadio.error = null
    }
}