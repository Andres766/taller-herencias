package universidad.api.controller;

import universidad.api.service.AprobacionService;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/aprobacion")
public class AprobacionController {

    private static final String CODIGO_SOLICITUD_KEY = "codigoSolicitud";
    private static final String RESULTADO_KEY = "resultado";

    private final AprobacionService aprobacionService;

    public AprobacionController(AprobacionService aprobacionService) {
        this.aprobacionService = aprobacionService;
    }

    @PostMapping("/aprobar")
    public Map<String, String> aprobar(@RequestBody Map<String, String> body) {
        String codigoSolicitud = body.getOrDefault(CODIGO_SOLICITUD_KEY, "");
        String resultado = aprobacionService.aprobarSolicitud(codigoSolicitud);

        return Map.of(RESULTADO_KEY, resultado);
    }
}
