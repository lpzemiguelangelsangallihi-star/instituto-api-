package com.instituto.api.controller;

import com.instituto.api.service.EstudiantesService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para la gestión de estudiantes.
 * Parte 3: Lista Enlazada con ordenamiento Bubble Sort.
 */
@RestController
@RequestMapping("/estudiantes")
public class EstudiantesController {

    private final EstudiantesService estudiantesService;

    public EstudiantesController(EstudiantesService estudiantesService) {
        this.estudiantesService = estudiantesService;
    }

    /**
     * GET /estudiantes/agregar?nombre=Ana&puntaje=95&id=1
     * Agrega un nuevo estudiante a la lista enlazada.
     */
    @GetMapping("/agregar")
    public ResponseEntity<String> agregarEstudiante(
            @RequestParam int id,
            @RequestParam String nombre,
            @RequestParam int puntaje) {
        String resultado = estudiantesService.agregarEstudiante(id, nombre, puntaje);
        return ResponseEntity.ok(resultado);
    }

    /**
     * GET /estudiantes
     * Muestra todos los estudiantes registrados en la lista enlazada.
     */
    @GetMapping
    public ResponseEntity<List<String>> mostrarEstudiantes() {
        List<String> resultado = estudiantesService.mostrarEstudiantes();
        return ResponseEntity.ok(resultado);
    }

    /**
     * GET /estudiantes/ordenados
     * Muestra los estudiantes aprobados ordenados de mayor a menor puntaje (Bubble Sort).
     */
    @GetMapping("/ordenados")
    public ResponseEntity<List<String>> mostrarOrdenados() {
        List<String> resultado = estudiantesService.mostrarOrdenados();
        return ResponseEntity.ok(resultado);
    }

    /**
     * GET /estudiantes/buscar/{nombre}
     * Busca un estudiante por nombre.
     */
    @GetMapping("/buscar/{nombre}")
    public ResponseEntity<String> buscarEstudiante(@PathVariable String nombre) {
        String resultado = estudiantesService.buscarEstudiante(nombre);
        return ResponseEntity.ok(resultado);
    }
}
