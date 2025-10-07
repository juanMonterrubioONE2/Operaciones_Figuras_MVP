package com.example.operaciones_figuras_mvp.Modelo

import com.example.operaciones_figuras_mvp.Contrato.CirculoContrato
import kotlin.math.PI

class CirculoModelo : CirculoContrato.CirculoModelo {

    override fun calcularArea(radio: Float): Float {
        return (PI * radio * radio).toFloat()
    }

    override fun calcularDiametro(radio: Float): Float {
        return 2 * radio
    }

    override fun validarCirculo(radio: Float): Boolean {
        return radio > 0
    }
}