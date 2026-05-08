package com.instituto.api.estructuras;

import com.instituto.api.model.Estudiante;

/**
 * Nodo de la lista enlazada simple.
 * Contiene un Estudiante y una referencia al siguiente nodo.
 */
public class Nodo {

    private Estudiante estudiante;
    private Nodo siguiente;

    public Nodo(Estudiante estudiante) {
        this.estudiante = estudiante;
        this.siguiente = null;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public void setEstudiante(Estudiante estudiante) {
        this.estudiante = estudiante;
    }

    public Nodo getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(Nodo siguiente) {
        this.siguiente = siguiente;
    }
}
