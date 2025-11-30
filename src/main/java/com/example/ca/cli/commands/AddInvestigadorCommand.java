package com.example.ca.cli.commands;

import com.example.ca.domain.persona.Investigador;
import com.example.ca.service.InvestigadorService;

import java.util.Scanner;

public class AddInvestigadorCommand {
    private final InvestigadorService service;
    private final Scanner sc;

    public AddInvestigadorCommand(InvestigadorService service, Scanner sc) {
        this.service = service;
        this.sc = sc;
    }

    public void execute() {
        System.out.print("ID: "); String id = sc.nextLine().trim();
        System.out.print("Nombre: "); String nombre = sc.nextLine().trim();
        System.out.print("Especialidad: "); String esp = sc.nextLine().trim();
        service.addInvestigador(new Investigador(id, nombre, esp));
        System.out.println("Investigador agregado.");
    }
}