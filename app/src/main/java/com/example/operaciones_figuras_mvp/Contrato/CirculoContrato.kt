package com.example.operaciones_figuras_mvp.Contrato

interface CirculoContrato {
    interface CirculoVista {
        fun showArea(area: Float)
        fun showDiametro(diametro: Float)
        fun showError(mensaje: String)
    }

    interface CirculoModelo {
        fun calcularArea(radio: Float): Float
        fun calcularDiametro(radio: Float): Float
        fun validarCirculo(radio: Float): Boolean
    }

    interface CirculoPresentador {
        fun calcularArea(radio: Float)
        fun calcularDiametro(radio: Float)
        fun validarCirculo(radio: Float)
    }
}