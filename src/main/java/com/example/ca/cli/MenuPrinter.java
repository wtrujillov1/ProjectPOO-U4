package com.example.ca.cli;

public final class MenuPrinter {
    private MenuPrinter() {}

    public static void printMain() {
        System.out.println("""
        ===============================
        Sistema Contenido Audiovisual
        ===============================
        1) Listar contenidos
        2) Listar actores
        3) Listar investigadores
        4) Listar temporadas
        5) Agregar contenido
        6) Agregar actor
        7) Agregar investigador
        8) Agregar temporada
        9) Cargar todo desde CSV
        10) Guardar todo a CSV
        0) Salir
        """);
        System.out.print("Seleccione opción: ");
    }

    public static void printAgregarContenido() {
        System.out.println("""
        Agregar Contenido:
        1) Película
        2) Serie de TV
        3) Documental
        0) Cancelar
        """);
        System.out.print("Seleccione opción: ");
    }
}