package com.tienda;

public class AplicarDescuento10Command implements Command {
    private final Receiver receiver;

    public AplicarDescuento10Command(Receiver receiver) {
        this.receiver = receiver;
    }

    @Override public void ejecutar() { receiver.aplicarDescuento10(); }
}
