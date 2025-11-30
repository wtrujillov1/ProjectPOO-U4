package com.example.ca.repository;

import com.example.ca.domain.persona.Actor;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

public interface ActorRepository {
    List<Actor> findAll() throws IOException;
    Optional<Actor> findById(String id) throws IOException;
    void saveAll(List<Actor> actores) throws IOException;
}