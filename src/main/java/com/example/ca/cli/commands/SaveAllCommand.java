package com.example.ca.cli.commands;

import com.example.ca.service.*;

public class SaveAllCommand {
    private final ContenidoService contenidoService;
    private final ActorService actorService;
    private final InvestigadorService investigadorService;
    private final TemporadaService temporadaService;

    public SaveAllCommand(ContenidoService contenidoService, ActorService actorService,
                          InvestigadorService investigadorService, TemporadaService temporadaService) {
        this.contenidoService = contenidoService;
        this.actorService = actorService;
        this.investigadorService = investigadorService;
        this.temporadaService = temporadaService;
    }

    public void execute() throws Exception {
        contenidoService.save();
        actorService.save();
        investigadorService.save();
        temporadaService.save();
        System.out.println("Datos guardados a CSV.");
    }
}