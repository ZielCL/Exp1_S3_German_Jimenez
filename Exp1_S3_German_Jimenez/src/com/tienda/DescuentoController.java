package com.tienda;

public class DescuentoController {
    private final DiscountManager dm = DiscountManager.getInstance();

    /** Crea un Receiver listo para usar con comandos, a partir de un componente base.
     * @param base
     * @return  */
    public Receiver crearReceiverPara(Component base) {
        return new Receiver(new ContextoPrecio(base), dm);
    }

    public double calcularPrecioFinal(Component decorado) {
        return dm.calcularPrecioFinal(decorado);
    }
}
