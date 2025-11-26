package com.example.proyectosoftwareii.model.repository;

import com.example.proyectosoftwareii.model.entidades.Usuario;

import java.io.*;
import java.util.*;

/**
 * Repositorio de usuarios con soporte para carga y guardado desde archivos TXT.
 */
public class UsuarioRepository {

    private final List<Usuario> data = new ArrayList<>();

    /** Insertar o actualizar usuario */
    public void save(Usuario u) {
        data.removeIf(x -> x.getIdUsuario().equals(u.getIdUsuario()));
        data.add(u);
    }

    /** Cargar usuarios desde un archivo */
    public void loadFromFile(String filename) {
        data.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {

            String line;
            while ((line = br.readLine()) != null) {

                String[] parts = line.split(";");
                if (parts.length < 4) continue;

                Usuario u = new Usuario(
                        parts[0],     // idUsuario
                        parts[1],     // nombre
                        parts[2],     // correo
                        parts[3]      // pais
                );

                save(u);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /** Guardar usuarios en archivo */
    public void saveToFile(String filename) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(filename))) {

            for (Usuario u : data) {
                pw.println(
                        u.getIdUsuario() + ";" +
                                u.getNombre() + ";" +
                                u.getCorreo() + ";" +
                                u.getPais()
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Optional<Usuario> findById(String id) {
        return data.stream()
                .filter(u -> u.getIdUsuario().equals(id))
                .findFirst();
    }

    public Optional<Usuario> findByCorreo(String correo) {
        return data.stream()
                .filter(u -> u.getCorreo().equalsIgnoreCase(correo))
                .findFirst();
    }

    public List<Usuario> findAll() {
        return new ArrayList<>(data);
    }
}
