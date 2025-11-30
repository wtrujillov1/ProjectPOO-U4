package com.example.ca.repository.csv;

import com.example.ca.domain.persona.Actor;
import com.example.ca.repository.ActorRepository;
import com.example.ca.util.CsvReader;
import com.example.ca.util.CsvWriter;

import java.io.IOException;
import java.nio.file.Path;
import java.util.*;

public class CsvActorRepository implements ActorRepository {
    private final Path path;

    public CsvActorRepository(Path path) { this.path = Objects.requireNonNull(path); }

    @Override
    public List<Actor> findAll() throws IOException {
        List<String[]> rows = CsvReader.read(path);
        List<Actor> list = new ArrayList<>();
        for (String[] r : rows) {
            if (r.length < 3) continue;
            list.add(new Actor(r[0], r[1], r[2]));
        }
        return list;
    }

    @Override
    public Optional<Actor> findById(String id) throws IOException {
        return findAll().stream().filter(a -> a.getId().equals(id)).findFirst();
    }

    @Override
    public void saveAll(List<Actor> actores) throws IOException {
        List<String[]> rows = new ArrayList<>();
        for (Actor a : actores) {
            rows.add(new String[]{a.getId(), a.getNombre(), a.getNacionalidad()});
        }
        CsvWriter.write(path, rows, "id,nombre,nacionalidad");
    }
}