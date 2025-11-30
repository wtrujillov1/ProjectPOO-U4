package com.example.ca.cli;

import com.example.ca.cli.commands.*;
import com.example.ca.service.*;

import java.util.Scanner;

public class ConsoleApp {
    private final ContenidoService contenidoService;
    private final ActorService actorService;
    private final InvestigadorService investigadorService;
    private final TemporadaService temporadaService;

    public ConsoleApp(ContenidoService contenidoService, ActorService actorService,
                      InvestigadorService investigadorService, TemporadaService temporadaService) {
        this.contenidoService = contenidoService;
        this.actorService = actorService;
        this.investigadorService = investigadorService;
        this.temporadaService = temporadaService;
    }

    public void run() {
        Scanner sc = new Scanner(System.in);
        boolean running = true;
        while (running) {
            try {
                MenuPrinter.printMain();
                String opt = sc.nextLine().trim();
                switch (opt) {
                    case "1" -> new ListContenidosCommand(contenidoService).execute();
                    case "2" -> new ListActoresCommand(actorService).execute();
                    case "3" -> new ListInvestigadoresCommand(investigadorService).execute();
                    case "4" -> new ListTemporadasCommand(temporadaService).execute();
                    case "5" -> new AddContenidoCommand(contenidoService, sc).execute();
                    case "6" -> new AddActorCommand(actorService, sc).execute();
                    case "7" -> new AddInvestigadorCommand(investigadorService, sc).execute();
                    case "8" -> new AddTemporadaCommand(temporadaService, sc).execute();
                    case "9" -> new LoadAllCommand(contenidoService, actorService, investigadorService, temporadaService).execute();
                    case "10" -> new SaveAllCommand(contenidoService, actorService, investigadorService, temporadaService).execute();
                    case "0" -> running = false;
                    default -> System.out.println("Opción inválida");
                }
                System.out.println();
            } catch (Exception e) {
                System.err.println("Error: " + e.getMessage());
            }
        }
        System.out.println("Hasta pronto!");
    }
}