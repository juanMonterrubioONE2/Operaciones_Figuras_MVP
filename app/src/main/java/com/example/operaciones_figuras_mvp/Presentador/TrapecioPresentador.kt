package com.example.operaciones_figuras_mvp.Presentador

import com.example.operaciones_figuras_mvp.Contrato.TrapecioContrato
import com.example.operaciones_figuras_mvp.Modelo.TrapecioModelo

class TrapecioPresentador(private val vista: TrapecioContrato.TrapecioVista) :
    TrapecioContrato.TrapecioPresentador {

    private val modelo: TrapecioContrato.TrapecioModelo = TrapecioModelo()

    override fun calcularArea(baseMayor: Float, baseMenor: Float, altura: Float) {
        if (modelo.validarDatosArea(baseMayor, baseMenor, altura)) {
            val area = modelo.calcularArea(baseMayor, baseMenor, altura)
            vista.showArea(area)
        } else {
            vista.showError("Error: Verifique que:\n- Base mayor ≥ Base menor\n- Todos los valores sean positivos")
        }
    }

    override fun calcularPerimetro(baseMayor: Float, baseMenor: Float, ladoIzquierdo: Float, ladoDerecho: Float) {
        if (modelo.validarDatosPerimetro(baseMayor, baseMenor, ladoIzquierdo, ladoDerecho)) {
            val perimetro = modelo.calcularPerimetro(baseMayor, baseMenor, ladoIzquierdo, ladoDerecho)
            vista.showPerimetro(perimetro)
        } else {
            vista.showError("Error: Verifique que:\n- Base mayor ≥ Base menor\n- Todos los valores sean positivos")
        }
    }
}