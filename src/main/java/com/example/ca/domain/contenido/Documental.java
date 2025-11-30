package com.example.ca.domain.contenido;

import java.util.Objects;

public class Documental extends ContenidoAudiovisual {
    private final String tema;

    public Documental(String id, String titulo, int anio, int duracionMinutos, String genero, double calificacion, String tema) {
        super(id, titulo, anio, duracionMinutos, genero, calificacion);
        this.tema = Objects.requireNonNullElse(tema, "General");
    }

    public String getTema() { return tema; }

    @Override public String getTipo() { return "DOCUMENTAL"; }
}