package com.instituto.api.service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * Servicio para gestionar los asientos del aula usando un arreglo bidimensional.
 * Matriz de 5 filas x 15 columnas.
 * 0 = asiento libre, 1 = asiento ocupado.
 */
@Service
public class AulaService {

    private static final int FILAS = 5;
    private static final int COLUMNAS = 15;

    // 0 = libre, 1 = ocupado
    private final int[][] aula = new int[FILAS][COLUMNAS];

    /**
     * Ocupa un asiento en la posición indicada.
     */
    public String ocuparAsiento(int fila, int columna) {
        if (!esPosicionValida(fila, columna)) {
            return "Error: Posición inválida. Filas: 0-" + (FILAS - 1) + ", Columnas: 0-" + (COLUMNAS - 1);
        }
        if (aula[fila][columna] == 1) {
            return "El asiento [" + fila + "][" + columna + "] ya está ocupado.";
        }
        aula[fila][columna] = 1;
        return "Asiento [" + fila + "][" + columna + "] ocupado exitosamente.";
    }

    /**
     * Libera un asiento en la posición indicada.
     */
    public String liberarAsiento(int fila, int columna) {
        if (!esPosicionValida(fila, columna)) {
            return "Error: Posición inválida. Filas: 0-" + (FILAS - 1) + ", Columnas: 0-" + (COLUMNAS - 1);
        }
        if (aula[fila][columna] == 0) {
            return "El asiento [" + fila + "][" + columna + "] ya está libre.";
        }
        aula[fila][columna] = 0;
        return "Asiento [" + fila + "][" + columna + "] liberado exitosamente.";
    }

    /**
     * Muestra la matriz completa del aula.
     */
    public List<String> mostrarMatriz() {
        List<String> resultado = new ArrayList<>();
        resultado.add("=== DISTRIBUCIÓN DEL AULA (" + FILAS + " filas x " + COLUMNAS + " columnas) ===");
        resultado.add("  [0=libre | 1=ocupado]");
        resultado.add("");

        // Encabezado de columnas
        StringBuilder header = new StringBuilder("Fila |");
        for (int c = 0; c < COLUMNAS; c++) {
            header.append(String.format(" C%02d", c));
        }
        resultado.add(header.toString());
        resultado.add("     " + "-".repeat(COLUMNAS * 4));

        // Filas de la matriz
        for (int f = 0; f < FILAS; f++) {
            StringBuilder fila = new StringBuilder(String.format("  %d  |", f));
            for (int c = 0; c < COLUMNAS; c++) {
                fila.append("  ").append(aula[f][c]).append(" ");
            }
            resultado.add(fila.toString());
        }

        resultado.add("");
        resultado.add("Asientos ocupados: " + contarOcupados() + "/" + (FILAS * COLUMNAS));
        return resultado;
    }

    /**
     * Cuenta cuántos asientos están ocupados.
     */
    public int contarOcupados() {
        int count = 0;
        for (int f = 0; f < FILAS; f++) {
            for (int c = 0; c < COLUMNAS; c++) {
                if (aula[f][c] == 1) {
                    count++;
                }
            }
        }
        return count;
    }

    public String obtenerResumenOcupados() {
        int ocupados = contarOcupados();
        int total = FILAS * COLUMNAS;
        int libres = total - ocupados;
        return String.format("Asientos ocupados: %d | Libres: %d | Total: %d", ocupados, libres, total);
    }

    private boolean esPosicionValida(int fila, int columna) {
        return fila >= 0 && fila < FILAS && columna >= 0 && columna < COLUMNAS;
    }
}
