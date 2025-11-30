package com.example.ca.service;

import com.example.ca.domain.contenido.Pelicula;
import com.example.ca.repository.ContenidoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import java.io.IOException;
import java.util.*;

class InMemoryContenidoRepository implements ContenidoRepository {
    private List<com.example.ca.domain.contenido.ContenidoAudiovisual> data = new ArrayList<>();
    @Override public List<com.example.ca.domain.contenido.ContenidoAudiovisual> findAll() { return new ArrayList<>(data); }
    @Override public Optional<com.example.ca.domain.contenido.ContenidoAudiovisual> findById(String id) { return data.stream().filter(c->c.getId().equals(id)).findFirst();}
    @Override public void saveAll(List<com.example.ca.domain.contenido.ContenidoAudiovisual> contenidos) { data = new ArrayList<>(contenidos); }
}

public class ContenidoServiceTest {

    @Test
    void addAndFind() throws IOException {
        InMemoryContenidoRepository repo = new InMemoryContenidoRepository();
        ContenidoService service = new ContenidoService(repo);
        service.load(); // vacio

        Pelicula p = new Pelicula("P1","Titulo",1999,120,"Accion",8.5,"Director");
        service.addPelicula(p);

        Assertions.assertTrue(service.findById("P1").isPresent());
        Assertions.assertEquals(1, service.listAll().size());

        service.save();
        // ensure persisted in repo
        Assertions.assertTrue(repo.findById("P1").isPresent());
    }

    @Test
    void preventDuplicateId() throws IOException {
        InMemoryContenidoRepository repo = new InMemoryContenidoRepository();
        ContenidoService service = new ContenidoService(repo);
        service.load();

        Pelicula p1 = new Pelicula("P1","A",2000,100,"Drama",7.0,"Dir");
        Pelicula p2 = new Pelicula("P1","B",2001,90,"Drama",7.5,"Dir2");
        service.addPelicula(p1);
        Assertions.assertThrows(IllegalArgumentException.class, () -> service.addPelicula(p2));
    }
}