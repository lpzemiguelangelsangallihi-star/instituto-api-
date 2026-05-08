package com.instituto.api.model;

/**
 * Modelo que representa a un estudiante con nombre, puntaje e id.
 */
public class Estudiante {

    private int id;
    private String nombre;
    private int puntaje;

    public Estudiante(int id, String nombre, int puntaje) {
        this.id = id;
        this.nombre = nombre;
        this.puntaje = puntaje;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getPuntaje() {
        return puntaje;
    }

    public void setPuntaje(int puntaje) {
        this.puntaje = puntaje;
    }

    @Override
    public String toString() {
        return "Estudiante{id=" + id + ", nombre='" + nombre + "', puntaje=" + puntaje + "}";
    }
}
