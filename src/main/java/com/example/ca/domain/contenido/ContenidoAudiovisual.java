package com.example.ca.domain.contenido;

import java.util.Objects;

public abstract class ContenidoAudiovisual {
    private final String id;
    private final String titulo;
    private final int anio;
    private final int duracionMinutos;
    private final String genero;
    private final double calificacion; // 0-10

    protected ContenidoAudiovisual(String id, String titulo, int anio, int duracionMinutos, String genero, double calificacion) {
        this.id = Objects.requireNonNull(id, "id");
        this.titulo = Objects.requireNonNull(titulo, "titulo");
        if (anio < 1888) throw new IllegalArgumentException("anio inválido");
        if (duracionMinutos <= 0) throw new IllegalArgumentException("duración inválida");
        this.anio = anio;
        this.duracionMinutos = duracionMinutos;
        this.genero = Objects.requireNonNullElse(genero, "Desconocido");
        if (calificacion < 0 || calificacion > 10) throw new IllegalArgumentException("calificación fuera de rango");
        this.calificacion = calificacion;
    }

    public String getId() { return id; }
    public String getTitulo() { return titulo; }
    public int getAnio() { return anio; }
    public int getDuracionMinutos() { return duracionMinutos; }
    public String getGenero() { return genero; }
    public double getCalificacion() { return calificacion; }

    public abstract String getTipo();

    @Override
    public String toString() {
        return "[" + getTipo() + "] " + titulo + " (" + anio + "), " + duracionMinutos + "min, " + genero + ", ★" + calificacion;
    }
}