package com.example.ca.repository.csv;

import com.example.ca.domain.Serie.Temporada;
import com.example.ca.repository.TemporadaRepository;
import com.example.ca.util.CsvReader;
import com.example.ca.util.CsvWriter;

import java.io.IOException;
import java.nio.file.Path;
import java.util.*;

public class CsvTemporadaRepository implements TemporadaRepository {
    private final Path path;
    public CsvTemporadaRepository(Path path) { this.path = Objects.requireNonNull(path); }

    @Override
    public List<Temporada> findAll() throws IOException {
        List<String[]> rows = CsvReader.read(path);
        List<Temporada> list = new ArrayList<>();
        for (String[] r : rows) {
            if (r.length < 4) continue;
            list.add(new Temporada(r[0], r[1], Integer.parseInt(r[2]), Integer.parseInt(r[3])));
        }
        return list;
    }

    @Override
    public Optional<Temporada> findById(String id) throws IOException {
        return findAll().stream().filter(t -> t.getId().equals(id)).findFirst();
    }

    @Override
    public void saveAll(List<Temporada> temporadas) throws IOException {
        List<String[]> rows = new ArrayList<>();
        for (Temporada t : temporadas) {
            rows.add(new String[]{t.getId(), t.getSerieId(), String.valueOf(t.getNumero()), String.valueOf(t.getEpisodios())});
        }
        CsvWriter.write(path, rows, "id,serieId,numero,episodios");
    }
}