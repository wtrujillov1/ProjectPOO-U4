package com.example.ca.domain.contenido;

public class SerieTV extends ContenidoAudiovisual {
    private final int numTemporadas;

    public SerieTV(String id, String titulo, int anio, int duracionMinutos, String genero, double calificacion, int numTemporadas) {
        super(id, titulo, anio, duracionMinutos, genero, calificacion);
        if (numTemporadas < 0) throw new IllegalArgumentException("numTemporadas inválido");
        this.numTemporadas = numTemporadas;
    }

    public int getNumTemporadas() { return numTemporadas; }

    @Override public String getTipo() { return "SERIE"; }
}