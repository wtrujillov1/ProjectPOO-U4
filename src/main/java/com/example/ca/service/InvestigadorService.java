package com.example.ca.service;

import com.example.ca.domain.persona.Investigador;
import com.example.ca.repository.InvestigadorRepository;

import java.io.IOException;
import java.util.*;

public class InvestigadorService {
    private final InvestigadorRepository repo;
    private List<Investigador> cache = new ArrayList<>();

    public InvestigadorService(InvestigadorRepository repo) { this.repo = Objects.requireNonNull(repo); }

    public void load() throws IOException { cache = new ArrayList<>(repo.findAll()); }
    public void save() throws IOException { repo.saveAll(cache); }
    public List<Investigador> listAll() { return Collections.unmodifiableList(cache); }

    public Optional<Investigador> findById(String id) {
        return cache.stream().filter(i -> i.getId().equals(id)).findFirst();
    }

    public void addInvestigador(Investigador i) {
        if (findById(i.getId()).isPresent()) throw new IllegalArgumentException("ID de investigador ya existe: " + i.getId());
        cache.add(i);
    }
}