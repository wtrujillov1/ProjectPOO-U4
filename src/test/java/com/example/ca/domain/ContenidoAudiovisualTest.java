package com.example.ca.domain;

import com.example.ca.domain.contenido.Pelicula;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class ContenidoAudiovisualTest {

    @Test
    void peliculaValida() {
        Pelicula p = new Pelicula("P1","Titulo",1999,120,"Accion",8.5,"Director");
        Assertions.assertEquals("PELICULA", p.getTipo());
        Assertions.assertEquals(120, p.getDuracionMinutos());
    }

    @Test
    void calificacionInvalida() {
        Assertions.assertThrows(IllegalArgumentException.class, () ->
            new Pelicula("P1","Titulo",1999,120,"Accion",11.0,"Director")
        );
    }

    @Test
    void anioInvalido() {
        Assertions.assertThrows(IllegalArgumentException.class, () ->
            new Pelicula("P1","Titulo",1800,120,"Accion",7.0,"Director")
        );
    }
}