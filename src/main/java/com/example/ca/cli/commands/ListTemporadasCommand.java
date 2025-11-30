package com.example.ca.cli.commands;

import com.example.ca.domain.Serie.Temporada;
import com.example.ca.service.TemporadaService;

public class ListTemporadasCommand {
    private final TemporadaService service;
    public ListTemporadasCommand(TemporadaService service) { this.service = service; }

    public void execute() {
        System.out.println("Temporadas:");
        for (Temporada t : service.listAll()) {
            System.out.println("- " + t);
        }
    }
}