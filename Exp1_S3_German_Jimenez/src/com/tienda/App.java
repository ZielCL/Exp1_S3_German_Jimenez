package com.tienda;

public class App {
    public static void main(String[] args) {
        // Usuario (modelo 3)
        Usuario usuario = new Usuario("u-001", "German");

        // Controllers
        ProductoController productosCtrl = new ProductoController();
        PedidoController pedidoCtrl = new PedidoController();
        DescuentoController descuentoCtrl = new DescuentoController();

        // Vistas
        VistaProductos vistaProductos = new VistaProductos();
        VistaCarrito vistaCarrito = new VistaCarrito();
        VistaDescuentos vistaDescuentos = new VistaDescuentos();

        // 1) Catálogo
        vistaProductos.mostrarCatalogo(productosCtrl.obtenerCatalogo());

        // 2) Agregar productos al carrito
        Producto jeans = productosCtrl.obtenerPorIndice(1);   // "Jeans Slim" (JEANS)
        Producto polera = productosCtrl.obtenerPorIndice(0);  // "Polera Oversize" (POLERA)
        pedidoCtrl.agregarProducto(jeans);
        pedidoCtrl.agregarProducto(polera);

        // 3) Ver carrito
        vistaCarrito.mostrarPedido(pedidoCtrl.getPedido());

        // 4) Command + Decorator + Singleton sobre el primer producto
        Receiver receiver = descuentoCtrl.crearReceiverPara(jeans);
        Invoker invoker = new Invoker();
        invoker.agregarComando(new AplicarDescuento10Command(receiver));            // 10% global
        invoker.agregarComando(new AplicarDescuentoCategoriaCommand(receiver, "JEANS", 0.20)); // +20% JEANS
        invoker.ejecutarComandos();

        Component jeansDecorado = receiver.getResultado();
        double total = descuentoCtrl.calcularPrecioFinal(jeansDecorado);

        // 5) Vista de descuentos
        vistaDescuentos.mostrarResultado(jeansDecorado, total);

        // 6) Subtotal si reemplazamos el item decorado
        Pedido pedido = pedidoCtrl.getPedido();
        Pedido pedidoDecorado = new Pedido();
        for (Component c : pedido.getItems()) {
            // Reemplaza el primer item (jeans) por su versión decorada:
            if (c == jeans) pedidoDecorado.agregar(jeansDecorado);
            else pedidoDecorado.agregar(c);
        }
        System.out.println("=== Subtotal con Jeans decorado ===");
        System.out.println("Subtotal: $" + String.format("%.2f", pedidoDecorado.subtotal()));

        // 7) Verificación de Singleton
        System.out.println("DiscountManager unico? "
                + (DiscountManager.getInstance() == DiscountManager.getInstance()));

        System.out.println("Operacion realizada por: " + usuario.getNombre() + " (ID: " + usuario.getId() + ")");
    }
}
