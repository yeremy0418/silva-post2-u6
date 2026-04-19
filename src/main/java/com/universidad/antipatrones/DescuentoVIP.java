package com.universidad.antipatrones;

public class DescuentoVIP implements EstrategiaDescuento {
    @Override
    public double calcular(Pedido pedido) {
        double total = pedido.getTotal();
        double base = total > 1000 ? 0.35 : total > 500 ? 0.25 : 0.15;
        String promo = pedido.getCodigoPromo();

        if ("VIPEXTRA".equals(promo) && total > 1000) {
            return 0.45;
        }

        if (promo != null && promo.startsWith("VIP") && total > 500) {
            return base + 0.05;
        }

        return base;
    }

    @Override
    public String getNombre() {
        return "VIP";
    }
}