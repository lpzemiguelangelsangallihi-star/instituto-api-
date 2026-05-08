package com.instituto.api.controller;

import com.instituto.api.service.CalificacionesService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para la gestión de calificaciones.
 * Parte 1: Arreglo Unidimensional (110 posiciones)
 */
@RestController
@RequestMapping("/notas")
public class CalificacionesController {

    private final CalificacionesService calificacionesService;

    public CalificacionesController(CalificacionesService calificacionesService) {
        this.calificacionesService = calificacionesService;
    }

    /**
     * GET /notas/agregar?valor=90
     * Agrega una calificación al arreglo.
     */
    @GetMapping("/agregar")
    public ResponseEntity<String> agregarNota(@RequestParam int valor) {
        String resultado = calificacionesService.agregarCalificacion(valor);
        return ResponseEntity.ok(resultado);
    }

    /**
     * GET /notas
     * Muestra todas las calificaciones registradas.
     */
    @GetMapping
    public ResponseEntity<List<String>> mostrarNotas() {
        List<String> resultado = calificacionesService.mostrarTodasLasCalificaciones();
        return ResponseEntity.ok(resultado);
    }

    /**
     * GET /notas/promedio
     * Calcula y muestra el promedio de las calificaciones.
     */
    @GetMapping("/promedio")
    public ResponseEntity<String> calcularPromedio() {
        String promedio = calificacionesService.calcularPromedio();
        return ResponseEntity.ok(promedio);
    }

    /**
     * GET /notas/max
     * Muestra las calificaciones mayores a 10.
     */
    @GetMapping("/max")
    public ResponseEntity<List<String>> notasMayorDeDiez() {
        List<String> resultado = calificacionesService.obtenerNotaMayorDeDiez();
        return ResponseEntity.ok(resultado);
    }

    /**
     * GET /notas/min
     * Muestra las calificaciones menores a 5.
     */
    @GetMapping("/min")
    public ResponseEntity<List<String>> notasMenorDeCinco() {
        List<String> resultado = calificacionesService.obtenerNotaMenorDeCinco();
        return ResponseEntity.ok(resultado);
    }
}
