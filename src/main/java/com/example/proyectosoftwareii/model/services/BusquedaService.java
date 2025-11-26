package com.example.proyectosoftwareii.model.services;

import com.example.proyectosoftwareii.model.entidades.Alojamiento;
import com.example.proyectosoftwareii.model.entidades.Busqueda;
import com.example.proyectosoftwareii.model.repository.AlojamientoRepository;

import java.util.List;

public class BusquedaService {

    private final AlojamientoRepository alojamientoRepo;

    public BusquedaService(AlojamientoRepository alojamientoRepo) {
        this.alojamientoRepo = alojamientoRepo;
    }

    /**
     * Ejecuta una búsqueda sencilla: devuelve alojamientos disponibles en la ciudad del destino.
     * Puedes enriquecerlo con filtros, rango de precio, tipo, etc.
     */
    public List<Alojamiento> buscar(Busqueda busqueda) {
        if (busqueda == null || busqueda.getDestino() == null) {
            return List.of();
        }
        String ciudad = busqueda.getDestino().getNombre();
        return alojamientoRepo.findByCiudadAndDisponibilidad(ciudad);
    }
}
