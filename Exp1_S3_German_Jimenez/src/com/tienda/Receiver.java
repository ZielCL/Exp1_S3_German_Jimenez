package com.tienda;

public class Receiver {
    private final ContextoPrecio ctx;
    private final DiscountManager dm;

    public Receiver(ContextoPrecio ctx, DiscountManager dm) {
        this.ctx = ctx;
        this.dm = dm;
    }

    public void aplicarDescuento10() {
        ctx.setComponente(dm.aplicarDescuento10(ctx.getComponente()));
    }

    public void aplicarDescuentoCategoria(String categoria, double porcentaje) {
        ctx.setComponente(dm.aplicarDescuentoCategoria(ctx.getComponente(), categoria, porcentaje));
    }

    public Component getResultado() { return ctx.getComponente(); }
}
