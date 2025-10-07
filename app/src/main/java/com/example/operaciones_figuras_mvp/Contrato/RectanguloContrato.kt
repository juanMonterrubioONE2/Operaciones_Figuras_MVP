package com.example.operaciones_figuras_mvp.Contrato

interface RectanguloContrato {
    interface RectanguloVista {
        fun showArea(area: Float)
        fun showPerimetro(perimetro: Float)
        fun showError()
    }

    interface RectanguloModelo {
        fun CalcularArea(base: Float, altura: Float): Float
        fun CalcularPerimetro(base: Float, altura: Float): Float
        fun ValidarRectangulo(base: Float, altura: Float): Boolean
    }

    interface RectanguloPresentador {
        fun CalcularArea(base: Float, altura: Float)
        fun CalcularPerimetro(base: Float, altura: Float)
        fun ValidarRectangulo(base: Float, altura: Float)
    }
}