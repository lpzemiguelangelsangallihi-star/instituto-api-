package com.instituto.api.service;

import com.instituto.api.estructuras.ListaEstudiantes;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Servicio que expone las operaciones de la lista enlazada de estudiantes.
 */
@Service
public class EstudiantesService {

    private final ListaEstudiantes lista = new ListaEstudiantes();

    public String agregarEstudiante(int id, String nombre, int puntaje) {
        if (nombre == null || nombre.isBlank()) {
            return "Error: El nombre no puede estar vacío.";
        }
        if (puntaje < 0 || puntaje > 100) {
            return "Error: El puntaje debe estar entre 0 y 100.";
        }
        return lista.insertarEstudiante(id, nombre, puntaje);
    }

    public List<String> mostrarEstudiantes() {
        return lista.mostrarEstudiantes();
    }

    public List<String> mostrarOrdenados() {
        return lista.mostrarOrdenadosPorPuntaje();
    }

    public String buscarEstudiante(String nombre) {
        return lista.buscarPorNombre(nombre);
    }
}
