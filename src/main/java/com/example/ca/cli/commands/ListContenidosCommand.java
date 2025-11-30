package com.example.ca.cli.commands;

import com.example.ca.domain.contenido.ContenidoAudiovisual;
import com.example.ca.service.ContenidoService;

public class ListContenidosCommand {
    private final ContenidoService service;
    public ListContenidosCommand(ContenidoService service) { this.service = service; }

    public void execute() {
        System.out.println("Contenidos:");
        for (ContenidoAudiovisual c : service.listAll()) {
            System.out.println("- " + c);
        }
    }
}