package com.example.operaciones_figuras_mvp.Modelo

import com.example.operaciones_figuras_mvp.Contrato.RectanguloContrato
import com.example.operaciones_figuras_mvp.Contrato.TrianguloContrato
import kotlin.math.sqrt

class RectanguloModelo: RectanguloContrato.RectanguloModelo {
    override fun CalcularArea(base: Float, altura: Float): Float {
        return base * altura
    }

    override fun CalcularPerimetro(base: Float, altura: Float): Float {
        return 2 * (base + altura)

    }

    override fun ValidarRectangulo(base: Float, altura: Float): Boolean {
        if(base!=altura)
            return true
        else
            return false
    }
}