package com.example.operaciones_figuras_mvp.Presentador

import com.example.operaciones_figuras_mvp.Contrato.RectanguloContrato
import com.example.operaciones_figuras_mvp.Modelo.RectanguloModelo

class RectanguloPresentador (private var vista: RectanguloContrato.RectanguloVista):RectanguloContrato.RectanguloPresentador{

    private var modelo: RectanguloContrato.RectanguloModelo= RectanguloModelo()
    override fun CalcularArea(base: Float, altura: Float) {
        if (modelo.ValidarRectangulo(base, altura)) {
            val area = modelo.CalcularArea(base, altura)
            vista.showArea(area)
        } else {
            vista.showError()
        }
    }

    override fun CalcularPerimetro(base: Float, altura: Float) {
        if (modelo.ValidarRectangulo(base, altura)) {
            val perimetro = modelo.CalcularPerimetro(base, altura)
            vista.showPerimetro(perimetro)
        } else {
            vista.showError()
        }
    }

    override fun ValidarRectangulo(base: Float, altura: Float) {
        if (!modelo.ValidarRectangulo(base, altura)) {
            vista.showError()
        }
    }
}