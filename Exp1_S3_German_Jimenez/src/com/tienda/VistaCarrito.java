package com.tienda;

import java.util.List;

public class VistaCarrito {
    public void mostrarPedido(Pedido pedido) {
        System.out.println("=== Carrito (Pedido) ===");
        List<Component> items = pedido.getItems();
        if (items.isEmpty()) {
            System.out.println("(sin productos)");
        } else {
            for (int i = 0; i < items.size(); i++) {
                Component c = items.get(i);
                System.out.println((i + 1) + ". " + c.getCategoria()
                        + " $" + String.format("%.2f", c.getPrecio()));
            }
            System.out.println("Subtotal: $" + String.format("%.2f", pedido.subtotal()));
        }
    }
}
