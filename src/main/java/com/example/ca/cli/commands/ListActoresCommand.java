package com.example.ca.cli.commands;

import com.example.ca.domain.persona.Actor;
import com.example.ca.service.ActorService;

public class ListActoresCommand {
    private final ActorService service;
    public ListActoresCommand(ActorService service) { this.service = service; }

    public void execute() {
        System.out.println("Actores:");
        for (Actor a : service.listAll()) {
            System.out.println("- " + a);
        }
    }
}