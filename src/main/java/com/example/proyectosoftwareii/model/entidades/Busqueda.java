package com.example.proyectosoftwareii.model.entidades;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Objects;

public class Busqueda {
    private String idBusqueda;
    private LocalDate fechaEntrada;
    private LocalDate fechaSalida;
    private int adultos;
    private int ninos;
    private int habitaciones;
    private boolean mascotas;
    private boolean vuelos;
    private boolean aptoEnteros;

    // relaciones
    private Destino destino;
    private Usuario usuario; // la búsqueda puede estar asociada a un usuario (si está logueado)

    public Busqueda() {}

    public Busqueda(String idBusqueda, Destino destino, LocalDate fechaEntrada, LocalDate fechaSalida,
                    int adultos, int ninos, int habitaciones) {
        this.idBusqueda = idBusqueda;
        this.destino = destino;
        this.fechaEntrada = fechaEntrada;
        this.fechaSalida = fechaSalida;
        this.adultos = adultos;
        this.ninos = ninos;
        this.habitaciones = habitaciones;
    }

    public String getIdBusqueda() {
        return idBusqueda;
    }

    public void setIdBusqueda(String idBusqueda) {
        this.idBusqueda = idBusqueda;
    }

    public LocalDate getFechaEntrada() {
        return fechaEntrada;
    }

    public void setFechaEntrada(LocalDate fechaEntrada) {
        this.fechaEntrada = fechaEntrada;
    }

    public LocalDate getFechaSalida() {
        return fechaSalida;
    }

    public void setFechaSalida(LocalDate fechaSalida) {
        this.fechaSalida = fechaSalida;
    }

    public int getAdultos() {
        return adultos;
    }

    public void setAdultos(int adultos) {
        this.adultos = adultos;
    }

    public int getNinos() {
        return ninos;
    }

    public void setNinos(int ninos) {
        this.ninos = ninos;
    }

    public int getHabitaciones() {
        return habitaciones;
    }

    public void setHabitaciones(int habitaciones) {
        this.habitaciones = habitaciones;
    }

    public Destino getDestino() {
        return destino;
    }

    public void setDestino(Destino destino) {
        this.destino = destino;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public boolean validarRangoFechas() {
        if (fechaEntrada == null || fechaSalida == null) return false;
        return fechaEntrada.isBefore(fechaSalida) && !fechaEntrada.isBefore(LocalDate.now());
    }

    public long calcularNoches() {
        if (fechaEntrada == null || fechaSalida == null) return 0;
        return ChronoUnit.DAYS.between(fechaEntrada, fechaSalida);
    }

    public boolean validarPasajeros() {
        if (adultos < 1) return false;
        if (habitaciones < 1) return false;
        if (ninos < 0) return false;
        // regla simple: al menos 1 persona por habitación (puedes ajustar)
        return (adultos + ninos) >= habitaciones;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Busqueda busqueda = (Busqueda) o;
        return Objects.equals(idBusqueda, busqueda.idBusqueda);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idBusqueda);
    }

    @Override
    public String toString() {
        return "Busqueda{" +
                "destino=" + destino +
                ", fechaEntrada=" + fechaEntrada +
                ", fechaSalida=" + fechaSalida +
                ", adultos=" + adultos +
                ", ninos=" + ninos +
                ", habitaciones=" + habitaciones +
                '}';
    }
}
