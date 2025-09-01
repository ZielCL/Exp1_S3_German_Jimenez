package com.tienda;

/** Singleton: constructor privado + instancia privada/estática/final + getInstance(). */
public class DiscountManager {
    private static final DiscountManager INSTANCE = new DiscountManager();

    private DiscountManager() {}

    public static DiscountManager getInstance() { return INSTANCE; }

    // Helpers para aplicar decoradores (separación clara de responsabilidades)
    public Component aplicarDescuento10(Component base) {
        return new Descuento10(base);
    }
    public Component aplicarDescuentoCategoria(Component base, String cat, double pct) {
        return new DescuentoCategoria(base, cat, pct);
    }

    public double calcularPrecioFinal(Component decorado) { return decorado.getPrecio(); }
}
