package com.tienda;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Pedido {
    private final List<Component> items = new ArrayList<>();

    public void agregar(Component c) { items.add(c); }
    public void eliminarIndice(int idx) {
        if (idx >= 0 && idx < items.size()) items.remove(idx);
    }
    public List<Component> getItems() { return Collections.unmodifiableList(items); }

    public double subtotal() {
        return items.stream().mapToDouble(Component::getPrecio).sum();
    }
}
