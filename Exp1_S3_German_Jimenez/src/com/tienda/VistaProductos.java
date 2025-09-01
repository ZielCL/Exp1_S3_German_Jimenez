package com.tienda;

import java.util.List;

public class VistaProductos {
    public void mostrarCatalogo(List<Producto> productos) {
        System.out.println("=== Productos ===");
        for (int i = 0; i < productos.size(); i++) {
            System.out.println((i + 1) + ". " + productos.get(i));
        }
    }
}
