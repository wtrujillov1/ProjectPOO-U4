package com.example.ca.repository.csv;

import com.example.ca.domain.contenido.*;
import com.example.ca.repository.ContenidoRepository;
import com.example.ca.util.CsvReader;
import com.example.ca.util.CsvWriter;

import java.io.IOException;
import java.nio.file.Path;
import java.util.*;
import java.util.stream.Collectors;

public class CsvContenidoRepository implements ContenidoRepository {
    private final Path path;

    public CsvContenidoRepository(Path path) {
        this.path = Objects.requireNonNull(path);
    }

    @Override
    public List<ContenidoAudiovisual> findAll() throws IOException {
        List<String[]> rows = CsvReader.read(path);
        List<ContenidoAudiovisual> list = new ArrayList<>();
        for (String[] r : rows) {
            if (r.length < 7) continue;
            String tipo = r[0];
            String id = r[1];
            String titulo = r[2];
            int anio = Integer.parseInt(r[3]);
            int duracion = Integer.parseInt(r[4]);
            String genero = r[5];
            double calif = Double.parseDouble(r[6]);
            String extra = r.length >= 8 ? r[7] : "";

            switch (tipo.toUpperCase(Locale.ROOT)) {
                case "PELICULA" -> list.add(new Pelicula(id, titulo, anio, duracion, genero, calif, extra));
                case "SERIE" -> {
                    int nt = 0;
                    try { nt = Integer.parseInt(extra); } catch (Exception ignored) {}
                    list.add(new SerieTV(id, titulo, anio, duracion, genero, calif, nt));
                }
                case "DOCUMENTAL" -> list.add(new Documental(id, titulo, anio, duracion, genero, calif, extra));
                default -> { /* tipo desconocido */ }
            }
        }
        return list;
    }

    @Override
    public Optional<ContenidoAudiovisual> findById(String id) throws IOException {
        return findAll().stream().filter(c -> c.getId().equals(id)).findFirst();
    }

    @Override
    public void saveAll(List<ContenidoAudiovisual> contenidos) throws IOException {
        List<String[]> rows = contenidos.stream().map(c -> {
            String tipo = c.getTipo();
            String extra = "";
            if (c instanceof Pelicula p) extra = p.getDirector();
            else if (c instanceof SerieTV s) extra = String.valueOf(s.getNumTemporadas());
            else if (c instanceof Documental d) extra = d.getTema();
            return new String[] {
                    tipo, c.getId(), c.getTitulo(), String.valueOf(c.getAnio()),
                    String.valueOf(c.getDuracionMinutos()), c.getGenero(),
                    String.valueOf(c.getCalificacion()), extra
            };
        }).collect(Collectors.toList());
        CsvWriter.write(path, rows, "tipo,id,titulo,anio,duracionMinutos,genero,calificacion,extra");
    }
}