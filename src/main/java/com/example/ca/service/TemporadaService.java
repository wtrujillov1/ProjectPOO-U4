package com.example.ca.service;

import com.example.ca.domain.Serie.Temporada;
import com.example.ca.domain.contenido.ContenidoAudiovisual;
import com.example.ca.repository.ContenidoRepository;
import com.example.ca.repository.TemporadaRepository;

import java.io.IOException;
import java.util.*;

public class TemporadaService {
    private final TemporadaRepository repo;
    private final ContenidoRepository contenidoRepo; // para validación de serie
    private List<Temporada> cache = new ArrayList<>();

    public TemporadaService(TemporadaRepository repo, ContenidoRepository contenidoRepo) {
        this.repo = Objects.requireNonNull(repo);
        this.contenidoRepo = Objects.requireNonNull(contenidoRepo);
    }

    public void load() throws IOException { cache = new ArrayList<>(repo.findAll()); }
    public void save() throws IOException { repo.saveAll(cache); }
    public List<Temporada> listAll() { return Collections.unmodifiableList(cache); }

    public Optional<Temporada> findById(String id) { return cache.stream().filter(t -> t.getId().equals(id)).findFirst(); }

    public void addTemporada(Temporada t) throws IOException {
        if (findById(t.getId()).isPresent()) throw new IllegalArgumentException("ID de temporada ya existe: " + t.getId());
        // Validar que serieId exista y sea SERIE
        Optional<ContenidoAudiovisual> cont = contenidoRepo.findById(t.getSerieId());
        if (cont.isEmpty() || !"SERIE".equalsIgnoreCase(cont.get().getTipo())) {
            throw new IllegalArgumentException("serieId inválido o no corresponde a una SERIE: " + t.getSerieId());
        }
        cache.add(t);
    }
}