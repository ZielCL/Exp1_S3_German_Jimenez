package com.tienda;

public class Descuento10 extends Decorator {
    public Descuento10(Component componente) { super(componente); }

    @Override public double getPrecio() {
        return Math.max(0, componente.getPrecio() * 0.90);
    }
}
