package universidad.api.model;

import universidad.api.interfaces.Autenticable;
import universidad.api.interfaces.Notificable;

public class Estudiante extends Persona implements Autenticable, Notificable {

    private static final String USUARIO_CONSTANTE  = "estudiante";
    private static final String PASSWORD_CONSTANTE = "est123";
    private static final String FORMATO_NOTIFICACION = "[NOTIFICACIÓN → Estudiante %s]: %s";

    private String codigo;

    public Estudiante(String nombre, String correo, String codigo) {
        super(nombre, correo);
        this.codigo = codigo;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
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
}
