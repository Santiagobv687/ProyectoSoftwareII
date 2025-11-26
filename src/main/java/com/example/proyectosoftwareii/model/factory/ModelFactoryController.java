package com.example.proyectosoftwareii.model.factory;

import com.example.proyectosoftwareii.model.entidades.Alojamiento;
import com.example.proyectosoftwareii.model.entidades.Busqueda;
import com.example.proyectosoftwareii.model.entidades.Reserva;
import com.example.proyectosoftwareii.model.entidades.Usuario;
import com.example.proyectosoftwareii.model.repository.AlojamientoRepository;
import com.example.proyectosoftwareii.model.repository.ReservaRepository;
import com.example.proyectosoftwareii.model.repository.UsuarioRepository;
import com.example.proyectosoftwareii.model.services.BusquedaService;
import com.example.proyectosoftwareii.model.services.ReservaService;

import java.util.List;
import java.util.UUID;

public class ModelFactoryController {

    private static ModelFactoryController instance;

    // Repositorios
    private final UsuarioRepository usuarioRepo = new UsuarioRepository();
    private final AlojamientoRepository alojamientoRepo = new AlojamientoRepository();
    private final ReservaRepository reservaRepo = new ReservaRepository();

    // Servicios
    private final BusquedaService busquedaService = new BusquedaService(alojamientoRepo);
    private final ReservaService reservaService = new ReservaService(reservaRepo, alojamientoRepo);

    // Rutas de archivos TXT (modifica según tu proyecto)
    private final String USUARIOS_FILE = "src/main/resources/com/example/proyectosoftwareii/data/usuarios.txt";
    private final String ALOJAMIENTOS_FILE = "src/main/resources/com/example/proyectosoftwareii/data/alojamientos.txt";
    private final String RESERVAS_FILE = "src/main/resources/com/example/proyectosoftwareii/data/reservas.txt";

    private Usuario usuarioActual;

    public Usuario getUsuarioActual() {
        return usuarioActual;
    }

    public void setUsuarioActual(Usuario usuario) {
        this.usuarioActual = usuario;
    }

    /**
     * Constructor privado → Singleton
     * Carga automática de archivos TXT al iniciar.
     */
    private ModelFactoryController() {

        System.out.println("Cargando datos desde archivos TXT...");

        usuarioRepo.loadFromFile(USUARIOS_FILE);
        alojamientoRepo.loadFromFile(ALOJAMIENTOS_FILE);

        reservaRepo.loadFromFile(
                RESERVAS_FILE,
                usuarioRepo,
                alojamientoRepo
        );

        System.out.println("Datos cargados correctamente.");
    }

    /**
     * Obtención de la instancia del Singleton.
     */
    public static synchronized ModelFactoryController getInstance() {
        if (instance == null) {
            instance = new ModelFactoryController();
        }
        return instance;
    }

    // ------------------------------------------------------------------------------
    //                     MÉTODOS EXPUESTOS PARA LOS CONTROLADORES
    // ------------------------------------------------------------------------------

    /**
     * Ejecuta la búsqueda de alojamientos según los parámetros en el objeto Busqueda.
     */
    public List<Alojamiento> realizarBusqueda(Busqueda busqueda) {

        if (busqueda == null || busqueda.getDestino() == null) {
            return List.of();
        }

        // Si tiene usuario, registrar la búsqueda en su historial
        if (busqueda.getUsuario() != null) {
            Usuario u = busqueda.getUsuario();
            u.addBusqueda(busqueda);
            usuarioRepo.save(u);
        }

        return busquedaService.buscar(busqueda);
    }

    /**
     * Crear un usuario desde la UI (ejemplo desde formulario)
     */
    public Usuario crearUsuario(String nombre, String correo, String pais) {

        Usuario u = new Usuario(
                UUID.randomUUID().toString(),
                nombre,
                correo,
                pais
        );

        usuarioRepo.save(u);
        usuarioRepo.saveToFile(USUARIOS_FILE);

        return u;
    }


    /**
     * Buscar un usuario por su correo electrónico
     */
    public Usuario buscarUsuarioPorCorreo(String correo) {
        return usuarioRepo.findByCorreo(correo).orElse(null);
    }

    /**
     * Permite que la UI obtenga todos los alojamientos
     */
    public List<Alojamiento> obtenerTodosAlojamientos() {
        return alojamientoRepo.findAll();
    }

    /**
     * Crear una reserva vinculada a un usuario y alojamiento.
     */
    public Reserva crearReserva(Usuario usuario, Alojamiento alojamiento) {

        Reserva r = reservaService.crearReserva(usuario, alojamiento);

        // Persistir en archivo
        reservaRepo.saveToFile(RESERVAS_FILE);
        alojamientoRepo.saveToFile(ALOJAMIENTOS_FILE);

        return r;
    }

    /**
     * Confirmar una reserva existente.
     */
    public void confirmarReserva(String idReserva) {
        reservaService.confirmarReserva(idReserva);
        reservaRepo.saveToFile(RESERVAS_FILE);
    }

    /**
     * Cancelar una reserva existente.
     */
    public void cancelarReserva(String idReserva) {
        reservaService.cancelarReserva(idReserva);
        reservaRepo.saveToFile(RESERVAS_FILE);
    }

    // ------------------------------------------------------------------------------
    //                     MÉTODOS DE APOYO (OPCIONALES)
    // ------------------------------------------------------------------------------

    /** Guardar todos los datos nuevamente en archivos */
    public void guardarTodo() {
        usuarioRepo.saveToFile(USUARIOS_FILE);
        alojamientoRepo.saveToFile(ALOJAMIENTOS_FILE);
        reservaRepo.saveToFile(RESERVAS_FILE);
    }
}