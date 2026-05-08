package com.instituto.api.controller;

import com.instituto.api.service.AulaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para la gestión de asientos del aula.
 * Parte 2: Arreglo Bidimensional (5 x 15)
 */
@RestController
@RequestMapping("/aula")
public class AulaController {

    private final AulaService aulaService;

    public AulaController(AulaService aulaService) {
        this.aulaService = aulaService;
    }

    /**
     * GET /aula
     * Muestra la matriz completa del aula (0=libre, 1=ocupado).
     */
    @GetMapping
    public ResponseEntity<List<String>> mostrarAula() {
        List<String> resultado = aulaService.mostrarMatriz();
        return ResponseEntity.ok(resultado);
    }

    /**
     * GET /aula/ocupados
     * Muestra la cantidad de asientos ocupados.
     */
    @GetMapping("/ocupados")
    public ResponseEntity<String> asientosOcupados() {
        String resultado = aulaService.obtenerResumenOcupados();
        return ResponseEntity.ok(resultado);
    }

    /**
     * GET /aula/ocupar?fila=1&columna=2
     * Ocupa el asiento en la posición indicada.
     */
    @GetMapping("/ocupar")
    public ResponseEntity<String> ocuparAsiento(@RequestParam int fila, @RequestParam int columna) {
        String resultado = aulaService.ocuparAsiento(fila, columna);
        return ResponseEntity.ok(resultado);
    }

    /**
     * GET /aula/liberar?fila=1&columna=2
     * Libera el asiento en la posición indicada.
     */
    @GetMapping("/liberar")
    public ResponseEntity<String> liberarAsiento(@RequestParam int fila, @RequestParam int columna) {
        String resultado = aulaService.liberarAsiento(fila, columna);
        return ResponseEntity.ok(resultado);
    }
}
