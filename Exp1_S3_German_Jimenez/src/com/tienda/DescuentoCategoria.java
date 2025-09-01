package com.tienda;

public class DescuentoCategoria extends Decorator {
    private final String categoriaObjetivo;
    private final double porcentaje; // 0.20 = 20%

    public DescuentoCategoria(Component componente, String categoriaObjetivo, double porcentaje) {
        super(componente);
        if (porcentaje < 0 || porcentaje > 1) throw new IllegalArgumentException("Porcentaje [0,1]");
        this.categoriaObjetivo = categoriaObjetivo;
        this.porcentaje = porcentaje;
    }

    @Override public double getPrecio() {
        double base = componente.getPrecio();
        if (componente.getCategoria().equalsIgnoreCase(categoriaObjetivo)) {
            return Math.max(0, base * (1 - porcentaje));
        }
        return base;
    }
}
