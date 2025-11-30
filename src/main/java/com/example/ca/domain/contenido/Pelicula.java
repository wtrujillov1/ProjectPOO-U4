package com.example.ca.domain.contenido;

import java.util.Objects;

public class Pelicula extends ContenidoAudiovisual {
    private final String director;

    public Pelicula(String id, String titulo, int anio, int duracionMinutos, String genero, double calificacion, String director) {
        super(id, titulo, anio, duracionMinutos, genero, calificacion);
        this.director = Objects.requireNonNullElse(director, "Desconocido");
    }

    public String getDirector() { return director; }

    @Override public String getTipo() { return "PELICULA"; }
}