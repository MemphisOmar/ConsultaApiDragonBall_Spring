package com.aluracursos.DragonBallApi_Spring.principal;

import com.aluracursos.DragonBallApi_Spring.model.DatosPersonajes;
import com.aluracursos.DragonBallApi_Spring.service.ApiConsume;
import com.aluracursos.DragonBallApi_Spring.service.ConvierteDatos;

import java.util.*;

public class Principal {
    private static final String URL_BASE = "https://dragonball-api.com/api/";
    private ApiConsume apiConsume = new ApiConsume();
    private ConvierteDatos conversor = new ConvierteDatos();
    private Scanner teclado = new Scanner(System.in);

    public void muestraMenu() {
        List<DatosPersonajes> todosLosPersonajes = obtenerTodosLosPersonajes();

        todosLosPersonajes.forEach(p -> System.out.println(p));

        System.out.println("\nTop 5 personajes con mayor nivel de KI:");
        todosLosPersonajes.stream()
                .sorted(Comparator.comparing(this::convertirKiANumero).reversed())
                .limit(5)
                .forEach(p -> System.out.println(p.nombre() + " - KI: " + p.ki()));

        //Busqueda por raza "https://dragonball-api.com/api/characters?race=Saiyan"
        //Human,Saiyan,Namekian Majin ,Frieza Race Android ,Jiren Race,God Angel ,Evil ,Nucleico ,Nucleico benigno ,Unknown
        System.out.println("Ingresa una raza para buscar personajes (Human, Saiyan, Name, etc.): ");
        String razaBusqueda = teclado.nextLine().trim();
        String json = apiConsume.obtenerDatos(URL_BASE + "characters?race=" + razaBusqueda);
        DatosPersonajes[] personajesPorRaza = conversor.convierteDatos(json, DatosPersonajes[].class);
        List<DatosPersonajes> personajesRaza = todosLosPersonajes.stream()
                .filter(p -> p.raza() != null && p.raza().toUpperCase().contains(razaBusqueda.toUpperCase()))
                .toList();
        if (!personajesRaza.isEmpty()) {
            System.out.println("Personajes de la raza " + razaBusqueda + ":");
            personajesRaza.forEach(p -> System.out.println(p.nombre() + " - Raza: " + p.raza()));
        } else {
            System.out.println("No se encontraron personajes de la raza " + razaBusqueda);
        }

        //Trabajando con estadisticas
        DoubleSummaryStatistics est = todosLosPersonajes.stream()
                .filter(p -> {
                    try {
                        convertirKiANumero(p);
                        return true;
                    } catch (Exception e) {
                        return false;
                    }
                })
                .mapToDouble(this::convertirKiANumero)
                .summaryStatistics();
        System.out.println("Mayor nivel de KI: " + est.getMax());
        System.out.println("Menor nivel de KI: " + est.getMin());
        System.out.println("Promedio de nivel de KI: " + est.getAverage());
        System.out.println("Datos estadisticos del nivel de KI: " + est);
    }













    private List<DatosPersonajes> obtenerTodosLosPersonajes() {
        List<DatosPersonajes> personajes = new ArrayList<>();
        int id = 1;

        while (true) {
            try {
                String url = URL_BASE + "characters/" + id;
                var json = apiConsume.obtenerDatos(url);

                if (json.contains("Character ID not found")) {
                    break;
                }

                DatosPersonajes personaje = conversor.convierteDatos(json, DatosPersonajes.class);
                personajes.add(personaje);
                id++;
            } catch (Exception e) {
                break;
            }
        }

        System.out.println("Total de personajes obtenidos: " + personajes.size());
        return personajes;
    }

    private long convertirKiANumero(DatosPersonajes personaje) {
        String ki = personaje.ki();
        if (ki == null || ki.isEmpty()) {
            return 0;
        }

        ki = ki.replace(".", "").replace(",", "").trim();

        long multiplicador = 1;
        if (ki.toLowerCase().contains("billion")) {
            multiplicador = 1_000_000_000L;
            ki = ki.toLowerCase().replace("billion", "").trim();
        } else if (ki.toLowerCase().contains("million")) {
            multiplicador = 1_000_000L;
            ki = ki.toLowerCase().replace("million", "").trim();
        } else if (ki.toLowerCase().contains("trillion")) {
            multiplicador = 1_000_000_000_000L;
            ki = ki.toLowerCase().replace("trillion", "").trim();
        }

        try {
            return (long) (Double.parseDouble(ki) * multiplicador);
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}