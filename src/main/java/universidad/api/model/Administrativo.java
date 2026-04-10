package universidad.api.model;

import universidad.api.interfaces.Autenticable;
import universidad.api.interfaces.Aprobador;
import universidad.api.interfaces.Notificable;

public class Administrativo extends Persona implements Autenticable, Notificable, Aprobador {

    private static final String USUARIO_CONSTANTE  = "admin";
    private static final String PASSWORD_CONSTANTE = "adm123";
    private static final String FORMATO_NOTIFICACION = "[NOTIFICACIÓN → Administrativo %s]: %s";
    private static final String FORMATO_APROBACION = "Administrativo %s aprueba la solicitud: %s";

    private String area;

    public Administrativo(String nombre, String correo, String area) {
        super(nombre, correo);
        this.area = area;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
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
    public void aprobarSolicitud(String codigoSolicitud) {
        String mensaje = FORMATO_APROBACION.formatted(getNombre(), codigoSolicitud);
        System.out.println(mensaje);
    }
}
