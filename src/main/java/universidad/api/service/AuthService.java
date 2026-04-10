package universidad.api.service;

import universidad.api.model.Administrativo;
import universidad.api.model.Estudiante;
import universidad.api.model.Profesor;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final Estudiante estudiante;
    private final Profesor profesor;
    private final Administrativo administrativo;

    public AuthService() {
        this.estudiante = new Estudiante("María López", "maria@uni.edu", "EST-001");
        this.profesor = new Profesor("Carlos Ruiz", "carlos@uni.edu", "Ingeniería de Software");
        this.administrativo = new Administrativo("Ana Torres", "ana@uni.edu", "Registro");
    }

    public String autenticar(String rol, String usuario, String password) {
        String rolNormalizado = rol.toLowerCase();

        return switch (rolNormalizado) {
            case "estudiante" -> autenticarEstudiante(usuario, password);
            case "profesor" -> autenticarProfesor(usuario, password);
            case "admin" -> autenticarAdministrativo(usuario, password);
            default -> "Rol desconocido: " + rol;
        };
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public Profesor getProfesor() {
        return profesor;
    }

    public Administrativo getAdministrativo() {
        return administrativo;
    }

    private String autenticarEstudiante(String usuario, String password) {
        if (estudiante.login(usuario, password)) {
            return "Autenticado con éxito como Estudiante: " + estudiante.getNombre();
        }

        return "Credenciales incorrectas para Estudiante";
    }

    private String autenticarProfesor(String usuario, String password) {
        if (profesor.login(usuario, password)) {
            return "Autenticado con éxito como Profesor: " + profesor.getNombre();
        }

        return "Credenciales incorrectas para Profesor";
    }

    private String autenticarAdministrativo(String usuario, String password) {
        if (administrativo.login(usuario, password)) {
            return "Autenticado con éxito como Administrativo: " + administrativo.getNombre();
        }

        return "Credenciales incorrectas para Administrativo";
    }
}
