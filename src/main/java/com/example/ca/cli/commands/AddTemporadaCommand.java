package com.example.ca.cli.commands;

import com.example.ca.domain.Serie.Temporada;
import com.example.ca.service.TemporadaService;

import java.util.Scanner;

public class AddTemporadaCommand {
    private final TemporadaService service;
    private final Scanner sc;

    public AddTemporadaCommand(TemporadaService service, Scanner sc) {
        this.service = service;
        this.sc = sc;
    }

    public void execute() throws Exception {
        System.out.print("ID: "); String id = sc.nextLine().trim();
        System.out.print("Serie ID: "); String serieId = sc.nextLine().trim();
        int numero = askInt("Número de temporada: ");
        int episodios = askInt("Cantidad de episodios: ");
        service.addTemporada(new Temporada(id, serieId, numero, episodios));
        System.out.println("Temporada agregada.");
    }

    private int askInt(String label) {
        System.out.print(label);
        return Integer.parseInt(sc.nextLine().trim());
    }
}