package com.instituto.api.estructuras;

import com.instituto.api.model.Estudiante;

import java.util.ArrayList;
import java.util.List;

/**
 * Lista enlazada simple para almacenar estudiantes.
 * Incluye operaciones de inserción, búsqueda y ordenamiento por puntaje (Bubble Sort).
 */
public class ListaEstudiantes {

    private static final int PUNTAJE_MINIMO_APROBACION = 51;

    private Nodo cabeza;
    private int tamanio;

    public ListaEstudiantes() {
        this.cabeza = null;
        this.tamanio = 0;
    }

    /**
     * Inserta un nuevo estudiante al final de la lista.
     */
    public String insertarEstudiante(int id, String nombre, int puntaje) {
        // Verificar si ya existe el id
        Nodo actual = cabeza;
        while (actual != null) {
            if (actual.getEstudiante().getId() == id) {
                return "Error: Ya existe un estudiante con id=" + id;
            }
            actual = actual.getSiguiente();
        }

        Estudiante nuevo = new Estudiante(id, nombre, puntaje);
        Nodo nuevoNodo = new Nodo(nuevo);

        if (cabeza == null) {
            cabeza = nuevoNodo;
        } else {
            Nodo temp = cabeza;
            while (temp.getSiguiente() != null) {
                temp = temp.getSiguiente();
            }
            temp.setSiguiente(nuevoNodo);
        }
        tamanio++;
        return "Estudiante agregado: " + nuevo;
    }

    /**
     * Retorna todos los estudiantes de la lista.
     */
    public List<String> mostrarEstudiantes() {
        List<String> resultado = new ArrayList<>();
        if (cabeza == null) {
            resultado.add("No hay estudiantes registrados.");
            return resultado;
        }
        resultado.add("=== LISTA DE ESTUDIANTES (total: " + tamanio + ") ===");
        Nodo actual = cabeza;
        int pos = 1;
        while (actual != null) {
            Estudiante e = actual.getEstudiante();
            resultado.add(pos + ". ID: " + e.getId() +
                          " | Nombre: " + e.getNombre() +
                          " | Puntaje: " + e.getPuntaje());
            actual = actual.getSiguiente();
            pos++;
        }
        return resultado;
    }

    /**
     * Ordena los estudiantes aprobados (puntaje >= 51) de mayor a menor puntaje
     * usando el algoritmo Bubble Sort.
     * Solo muestra aprobados.
     */
    public List<String> mostrarOrdenadosPorPuntaje() {
        List<String> resultado = new ArrayList<>();

        // Extraer aprobados a un arreglo para ordenar
        List<Estudiante> aprobados = new ArrayList<>();
        Nodo actual = cabeza;
        while (actual != null) {
            if (actual.getEstudiante().getPuntaje() >= PUNTAJE_MINIMO_APROBACION) {
                aprobados.add(actual.getEstudiante());
            }
            actual = actual.getSiguiente();
        }

        if (aprobados.isEmpty()) {
            resultado.add("No hay estudiantes aprobados (puntaje >= " + PUNTAJE_MINIMO_APROBACION + ").");
            return resultado;
        }

        // Bubble Sort de mayor a menor
        int n = aprobados.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (aprobados.get(j).getPuntaje() < aprobados.get(j + 1).getPuntaje()) {
                    Estudiante temp = aprobados.get(j);
                    aprobados.set(j, aprobados.get(j + 1));
                    aprobados.set(j + 1, temp);
                }
            }
        }

        resultado.add("=== ESTUDIANTES APROBADOS - ORDENADOS DE MAYOR A MENOR PUNTAJE ===");
        resultado.add("(Puntaje mínimo de aprobación: " + PUNTAJE_MINIMO_APROBACION + ")");
        int pos = 1;
        for (Estudiante e : aprobados) {
            resultado.add(pos + ". ID: " + e.getId() +
                          " | Nombre: " + e.getNombre() +
                          " | Puntaje: " + e.getPuntaje());
            pos++;
        }
        return resultado;
    }

    /**
     * Busca un estudiante por nombre (búsqueda insensible a mayúsculas).
     */
    public String buscarPorNombre(String nombre) {
        if (cabeza == null) {
            return "No hay estudiantes registrados.";
        }
        Nodo actual = cabeza;
        List<String> encontrados = new ArrayList<>();
        while (actual != null) {
            if (actual.getEstudiante().getNombre().equalsIgnoreCase(nombre)) {
                Estudiante e = actual.getEstudiante();
                encontrados.add("ID: " + e.getId() +
                                " | Nombre: " + e.getNombre() +
                                " | Puntaje: " + e.getPuntaje() +
                                " | Estado: " + (e.getPuntaje() >= PUNTAJE_MINIMO_APROBACION ? "APROBADO" : "REPROBADO"));
            }
            actual = actual.getSiguiente();
        }
        if (encontrados.isEmpty()) {
            return "No se encontró ningún estudiante con nombre: " + nombre;
        }
        return "Estudiante(s) encontrado(s):\n" + String.join("\n", encontrados);
    }

    public int getTamanio() {
        return tamanio;
    }
}
