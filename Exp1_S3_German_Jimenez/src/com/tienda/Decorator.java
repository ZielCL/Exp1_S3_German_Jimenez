package com.tienda;

public abstract class Decorator implements Component {
    protected final Component componente;

    protected Decorator(Component componente) { this.componente = componente; }

    @Override public String getCategoria() { return componente.getCategoria(); }
}
