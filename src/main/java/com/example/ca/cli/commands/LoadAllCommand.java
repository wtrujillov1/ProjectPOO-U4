package com.example.ca.cli.commands;

import com.example.ca.service.*;

public class LoadAllCommand {
    private final ContenidoService contenidoService;
    private final ActorService actorService;
    private final InvestigadorService investigadorService;
    private final TemporadaService temporadaService;

    public LoadAllCommand(ContenidoService contenidoService, ActorService actorService,
                          InvestigadorService investigadorService, TemporadaService temporadaService) {
        this.contenidoService = contenidoService;
        this.actorService = actorService;
        this.investigadorService = investigadorService;
        this.temporadaService = temporadaService;
    }

    public void execute() throws Exception {
        contenidoService.load();
        actorService.load();
        investigadorService.load();
        temporadaService.load();
        System.out.println("Datos cargados desde CSV.");
    }
}