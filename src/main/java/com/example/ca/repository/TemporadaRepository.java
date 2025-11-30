package com.example.ca.repository;

import com.example.ca.domain.Serie.Temporada;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

public interface TemporadaRepository {
    List<Temporada> findAll() throws IOException;
    Optional<Temporada> findById(String id) throws IOException;
    void saveAll(List<Temporada> temporadas) throws IOException;
}