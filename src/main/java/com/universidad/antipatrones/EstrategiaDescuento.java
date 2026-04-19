package com.universidad.antipatrones;

// Interfaz del patron Strategy para calculo de descuentos
public interface EstrategiaDescuento {
    double calcular(Pedido pedido);

    String getNombre();
}