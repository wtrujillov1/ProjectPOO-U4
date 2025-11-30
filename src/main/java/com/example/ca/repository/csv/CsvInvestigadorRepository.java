package com.example.ca.repository.csv;

import com.example.ca.domain.persona.Investigador;
import com.example.ca.repository.InvestigadorRepository;
import com.example.ca.util.CsvReader;
import com.example.ca.util.CsvWriter;

import java.io.IOException;
import java.nio.file.Path;
import java.util.*;

public class CsvInvestigadorRepository implements InvestigadorRepository {
    private final Path path;
    public CsvInvestigadorRepository(Path path) { this.path = Objects.requireNonNull(path); }

    @Override
    public List<Investigador> findAll() throws IOException {
        List<String[]> rows = CsvReader.read(path);
        List<Investigador> list = new ArrayList<>();
        for (String[] r : rows) {
            if (r.length < 3) continue;
            list.add(new Investigador(r[0], r[1], r[2]));
        }
        return list;
    }

    @Override
    public Optional<Investigador> findById(String id) throws IOException {
        return findAll().stream().filter(i -> i.getId().equals(id)).findFirst();
    }

    @Override
    public void saveAll(List<Investigador> investigadores) throws IOException {
        List<String[]> rows = new ArrayList<>();
        for (Investigador i : investigadores) {
            rows.add(new String[]{i.getId(), i.getNombre(), i.getEspecialidad()});
        }
        CsvWriter.write(path, rows, "id,nombre,especialidad");
    }
}