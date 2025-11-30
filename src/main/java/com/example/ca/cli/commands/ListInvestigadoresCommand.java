package com.example.ca.cli.commands;

import com.example.ca.domain.persona.Investigador;
import com.example.ca.service.InvestigadorService;

public class ListInvestigadoresCommand {
    private final InvestigadorService service;
    public ListInvestigadoresCommand(InvestigadorService service) { this.service = service; }

    public void execute() {
        System.out.println("Investigadores:");
        for (Investigador i : service.listAll()) {
            System.out.println("- " + i);
        }
    }
}