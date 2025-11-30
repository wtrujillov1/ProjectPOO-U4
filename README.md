# Sistema de Contenido Audiovisual (Java, CLI, CSV, SOLID)

Este proyecto implementa un sistema de gestión de Contenido Audiovisual (Películas, Series de TV, Documentales, Actores, Temporadas e Investigadores) con:
- Interfaz de línea de comandos (CLI)
- Lectura y escritura de datos en archivos CSV
- Principios SOLID y Clean Code
- Pruebas unitarias con JUnit 5
- Arquitectura por capas (domain, repository, service, cli)

## Estructura del proyecto

```
contenido-audiovisual/
├─ pom.xml
├─ README.md
├─ data/
│  ├─ contenidos.csv
│  ├─ actores.csv
│  ├─ temporadas.csv
│  └─ investigadores.csv
├─ src/
│  ├─ main/java/com/example/ca/
│  │  ├─ App.java
│  │  ├─ cli/
│  │  │  ├─ ConsoleApp.java
│  │  │  ├─ MenuPrinter.java
│  │  │  └─ commands/
│  │  │     ├─ AddActorCommand.java
│  │  │     ├─ AddContenidoCommand.java
│  │  │     ├─ AddInvestigadorCommand.java
│  │  │     ├─ AddTemporadaCommand.java
│  │  │     ├─ ListActoresCommand.java
│  │  │     ├─ ListContenidosCommand.java
│  │  │     ├─ ListInvestigadoresCommand.java
│  │  │     ├─ ListTemporadasCommand.java
│  │  │     ├─ SaveAllCommand.java
│  │  │     └─ LoadAllCommand.java
│  │  ├─ domain/
│  │  │  ├─ contenido/
│  │  │  │  ├─ ContenidoAudiovisual.java
│  │  │  │  ├─ Pelicula.java
│  │  │  │  ├─ SerieTV.java
│  │  │  │  └─ Documental.java
│  │  │  ├─ persona/
│  │  │  │  ├─ Actor.java
│  │  │  │  └─ Investigador.java
│  │  │  └─ Serie/
│  │  │     └─ Temporada.java
│  │  ├─ repository/
│  │  │  ├─ ContenidoRepository.java
│  │  │  ├─ ActorRepository.java
│  │  │  ├─ InvestigadorRepository.java
│  │  │  ├─ TemporadaRepository.java
│  │  │  └─ csv/
│  │  │     ├─ CsvContenidoRepository.java
│  │  │     ├─ CsvActorRepository.java
│  │  │     ├─ CsvInvestigadorRepository.java
│  │  │     └─ CsvTemporadaRepository.java
│  │  ├─ service/
│  │  │  ├─ ContenidoService.java
│  │  │  ├─ ActorService.java
│  │  │  ├─ InvestigadorService.java
│  │  │  └─ TemporadaService.java
│  │  └─ util/
│  │     ├─ CsvReader.java
│  │     └─ CsvWriter.java
│  └─ test/java/com/example/ca/
│     ├─ domain/
│     │  └─ ContenidoAudiovisualTest.java
│     ├─ repository/
│     │  └─ CsvContenidoRepositoryTest.java
│     └─ service/
│        └─ ContenidoServiceTest.java
```

## CSV y formato

- `data/contenidos.csv`: tipo,id,titulo,anio,duracionMinutos,genero,calificacion,extra
  - tipo: PELICULA | SERIE | DOCUMENTAL
  - extra:
    - PELICULA: director
    - SERIE: numTemporadas
    - DOCUMENTAL: tema
- `data/actores.csv`: id,nombre,nacionalidad
- `data/investigadores.csv`: id,nombre,especialidad
- `data/temporadas.csv`: id,serieId,numero,episodios

Los IDs son Strings, únicos por entidad.

## Ejecutar

1. Requisitos: Java 17+ y Maven 3.8+
2. Compilar y test:
   ```
   mvn clean test
   ```
3. Ejecutar:
   ```
   mvn -q exec:java -Dexec.mainClass="com.example.ca.App"
   ```
4. Archivos de datos:
   - Por defecto, el CLI usa `data/*.csv`. Puedes cambiarlos desde el menú de carga/guardado.

## Principios aplicados

- SOLID
  - S: Cada clase tiene una responsabilidad específica (repositorio, servicio, CLI, utilidades).
  - O: Repositorios implementan interfaces; puedes cambiar la persistencia sin tocar servicios.
  - L: Sustitución de subtipos en contenido audiovisual (Pelicula, SerieTV, Documental).
  - I: Interfaces por entidad; consumidores no dependen de métodos que no usan.
  - D: Servicios dependen de abstracciones (repositories), no de implementaciones concretas.
- Clean Code
  - Nombres claros, métodos cortos, validaciones, manejo de errores con excepciones específicas.
  - DTO simple (dominio) con getters/setters inmutables donde corresponde.
- Tests
  - Unit tests para dominio, repositorio CSV y servicio de contenidos, con casos de éxito y error.

## Operaciones disponibles en CLI

- Listar contenidos/actores/investigadores/temporadas
- Agregar contenido (película, serie, documental)
- Agregar actor, investigador, temporada
- Cargar todo desde CSV
- Guardar todo en CSV

## Notas

- El sistema no implementa una base de datos; toda persistencia es a CSV.
- Las temporadas se asocian por `serieId` con contenidos de tipo `SERIE`.
- Se incluye validación básica de datos (no nulos, formatos simples).