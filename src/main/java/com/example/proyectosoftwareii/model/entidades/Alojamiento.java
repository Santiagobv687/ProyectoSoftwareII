package com.example.proyectosoftwareii.model.entidades;

import java.util.Objects;

public class Alojamiento {
    private String idAlojamiento;
    private String nombre;
    private String ciudad;
    private String tipo; // hotel, apartamento, hostal
    private double precio; // precio por noche
    private double calificacion;
    private boolean disponibilidad; // indicador simplificado

    public Alojamiento() {}

    public Alojamiento(String idAlojamiento, String nombre, String ciudad,
                       String tipo, double precio, double calificacion, boolean disponibilidad) {
        this.idAlojamiento = idAlojamiento;
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.tipo = tipo;
        this.precio = precio;
        this.calificacion = calificacion;
        this.disponibilidad = disponibilidad;
    }

    public String getIdAlojamiento() {
        return idAlojamiento;
    }

    public void setIdAlojamiento(String idAlojamiento) {
        this.idAlojamiento = idAlojamiento;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public double getCalificacion() {
        return calificacion;
    }

    public void setCalificacion(double calificacion) {
        this.calificacion = calificacion;
    }

    public boolean isDisponibilidad() {
        return disponibilidad;
    }

    public void setDisponibilidad(boolean disponibilidad) {
        this.disponibilidad = disponibilidad;
    }

    public boolean esReservable() {
        return disponibilidad;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Alojamiento that = (Alojamiento) o;
        return Objects.equals(idAlojamiento, that.idAlojamiento);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idAlojamiento);
    }

    @Override
    public String toString() {
        return nombre + " - " + ciudad + " (" + tipo + ") $" + precio;
    }
}