package com.example.ca.repository;

import com.example.ca.domain.contenido.ContenidoAudiovisual;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

public interface ContenidoRepository {
    List<ContenidoAudiovisual> findAll() throws IOException;
    Optional<ContenidoAudiovisual> findById(String id) throws IOException;
    void saveAll(List<ContenidoAudiovisual> contenidos) throws IOException;
}