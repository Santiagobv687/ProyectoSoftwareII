package com.example.proyectosoftwareii.model.entidades;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Usuario {
    private String idUsuario;
    private String nombre;
    private String correo;
    private String pais;
    private boolean sesionActiva;

    // relaciones
    private List<Busqueda> busquedas = new ArrayList<>();
    private List<Reserva> reservas = new ArrayList<>();

    public Usuario() {}

    public Usuario(String idUsuario, String nombre, String correo, String pais) {
        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.correo = correo;
        this.pais = pais;
        this.sesionActiva = false;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public boolean isSesionActiva() {
        return sesionActiva;
    }

    public void setSesionActiva(boolean sesionActiva) {
        this.sesionActiva = sesionActiva;
    }

    public List<Busqueda> getBusquedas() {
        return busquedas;
    }

    public List<Reserva> getReservas() {
        return reservas;
    }

    public void addBusqueda(Busqueda b) {
        if (b != null) {
            b.setUsuario(this);
            this.busquedas.add(b);
        }
    }

    public void addReserva(Reserva r) {
        if (r != null) {
            r.setUsuario(this);
            this.reservas.add(r);
        }
    }

    public void iniciarSesion() {
        this.sesionActiva = true;
    }

    public void cerrarSesion() {
        this.sesionActiva = false;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Usuario usuario = (Usuario) o;
        return Objects.equals(idUsuario, usuario.idUsuario);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idUsuario);
    }

    @Override
    public String toString() {
        return nombre + " <" + correo + ">";
    }
}
