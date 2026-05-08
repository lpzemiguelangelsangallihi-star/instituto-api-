package com.instituto.api.service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * Servicio para gestionar calificaciones usando un arreglo unidimensional.
 * Almacena exactamente 110 calificaciones (índice 0 a 109).
 */
@Service
public class CalificacionesService {

    private static final int CAPACIDAD = 110;
    private final int[] calificaciones = new int[CAPACIDAD];
    private int totalInsertadas = 0;

    /**
     * Agrega una calificación al arreglo.
     * @param valor valor de la calificación (0-100)
     * @return mensaje indicando resultado
     */
    public String agregarCalificacion(int valor) {
        if (valor < 0 || valor > 100) {
            return "Error: La calificación debe estar entre 0 y 100.";
        }
        if (totalInsertadas >= CAPACIDAD) {
            return "Error: El arreglo está lleno. Capacidad máxima: " + CAPACIDAD + " calificaciones.";
        }
        calificaciones[totalInsertadas] = valor;
        totalInsertadas++;
        return "Calificación " + valor + " agregada en posición " + (totalInsertadas - 1) +
               ". Total registradas: " + totalInsertadas + "/" + CAPACIDAD;
    }

    /**
     * Retorna todas las calificaciones registradas.
     */
    public List<String> mostrarTodasLasCalificaciones() {
        List<String> resultado = new ArrayList<>();
        if (totalInsertadas == 0) {
            resultado.add("No hay calificaciones registradas.");
            return resultado;
        }
        resultado.add("Total de calificaciones registradas: " + totalInsertadas);
        for (int i = 0; i < totalInsertadas; i++) {
            resultado.add("Posición [" + i + "]: " + calificaciones[i]);
        }
        return resultado;
    }

    /**
     * Calcula el promedio de todas las calificaciones registradas.
     */
    public String calcularPromedio() {
        if (totalInsertadas == 0) {
            return "No hay calificaciones registradas para calcular el promedio.";
        }
        double suma = 0;
        for (int i = 0; i < totalInsertadas; i++) {
            suma += calificaciones[i];
        }
        double promedio = suma / totalInsertadas;
        return String.format("Promedio de %d calificaciones: %.2f", totalInsertadas, promedio);
    }

    /**
     * Obtiene la nota mayor de diez (mayor que 10).
     */
    public List<String> obtenerNotaMayorDeDiez() {
        List<String> resultado = new ArrayList<>();
        if (totalInsertadas == 0) {
            resultado.add("No hay calificaciones registradas.");
            return resultado;
        }
        resultado.add("Calificaciones mayores a 10:");
        boolean hayResultados = false;
        for (int i = 0; i < totalInsertadas; i++) {
            if (calificaciones[i] > 10) {
                resultado.add("Posición [" + i + "]: " + calificaciones[i]);
                hayResultados = true;
            }
        }
        if (!hayResultados) {
            resultado.add("Ninguna calificación es mayor a 10.");
        }
        return resultado;
    }

    /**
     * Obtiene la nota menor de cinco (menor que 5).
     */
    public List<String> obtenerNotaMenorDeCinco() {
        List<String> resultado = new ArrayList<>();
        if (totalInsertadas == 0) {
            resultado.add("No hay calificaciones registradas.");
            return resultado;
        }
        resultado.add("Calificaciones menores a 5:");
        boolean hayResultados = false;
        for (int i = 0; i < totalInsertadas; i++) {
            if (calificaciones[i] < 5) {
                resultado.add("Posición [" + i + "]: " + calificaciones[i]);
                hayResultados = true;
            }
        }
        if (!hayResultados) {
            resultado.add("Ninguna calificación es menor a 5.");
        }
        return resultado;
    }

    public int getTotalInsertadas() {
        return totalInsertadas;
    }
}
