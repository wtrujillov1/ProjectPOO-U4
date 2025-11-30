package com.example.ca.repository;

import com.example.ca.domain.persona.Investigador;
import java.io.IOException;
    import java.util.List;
import java.util.Optional;

public interface InvestigadorRepository {
    List<Investigador> findAll() throws IOException;
    Optional<Investigador> findById(String id) throws IOException;
    void saveAll(List<Investigador> investigadores) throws IOException;
}