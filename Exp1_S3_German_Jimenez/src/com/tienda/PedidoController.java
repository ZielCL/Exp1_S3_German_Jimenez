package com.tienda;

public class PedidoController {
    private final Pedido pedido = new Pedido();
    public void agregarProducto(Component c) { pedido.agregar(c); }
    public void eliminarProducto(int indiceBase1) { pedido.eliminarIndice(indiceBase1 - 1); }
    public Pedido getPedido() { return pedido; }
}
