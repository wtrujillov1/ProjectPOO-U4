package com.example.ca.domain.persona;

import java.util.Objects;

public class Investigador {
    private final String id;
    private final String nombre;
    private final String especialidad;

    public Investigador(String id, String nombre, String especialidad) {
        this.id = Objects.requireNonNull(id, "id");
        this.nombre = Objects.requireNonNull(nombre, "nombre");
        this.especialidad = Objects.requireNonNullElse(especialidad, "General");
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getEspecialidad() { return especialidad; }

    @Override public String toString() {
        return nombre + " [" + especialidad + "] - id=" + id;
    }
}