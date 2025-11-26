package com.example.proyectosoftwareii.model.entidades;

import java.time.LocalDate;
import java.util.Objects;

public class Reserva {
    private String idReserva;
    private LocalDate fechaCreacion;
    private EstadoReserva estado;

    // relaciones
    private Usuario usuario;
    private Alojamiento alojamiento;

    public Reserva() {}

    public Reserva(String idReserva, LocalDate fechaCreacion, EstadoReserva estado,
                   Usuario usuario, Alojamiento alojamiento) {
        this.idReserva = idReserva;
        this.fechaCreacion = fechaCreacion;
        this.estado = estado;
        this.usuario = usuario;
        this.alojamiento = alojamiento;
    }

    public String getIdReserva() {
        return idReserva;
    }

    public void setIdReserva(String idReserva) {
        this.idReserva = idReserva;
    }

    public LocalDate getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDate fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public EstadoReserva getEstado() {
        return estado;
    }

    public void setEstado(EstadoReserva estado) {
        this.estado = estado;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Alojamiento getAlojamiento() {
        return alojamiento;
    }

    public void setAlojamiento(Alojamiento alojamiento) {
        this.alojamiento = alojamiento;
    }

    public void confirmar() {
        if (estado == EstadoReserva.CANCELADA) {
            throw new IllegalStateException("No se puede confirmar una reserva cancelada");
        }
        this.estado = EstadoReserva.CONFIRMADA;
    }

    public void cancelar() {
        if (estado == EstadoReserva.CONFIRMADA) {
            // regla de negocio simple: permitir, se puede ajustar
        }
        this.estado = EstadoReserva.CANCELADA;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Reserva reserva = (Reserva) o;
        return Objects.equals(idReserva, reserva.idReserva);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idReserva);
    }

    @Override
    public String toString() {
        return "Reserva{" +
                "idReserva='" + idReserva + '\'' +
                ", fechaCreacion=" + fechaCreacion +
                ", estado=" + estado +
                ", alojamiento=" + alojamiento +
                '}';
    }
}
