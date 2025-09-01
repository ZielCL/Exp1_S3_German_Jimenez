package com.tienda;

import java.util.Objects;

public class Producto implements Component {
    private final String nombre;
    private final String categoria;
    private final double precioBase;

    public Producto(String nombre, String categoria, double precioBase) {
        if (precioBase < 0) throw new IllegalArgumentException("Precio negativo");
        this.nombre = Objects.requireNonNull(nombre);
        this.categoria = Objects.requireNonNull(categoria);
        this.precioBase = precioBase;
    }

    public String getNombre() { return nombre; }
    @Override public String getCategoria() { return categoria; }
    @Override public double getPrecio() { return precioBase; }

    @Override public String toString() {
        return nombre + " (" + categoria + ") $" + String.format("%.2f", precioBase);
    }
}
