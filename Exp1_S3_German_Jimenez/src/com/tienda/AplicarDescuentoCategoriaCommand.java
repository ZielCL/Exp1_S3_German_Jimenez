package com.tienda;

public class AplicarDescuentoCategoriaCommand implements Command {
    private final Receiver receiver;
    private final String categoria;
    private final double porcentaje;

    public AplicarDescuentoCategoriaCommand(Receiver receiver, String categoria, double porcentaje) {
        this.receiver = receiver;
        this.categoria = categoria;
        this.porcentaje = porcentaje;
    }

    @Override public void ejecutar() { receiver.aplicarDescuentoCategoria(categoria, porcentaje); }
}
