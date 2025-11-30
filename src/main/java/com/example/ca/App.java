package com.example.ca;

import com.example.ca.cli.ConsoleApp;
import com.example.ca.repository.*;
import com.example.ca.repository.csv.*;
import com.example.ca.service.*;
import java.nio.file.Path;

public class App {
    public static void main(String[] args) {
        // Repositorios CSV por defecto
        Path base = Path.of("data");
        ContenidoRepository contenidoRepo = new CsvContenidoRepository(base.resolve("contenidos.csv"));
        ActorRepository actorRepo = new CsvActorRepository(base.resolve("actores.csv"));
        InvestigadorRepository investigadorRepo = new CsvInvestigadorRepository(base.resolve("investigadores.csv"));
        TemporadaRepository temporadaRepo = new CsvTemporadaRepository(base.resolve("temporadas.csv"));

        // Servicios
        ContenidoService contenidoService = new ContenidoService(contenidoRepo);
        ActorService actorService = new ActorService(actorRepo);
        InvestigadorService investigadorService = new InvestigadorService(investigadorRepo);
        TemporadaService temporadaService = new TemporadaService(temporadaRepo, contenidoRepo);

        new ConsoleApp(contenidoService, actorService, investigadorService, temporadaService).run();
    }
}