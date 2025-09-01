package com.tienda;

import java.util.Objects;

public class Usuario {
    private final String id;
    private final String nombre;

    public Usuario(String id, String nombre) {
        this.id = Objects.requireNonNull(id);
        this.nombre = Objects.requireNonNull(nombre);
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
}
