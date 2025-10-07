package com.example.operaciones_figuras_mvp.Modelo

import com.example.operaciones_figuras_mvp.Contrato.TrapecioContrato

class TrapecioModelo : TrapecioContrato.TrapecioModelo {

    override fun calcularArea(baseMayor: Float, baseMenor: Float, altura: Float): Float {
        return ((baseMayor + baseMenor) * altura) / 2
    }

    override fun calcularPerimetro(baseMayor: Float, baseMenor: Float, ladoIzquierdo: Float, ladoDerecho: Float): Float {
        return baseMayor + baseMenor + ladoIzquierdo + ladoDerecho
    }

    override fun validarDatosArea(baseMayor: Float, baseMenor: Float, altura: Float): Boolean {
        return baseMayor > 0 && baseMenor > 0 && altura > 0 && baseMayor >= baseMenor
    }

    override fun validarDatosPerimetro(baseMayor: Float, baseMenor: Float, ladoIzquierdo: Float, ladoDerecho: Float): Boolean {
        return baseMayor > 0 && baseMenor > 0 && ladoIzquierdo > 0 && ladoDerecho > 0 && baseMayor >= baseMenor
    }
}