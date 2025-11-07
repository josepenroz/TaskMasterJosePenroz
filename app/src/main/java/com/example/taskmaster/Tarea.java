package com.example.taskmaster;


public class Tarea {
    private String descripcion;
    private String prioridad;
    private boolean completada;


    public Tarea(String descripcion, String prioridad, boolean completada) {
        this.descripcion = descripcion;
        this.prioridad = prioridad;
        this.completada = completada;
    }


    public String getDescripcion() {
        return descripcion;
    }

    public String getPrioridad() {
        return prioridad;
    }

    public boolean isCompletada() {
        return completada;
    }
}