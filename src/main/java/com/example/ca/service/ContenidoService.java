package com.example.ca.service;

import com.example.ca.domain.contenido.*;
import com.example.ca.repository.ContenidoRepository;

import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

public class ContenidoService {
    private final ContenidoRepository repo;
    private List<ContenidoAudiovisual> cache = new ArrayList<>();

    public ContenidoService(ContenidoRepository repo) { this.repo = Objects.requireNonNull(repo); }

    public void load() throws IOException {
        cache = new ArrayList<>(repo.findAll());
    }

    public void save() throws IOException {
        repo.saveAll(cache);
    }

    public List<ContenidoAudiovisual> listAll() { return Collections.unmodifiableList(cache); }

    public Optional<ContenidoAudiovisual> findById(String id) {
        return cache.stream().filter(c -> c.getId().equals(id)).findFirst();
    }

    public void addPelicula(Pelicula p) { addUnique(p); }
    public void addSerie(SerieTV s) { addUnique(s); }
    public void addDocumental(Documental d) { addUnique(d); }

    private void addUnique(ContenidoAudiovisual c) {
        if (findById(c.getId()).isPresent()) {
            throw new IllegalArgumentException("ID ya existe: " + c.getId());
        }
        cache.add(c);
    }

    public List<ContenidoAudiovisual> listByTipo(String tipo) {
        return cache.stream().filter(c -> c.getTipo().equalsIgnoreCase(tipo)).collect(Collectors.toList());
    }
}