package com.example.operaciones_figuras_mvp.Presentador

import com.example.operaciones_figuras_mvp.Contrato.CirculoContrato
import com.example.operaciones_figuras_mvp.Modelo.CirculoModelo

class CirculoPresentador(private val vista: CirculoContrato.CirculoVista) :
    CirculoContrato.CirculoPresentador {

    private val modelo: CirculoContrato.CirculoModelo = CirculoModelo()

    override fun calcularArea(radio: Float) {
        if (modelo.validarCirculo(radio)) {
            val area = modelo.calcularArea(radio)
            vista.showArea(area)
        } else {
            vista.showError("Error: El radio debe ser mayor a cero")
        }
    }

    override fun calcularDiametro(radio: Float) {
        if (modelo.validarCirculo(radio)) {
            val diametro = modelo.calcularDiametro(radio)
            vista.showDiametro(diametro)
        } else {
            vista.showError("Error: El radio debe ser mayor a cero")
        }
    }

    override fun validarCirculo(radio: Float) {
        if (!modelo.validarCirculo(radio)) {
            vista.showError("Error: El radio debe ser mayor a cero")
        }
    }
}