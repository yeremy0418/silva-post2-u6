package com.universidad.antipatrones;

public class ProcesadorPedidos {
    private final EstrategiaDescuento estrategiaVIP = new DescuentoVIP();
    private final EstrategiaDescuento estrategiaPremium = new DescuentoPremium();
    private final EstrategiaDescuento estrategiaEstandar = new DescuentoEstandar();

    public void procesarPedido(Pedido pedido) {
        System.out.println("Procesando pedido: " + pedido.getId());

        EstrategiaDescuento estrategia = resolverEstrategia(pedido.getTipoCliente());
        double descuento = estrategia == null ? 0.0 : estrategia.calcular(pedido);
        double total = pedido.getTotal();

        if (estrategia != null) {
            System.out.println(" Estrategia aplicada: " + estrategia.getNombre());
        } else {
            System.out.println(" Estrategia aplicada: SIN_TIPO");
        }

        double totalConDescuento = total * (1 - descuento);
        System.out.printf(" Descuento aplicado: %.0f%%%n", descuento * 100);
        System.out.printf(" Total final: $%.2f%n", totalConDescuento);

        // Notificacion mezclada en el mismo metodo
        if (totalConDescuento > 500) {
            System.out.println(" [ALERTA] Pedido de alto valor: " + pedido.getId());
        }

        System.out.println("Pedido " + pedido.getId() + " procesado.");
    }

    private EstrategiaDescuento resolverEstrategia(String tipoCliente) {
        if (tipoCliente == null) {
            return null;
        }

        if ("VIP".equals(tipoCliente)) {
            return estrategiaVIP;
        }

        if ("PREMIUM".equals(tipoCliente)) {
            return estrategiaPremium;
        }

        return estrategiaEstandar;
    }
}
