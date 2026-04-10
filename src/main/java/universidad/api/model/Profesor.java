package universidad.api.model;

import universidad.api.interfaces.Autenticable;
import universidad.api.interfaces.Evaluador;
import universidad.api.interfaces.Notificable;

public class Profesor extends Persona implements Autenticable, Notificable, Evaluador {

    private static final String USUARIO_CONSTANTE  = "profesor";
    private static final String PASSWORD_CONSTANTE = "prof123";
    private static final String FORMATO_NOTIFICACION = "[NOTIFICACIÓN → Profesor %s]: %s";
    private static final String FORMATO_EVALUACION = "Profesor %s evalúa a %s con nota: %s";

    private String especialidad;

    public Profesor(String nombre, String correo, String especialidad) {
        super(nombre, correo);
        this.especialidad = especialidad;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    @Override
    public boolean login(String usuario, String password) {
        boolean usuarioValido = USUARIO_CONSTANTE.equals(usuario);
        boolean passwordValido = PASSWORD_CONSTANTE.equals(password);

        return usuarioValido && passwordValido;
    }

    @Override
    public void enviarNotificacion(String mensaje) {
        System.out.println(FORMATO_NOTIFICACION.formatted(getNombre(), mensaje));
    }

    @Override
    public void evaluar(Estudiante estudiante, double nota) {
        String mensaje = FORMATO_EVALUACION.formatted(getNombre(), estudiante.getNombre(), nota);
        System.out.println(mensaje);
    }
}
