package com.example.proyectosoftwareii.model.services;

import com.example.proyectosoftwareii.model.entidades.Alojamiento;
import com.example.proyectosoftwareii.model.entidades.EstadoReserva;
import com.example.proyectosoftwareii.model.entidades.Reserva;
import com.example.proyectosoftwareii.model.entidades.Usuario;
import com.example.proyectosoftwareii.model.repository.AlojamientoRepository;
import com.example.proyectosoftwareii.model.repository.ReservaRepository;

import java.time.LocalDate;
import java.util.UUID;

public class ReservaService {

    private final ReservaRepository reservaRepo;
    private final AlojamientoRepository alojamientoRepo;

    public ReservaService(ReservaRepository reservaRepo, AlojamientoRepository alojamientoRepo) {
        this.reservaRepo = reservaRepo;
        this.alojamientoRepo = alojamientoRepo;
    }

    public Reserva crearReserva(Usuario usuario, Alojamiento alojamiento) {
        if (usuario == null) throw new IllegalArgumentException("Usuario requerido");
        if (alojamiento == null || !alojamiento.esReservable())
            throw new IllegalArgumentException("Alojamiento no disponible");

        Reserva r = new Reserva(UUID.randomUUID().toString(), LocalDate.now(),
                EstadoReserva.PENDIENTE, usuario, alojamiento);

        // persistir reserva simple
        reservaRepo.save(r);

        // marcar alojamiento no disponible si quieres (simplificación):
        alojamiento.setDisponibilidad(false);
        alojamientoRepo.save(alojamiento);

        // asociar al usuario
        usuario.addReserva(r);

        return r;
    }

    public void confirmarReserva(String idReserva) {
        Reserva r = reservaRepo.findById(idReserva).orElseThrow();
        r.confirmar();
        reservaRepo.save(r);
    }

    public void cancelarReserva(String idReserva) {
        Reserva r = reservaRepo.findById(idReserva).orElseThrow();
        r.cancelar();
        reservaRepo.save(r);
    }
}
