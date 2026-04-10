package universidad.api.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class NotificacionService {

    private static final String ESTUDIANTE = "estudiante";
    private static final String PROFESOR = "profesor";
    private static final String ADMIN = "admin";

    private final AuthService authService;
    private final JavaMailSender mailSender;

    public NotificacionService(AuthService authService, JavaMailSender mailSender) {
        this.authService = authService;
        this.mailSender  = mailSender;
    }

    public String enviarNotificacion(String rol, String mensaje) {
        String rolNormalizado = rol.toLowerCase();

        return switch (rolNormalizado) {
            case ESTUDIANTE -> notificarEstudiante(mensaje);
            case PROFESOR -> notificarProfesor(mensaje);
            case ADMIN -> notificarAdministrativo(mensaje);
            default -> "Rol desconocido: " + rol;
        };
    }

    public String enviarCorreoReal(String destinatario, String asunto, String cuerpo) {
        SimpleMailMessage correo = new SimpleMailMessage();
        correo.setTo(destinatario);
        correo.setSubject(asunto);
        correo.setText(cuerpo);

        mailSender.send(correo);
        return "Correo enviado correctamente a: " + destinatario;
    }

    private String notificarEstudiante(String mensaje) {
        var estudiante = authService.getEstudiante();
        estudiante.enviarNotificacion(mensaje);
        return "Notificación enviada al estudiante: " + estudiante.getNombre();
    }

    private String notificarProfesor(String mensaje) {
        var profesor = authService.getProfesor();
        profesor.enviarNotificacion(mensaje);
        return "Notificación enviada al profesor: " + profesor.getNombre();
    }

    private String notificarAdministrativo(String mensaje) {
        var administrativo = authService.getAdministrativo();
        administrativo.enviarNotificacion(mensaje);
        return "Notificación enviada al administrativo: " + administrativo.getNombre();
    }
}
