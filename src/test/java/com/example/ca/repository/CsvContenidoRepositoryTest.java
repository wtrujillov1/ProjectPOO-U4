package com.example.ca.repository;

import com.example.ca.domain.contenido.ContenidoAudiovisual;
import com.example.ca.repository.csv.CsvContenidoRepository;
import org.junit.jupiter.api.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class CsvContenidoRepositoryTest {

    Path temp;

    @BeforeEach
    void setup() throws IOException {
        temp = Files.createTempFile("contenidos", ".csv");
        Files.writeString(temp, """
                PELICULA,P001,Test,2000,100,Drama,8.0,Director
                SERIE,S001,SerieTest,2010,45,Drama,9.0,3
                DOCUMENTAL,D001,DocTest,2005,60,Naturaleza,7.5,Tema
                """);
    }

    @AfterEach
    void tearDown() throws IOException {
        Files.deleteIfExists(temp);
    }

    @Test
    void readWrite() throws IOException {
        CsvContenidoRepository repo = new CsvContenidoRepository(temp);
        List<ContenidoAudiovisual> list = repo.findAll();
        assertEquals(3, list.size());

        // Save again (round-trip)
        repo.saveAll(list);
        List<ContenidoAudiovisual> list2 = repo.findAll();
        assertEquals(3, list2.size());
    }
}