package com.example.ca.cli.commands;

import com.example.ca.domain.contenido.Documental;
import com.example.ca.domain.contenido.Pelicula;
import com.example.ca.domain.contenido.SerieTV;
import com.example.ca.service.ContenidoService;
import com.example.ca.cli.MenuPrinter;

import java.util.Scanner;

public class AddContenidoCommand {
    private final ContenidoService service;
    private final Scanner sc;

    public AddContenidoCommand(ContenidoService service, Scanner sc) {
        this.service = service;
        this.sc = sc;
    }

    public void execute() {
        MenuPrinter.printAgregarContenido();
        String opt = sc.nextLine().trim();
        switch (opt) {
            case "1" -> addPelicula();
            case "2" -> addSerie();
            case "3" -> addDocumental();
            case "0" -> System.out.println("Cancelado.");
            default -> System.out.println("Opción inválida.");
        }
    }

    private void addPelicula() {
        System.out.print("ID: "); String id = sc.nextLine().trim();
        System.out.print("Titulo: "); String titulo = sc.nextLine().trim();
        int anio = askInt("Anio: ");
        int dur = askInt("Duracion (min): ");
        System.out.print("Genero: "); String gen = sc.nextLine().trim();
        double cal = askDouble("Calificacion (0-10): ");
        System.out.print("Director: "); String dir = sc.nextLine().trim();
        service.addPelicula(new Pelicula(id, titulo, anio, dur, gen, cal, dir));
        System.out.println("Película agregada.");
    }

    private void addSerie() {
        System.out.print("ID: "); String id = sc.nextLine().trim();
        System.out.print("Titulo: "); String titulo = sc.nextLine().trim();
        int anio = askInt("Anio: ");
        int dur = askInt("Duracion episodio (min): ");
        System.out.print("Genero: "); String gen = sc.nextLine().trim();
        double cal = askDouble("Calificacion (0-10): ");
        int nt = askInt("Número de temporadas (conocidas): ");
        service.addSerie(new SerieTV(id, titulo, anio, dur, gen, cal, nt));
        System.out.println("Serie agregada.");
    }

    private void addDocumental() {
        System.out.print("ID: "); String id = sc.nextLine().trim();
        System.out.print("Titulo: "); String titulo = sc.nextLine().trim();
        int anio = askInt("Anio: ");
        int dur = askInt("Duracion (min): ");
        System.out.print("Genero: "); String gen = sc.nextLine().trim();
        double cal = askDouble("Calificacion (0-10): ");
        System.out.print("Tema: "); String tema = sc.nextLine().trim();
        service.addDocumental(new Documental(id, titulo, anio, dur, gen, cal, tema));
        System.out.println("Documental agregado.");
    }

    private int askInt(String label) {
        System.out.print(label);
        return Integer.parseInt(sc.nextLine().trim());
    }

    private double askDouble(String label) {
        System.out.print(label);
        return Double.parseDouble(sc.nextLine().trim());
    }
}