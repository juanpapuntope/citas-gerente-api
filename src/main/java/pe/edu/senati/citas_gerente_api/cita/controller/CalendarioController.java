package pe.edu.senati.citas_gerente_api.cita.controller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.senati.citas_gerente_api.cita.dto.CalendarioCitaResponse;
import pe.edu.senati.citas_gerente_api.cita.service.CalendarioService;

@RestController
@RequestMapping("/api/calendario")
public class CalendarioController {

    private final CalendarioService calendarioService;

    public CalendarioController(CalendarioService calendarioService) {
        this.calendarioService = calendarioService;
    }

    @GetMapping
    public ResponseEntity<List<CalendarioCitaResponse>> obtenerCalendario(
            @RequestParam(required = false) Integer anio,
            @RequestParam(required = false) Integer mes) {
        return ResponseEntity.ok(calendarioService.obtenerCitasDelMes(anio, mes));
    }
}