package com.example.ca.service;

import com.example.ca.domain.persona.Actor;
import com.example.ca.repository.ActorRepository;

import java.io.IOException;
import java.util.*;

public class ActorService {
    private final ActorRepository repo;
    private List<Actor> cache = new ArrayList<>();

    public ActorService(ActorRepository repo) { this.repo = Objects.requireNonNull(repo); }

    public void load() throws IOException { cache = new ArrayList<>(repo.findAll()); }
    public void save() throws IOException { repo.saveAll(cache); }
    public List<Actor> listAll() { return Collections.unmodifiableList(cache); }

    public Optional<Actor> findById(String id) {
        return cache.stream().filter(a -> a.getId().equals(id)).findFirst();
    }

    public void addActor(Actor a) {
        if (findById(a.getId()).isPresent()) throw new IllegalArgumentException("ID de actor ya existe: " + a.getId());
        cache.add(a);
    }
}