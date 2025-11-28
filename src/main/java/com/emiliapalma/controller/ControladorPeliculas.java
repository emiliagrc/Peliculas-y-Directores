package com.emiliapalma.controller;

import java.util.HashMap;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/peliculas")
public class ControladorPeliculas {

    private static HashMap<String, String> listaPeliculas = new HashMap<String, String>();

    public ControladorPeliculas() {
        listaPeliculas.put("Winnie the Pooh", "Don Hall");
        listaPeliculas.put("El zorro y el sabueso", "Ted Berman");
        listaPeliculas.put("Tarzán", "Kevin Lima");
        listaPeliculas.put("Mulán", "Barry Cook");
        listaPeliculas.put("Oliver", "Kevin Lima");
        listaPeliculas.put("Big Hero 6", "Don Hall");
    }

    @GetMapping("/")
    public String obtenerTodasLasPeliculas() {
        String peliculas = "";
        for (String pelicula : listaPeliculas.keySet()) {
            String director = listaPeliculas.get(pelicula);
            peliculas += pelicula + " " + director + "<br>";
        }
        return peliculas;
    }

    @GetMapping("/{nombre}")
    public String obtenerPeliculasPorNombre(@PathVariable String nombre) {
        for (String pelicula : listaPeliculas.keySet()) {
            if (pelicula.equalsIgnoreCase(nombre)) {
                String director = listaPeliculas.get(pelicula);
                return "Pelicula: " + pelicula + "Director: " + director;
            }
        }
        {
            return "La película no se encuentra en esta lista";
        }
    }

    @GetMapping("/director/{nombre}")
    public String buscarPeliculaPorDirector(@PathVariable String nombre) {
        String resultado = "";
        boolean encontrado = false;
        for (String pelicula : listaPeliculas.keySet()) {
            String director = listaPeliculas.get(pelicula);
            if(director.equalsIgnoreCase(nombre)){
                resultado += pelicula + "<br>";
                encontrado = true;
            }
        }
        if(!encontrado) {
    return "No contamos con películas de ese Director en nuestra lista";
        }
        return "Peliculas de " + nombre + "<br>" + resultado;
    }

}
