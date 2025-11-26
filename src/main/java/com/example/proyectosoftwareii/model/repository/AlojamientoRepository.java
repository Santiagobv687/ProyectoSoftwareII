package com.example.proyectosoftwareii.model.repository;


import com.example.proyectosoftwareii.model.entidades.Alojamiento;

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Repositorio de alojamientos usando almacenamiento en memoria
 * con carga y guardado desde archivos TXT.
 */
public class AlojamientoRepository {

    private final List<Alojamiento> data = new ArrayList<>();

    /** Guarda o actualiza un alojamiento */
    public void save(Alojamiento a) {
        data.removeIf(x -> x.getIdAlojamiento().equals(a.getIdAlojamiento()));
        data.add(a);
    }

    /** Cargar todos los alojamientos desde un archivo TXT */
    public void loadFromFile(String filename) {
        data.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {

            String line;
            while ((line = br.readLine()) != null) {

                String[] parts = line.split(";");
                if (parts.length < 7) continue;

                Alojamiento a = new Alojamiento(
                        parts[0],                             // id
                        parts[1],                             // nombre
                        parts[2],                             // ciudad
                        parts[3],                             // tipo
                        Double.parseDouble(parts[4]),         // precio
                        Double.parseDouble(parts[5]),         // calificación
                        Boolean.parseBoolean(parts[6])        // disponibilidad
                );

                save(a);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /** Guardar todos los alojamientos en archivo TXT */
    public void saveToFile(String filename) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(filename))) {

            for (Alojamiento a : data) {
                pw.println(
                        a.getIdAlojamiento() + ";" +
                                a.getNombre() + ";" +
                                a.getCiudad() + ";" +
                                a.getTipo() + ";" +
                                a.getPrecio() + ";" +
                                a.getCalificacion() + ";" +
                                a.isDisponibilidad()
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Optional<Alojamiento> findById(String id) {
        return data.stream()
                .filter(a -> a.getIdAlojamiento().equals(id))
                .findFirst();
    }

    public List<Alojamiento> findAll() {
        return new ArrayList<>(data);
    }

    /** Buscar alojamientos disponibles por ciudad */
    public List<Alojamiento> findByCiudadAndDisponibilidad(String ciudad) {
        return data.stream()
                .filter(a ->
                        a.getCiudad().equalsIgnoreCase(ciudad)
                                && a.isDisponibilidad())
                .collect(Collectors.toList());
    }

    public void saveAll(List<Alojamiento> alojamientos) {
        data.clear();
        data.addAll(alojamientos);
    }
}
