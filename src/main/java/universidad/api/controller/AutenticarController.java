package universidad.api.controller;

import universidad.api.service.AuthService;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AutenticarController {

    private static final String ROL_KEY = "rol";
    private static final String USUARIO_KEY = "usuario";
    private static final String PASSWORD_KEY = "password";
    private static final String ESTADO_KEY = "estado";
    private static final String MENSAJE_KEY = "mensaje";

    private final AuthService authService;

    public AutenticarController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody Map<String, String> body) {
        String rol = body.getOrDefault(ROL_KEY, "");
        String usuario = body.getOrDefault(USUARIO_KEY, "");
        String password = body.getOrDefault(PASSWORD_KEY, "");
        String mensaje = authService.autenticar(rol, usuario, password);
        String estado = mensaje.startsWith("Autenticado") ? "exito" : "error";

        return Map.of(ESTADO_KEY, estado, MENSAJE_KEY, mensaje);
    }
}
