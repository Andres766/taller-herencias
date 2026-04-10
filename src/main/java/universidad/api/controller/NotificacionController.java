package universidad.api.controller;

import universidad.api.service.NotificacionService;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/notificacion")
public class NotificacionController {

    private static final String ROL_KEY = "rol";
    private static final String MENSAJE_KEY = "mensaje";
    private static final String DESTINATARIO_KEY = "destinatario";
    private static final String ASUNTO_KEY = "asunto";
    private static final String CUERPO_KEY = "cuerpo";

    private final NotificacionService notificacionService;

    public NotificacionController(NotificacionService notificacionService) {
        this.notificacionService = notificacionService;
    }

    @PostMapping("/enviar")
    public Map<String, String> enviarNotificacion(@RequestBody Map<String, String> body) {
        String rol = body.getOrDefault(ROL_KEY, "");
        String mensaje = body.getOrDefault(MENSAJE_KEY, "");
        String resultado = notificacionService.enviarNotificacion(rol, mensaje);

        return Map.of(MENSAJE_KEY, resultado);
    }

    @PostMapping("/correo")
    public Map<String, String> enviarCorreo(@RequestBody Map<String, String> body) {
        String destinatario = body.getOrDefault(DESTINATARIO_KEY, "");
        String asunto = body.getOrDefault(ASUNTO_KEY, "");
        String cuerpo = body.getOrDefault(CUERPO_KEY, "");
        String resultado = notificacionService.enviarCorreoReal(destinatario, asunto, cuerpo);

        return Map.of(MENSAJE_KEY, resultado);
    }
}
