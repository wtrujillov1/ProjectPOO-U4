package com.example.ca.cli.commands;

import com.example.ca.domain.persona.Actor;
import com.example.ca.service.ActorService;

import java.util.Scanner;

public class AddActorCommand {
    private final ActorService service;
    private final Scanner sc;

    public AddActorCommand(ActorService service, Scanner sc) {
        this.service = service;
        this.sc = sc;
    }

    public void execute() {
        System.out.print("ID: "); String id = sc.nextLine().trim();
        System.out.print("Nombre: "); String nombre = sc.nextLine().trim();
        System.out.print("Nacionalidad: "); String nac = sc.nextLine().trim();
        service.addActor(new Actor(id, nombre, nac));
        System.out.println("Actor agregado.");
    }
}