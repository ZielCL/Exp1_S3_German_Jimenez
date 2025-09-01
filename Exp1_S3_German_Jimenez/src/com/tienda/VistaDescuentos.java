package com.tienda;

public class VistaDescuentos {
    public void mostrarResultado(Component decorado, double total) {
        System.out.println("=== Descuentos aplicados ===");
        System.out.println("Categoria final: " + decorado.getCategoria());
        System.out.println("Precio final: $" + String.format("%.2f", total));
    }
}
