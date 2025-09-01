package com.tienda;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ProductoController {
    private final List<Producto> catalogo = new ArrayList<>();

    public ProductoController() {
        catalogo.add(new Producto("Polera Oversize", "POLERA", 14990));
        catalogo.add(new Producto("Jeans Slim", "JEANS", 29990));
        catalogo.add(new Producto("Parka Invierno", "PARKA", 54990));
    }

    public List<Producto> obtenerCatalogo() { return Collections.unmodifiableList(catalogo); }

    public Producto obtenerPorIndice(int idx) {
        if (idx < 0 || idx >= catalogo.size()) return null;
        return catalogo.get(idx);
    }
}
