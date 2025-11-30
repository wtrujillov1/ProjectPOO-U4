package com.example.ca.domain.Serie;

import java.util.Objects;

public class Temporada {
    private final String id;
    private final String serieId;
    private final int numero;
    private final int episodios;

    public Temporada(String id, String serieId, int numero, int episodios) {
        this.id = Objects.requireNonNull(id, "id");
        this.serieId = Objects.requireNonNull(serieId, "serieId");
        if (numero <= 0) throw new IllegalArgumentException("numero inválido");
        if (episodios < 0) throw new IllegalArgumentException("episodios inválido");
        this.numero = numero;
        this.episodios = episodios;
    }

    public String getId() { return id; }
    public String getSerieId() { return serieId; }
    public int getNumero() { return numero; }
    public int getEpisodios() { return episodios; }

    @Override public String toString() {
        return "T" + numero + " (" + episodios + " ep.) - id=" + id + " serieId=" + serieId;
    }
}