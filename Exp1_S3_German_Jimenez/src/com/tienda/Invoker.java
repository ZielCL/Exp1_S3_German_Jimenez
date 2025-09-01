package com.tienda;

import java.util.ArrayList;
import java.util.List;

public class Invoker {
    private final List<Command> comandos = new ArrayList<>();
    public void agregarComando(Command c) { if (c != null) comandos.add(c); }
    public void ejecutarComandos() { for (Command c : comandos) c.ejecutar(); }
    public void limpiar() { comandos.clear(); }
}
