package com.example.proyectosoftwareii.model.repository;

import com.example.proyectosoftwareii.model.entidades.Alojamiento;
import com.example.proyectosoftwareii.model.entidades.EstadoReserva;
import com.example.proyectosoftwareii.model.entidades.Reserva;
import com.example.proyectosoftwareii.model.entidades.Usuario;

import java.io.*;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Repositorio de reservas cargadas desde archivo.
 * Necesita acceso a otros repositorios para reconstruir relaciones.
 */
public class ReservaRepository {

    private final List<Reserva> data = new ArrayList<>();

    /** Guardar o actualizar reserva */
    public void save(Reserva r) {
        data.removeIf(x -> x.getIdReserva().equals(r.getIdReserva()));
        data.add(r);
    }

    /**
     * Cargar reservas desde archivo TXT.
     * Formato esperado:
     * idReserva;idUsuario;idAlojamiento;fecha;estado
     */
    public void loadFromFile(
            String filename,
            UsuarioRepository usuarioRepo,
            AlojamientoRepository alojamientoRepo
    ) {
        data.clear();

        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {

            String line;
            while ((line = br.readLine()) != null) {

                String[] parts = line.split(";");
                if (parts.length < 5) continue;

                String idReserva = parts[0];
                String idUsuario = parts[1];
                String idAlojamiento = parts[2];
                LocalDate fecha = LocalDate.parse(parts[3]);
                EstadoReserva estado = EstadoReserva.valueOf(parts[4]);

                // Buscar las referencias
                Usuario usuario = usuarioRepo.findById(idUsuario).orElse(null);
                Alojamiento alojamiento = alojamientoRepo.findById(idAlojamiento).orElse(null);

                Reserva r = new Reserva(
                        idReserva,
                        fecha,
                        estado,
                        usuario,
                        alojamiento
                );

                save(r);

                // opcional pero recomendado:
                if (usuario != null) usuario.addReserva(r);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /** Guardar reservas nuevamente en el archivo TXT */
    public void saveToFile(String filename) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(filename))) {

            for (Reserva r : data) {
                pw.println(
                        r.getIdReserva() + ";" +
                                (r.getUsuario() != null ? r.getUsuario().getIdUsuario() : "") + ";" +
                                (r.getAlojamiento() != null ? r.getAlojamiento().getIdAlojamiento() : "") + ";" +
                                r.getFechaCreacion() + ";" +
                                r.getEstado()
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Optional<Reserva> findById(String id) {
        return data.stream()
                .filter(r -> r.getIdReserva().equals(id))
                .findFirst();
    }

    public List<Reserva> findByUsuarioId(String idUsuario) {
        return data.stream()
                .filter(r -> r.getUsuario() != null
                        && r.getUsuario().getIdUsuario().equals(idUsuario))
                .collect(Collectors.toList());
    }

    public List<Reserva> findAll() {
        return new ArrayList<>(data);
    }
}

