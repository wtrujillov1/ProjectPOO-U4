package com.example.ca.domain.persona;

import java.util.Objects;

public class Actor {
    private final String id;
    private final String nombre;
    private final String nacionalidad;

    public Actor(String id, String nombre, String nacionalidad) {
        this.id = Objects.requireNonNull(id, "id");
        this.nombre = Objects.requireNonNull(nombre, "nombre");
        this.nacionalidad = Objects.requireNonNullElse(nacionalidad, "Desconocida");
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getNacionalidad() { return nacionalidad; }

    @Override public String toString() {
        return nombre + " (" + nacionalidad + ") - id=" + id;
    }
}