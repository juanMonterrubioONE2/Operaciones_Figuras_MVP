package com.example.operaciones_figuras_mvp.Contrato

interface TrapecioContrato {
    interface TrapecioVista {
        fun showArea(area: Float)
        fun showPerimetro(perimetro: Float)
        fun showError(mensaje: String)
    }

    interface TrapecioModelo {
        fun calcularArea(baseMayor: Float, baseMenor: Float, altura: Float): Float
        fun calcularPerimetro(baseMayor: Float, baseMenor: Float, ladoIzquierdo: Float, ladoDerecho: Float): Float
        fun validarDatosArea(baseMayor: Float, baseMenor: Float, altura: Float): Boolean
        fun validarDatosPerimetro(baseMayor: Float, baseMenor: Float, ladoIzquierdo: Float, ladoDerecho: Float): Boolean
    }

    interface TrapecioPresentador {
        fun calcularArea(baseMayor: Float, baseMenor: Float, altura: Float)
        fun calcularPerimetro(baseMayor: Float, baseMenor: Float, ladoIzquierdo: Float, ladoDerecho: Float)
    }
}