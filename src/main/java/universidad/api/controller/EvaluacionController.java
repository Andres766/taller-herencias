package universidad.api.controller;

import universidad.api.service.EvaluacionService;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/evaluacion")
public class EvaluacionController {

    private static final String NOTA_KEY = "nota";
    private static final String RESULTADO_KEY = "resultado";

    private final EvaluacionService evaluacionService;

    public EvaluacionController(EvaluacionService evaluacionService) {
        this.evaluacionService = evaluacionService;
    }

    @PostMapping("/evaluar")
    public Map<String, String> evaluar(@RequestBody Map<String, Object> body) {
        Object valorNota = body.getOrDefault(NOTA_KEY, 0);
        double nota = Double.parseDouble(valorNota.toString());
        String resultado = evaluacionService.evaluar(nota);

        return Map.of(RESULTADO_KEY, resultado);
    }
}
