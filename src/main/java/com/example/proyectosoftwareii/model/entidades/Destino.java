package com.example.proyectosoftwareii.model.entidades;

public class Destino {
    private String idDestino;
    private String nombre;
    private String tipoDestino; // ciudad / pais / hotel / region

    public Destino() {}

    public Destino(String idDestino, String nombre, String tipoDestino) {
        this.idDestino = idDestino;
        this.nombre = nombre;
        this.tipoDestino = tipoDestino;
    }

    public String getIdDestino() {
        return idDestino;
    }

    public void setIdDestino(String idDestino) {
        this.idDestino = idDestino;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipoDestino() {
        return tipoDestino;
    }

    public void setTipoDestino(String tipoDestino) {
        this.tipoDestino = tipoDestino;
    }
}