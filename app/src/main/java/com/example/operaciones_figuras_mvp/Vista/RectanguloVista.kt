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
import com.example.operaciones_figuras_mvp.Contrato.RectanguloContrato
import com.example.operaciones_figuras_mvp.Presentador.RectanguloPresentador
import com.example.operaciones_figuras_mvp.R

class RectanguloVista: AppCompatActivity(), RectanguloContrato.RectanguloVista {

    private val mensaje = "Error: Por favor verifica los datos ingresados"
    private lateinit var edtBase: EditText
    private lateinit var edtAltura: EditText
    private lateinit var btnArea: Button
    private lateinit var btnPerimetro: Button
    private lateinit var txtArea: TextView
    private lateinit var txtPerimetro: TextView
    //declaramos la instancia del presentador
    private lateinit var presentador: RectanguloContrato.RectanguloPresentador


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_rectangulo_vista)

//inicializamos los controles
        edtBase=findViewById<EditText>(R.id.txtBase)
        edtAltura=findViewById<EditText>(R.id.txtAltura)
        btnArea=findViewById<Button>(R.id.btnShowArea)
        btnPerimetro=findViewById<Button>(R.id.btnShowPerimetro)
        txtArea=findViewById<TextView>(R.id.txvArea)
        txtPerimetro=findViewById<TextView>(R.id.txvPerimetro)
        val btnRetorno = findViewById<Button>(R.id.btnRetorno)
        //inicializamos el presentador
        presentador= RectanguloPresentador(this)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        btnRetorno.setOnClickListener {
            val intent= Intent(this, MenuFiguras::class.java)
            startActivity(intent)
        }

        //configuramos el listener del boton para mostrar el area
        btnArea.setOnClickListener {
            val base=edtBase.text.toString().toFloat()
            val altura=edtAltura.text.toString().toFloat()
            presentador.CalcularArea(base,altura)
        }
        //configuramos el listener del boton para mostrar el perimetro
        btnPerimetro.setOnClickListener {
            val base=edtBase.text.toString().toFloat()
            val altura=edtAltura.text.toString().toFloat()
            presentador.CalcularPerimetro(base,altura)
        }
    }

    override fun showArea(area: Float) {
        txtArea.text=txtArea.text.toString()+area.toString()+" m2"
    }


    override fun showPerimetro(perimetro: Float) {
        txtPerimetro.text=txtPerimetro.text.toString()+perimetro.toString()+" m"
    }

    override fun showError() {
        txtArea.text=mensaje
        txtPerimetro.text=mensaje

        edtBase.error = "Verificar este campo"
        edtAltura.error = "Verificar este campo"
    }


}