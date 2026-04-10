package universidad.api.service;

import universidad.api.model.Estudiante;
import org.springframework.stereotype.Service;

@Service
public class EvaluacionService {

    private final AuthService authService;

    public EvaluacionService(AuthService authService) {
        this.authService = authService;
    }

    public String evaluar(double nota) {
        if (nota < 0 || nota > 10) {
            return "La nota debe estar entre 0 y 10";
        }

        Estudiante estudiante = authService.getEstudiante();
        var profesor = authService.getProfesor();
        profesor.evaluar(estudiante, nota);

        String estado = nota >= 6.0 ? "APROBADO" : "REPROBADO";
        String nombreEstudiante = estudiante.getNombre();

        return "Evaluación registrada → " + nombreEstudiante + " | Nota: " + nota + " | Estado: " + estado;
    }
}
