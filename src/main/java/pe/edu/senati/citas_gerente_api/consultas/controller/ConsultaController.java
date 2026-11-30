
package pe.edu.senati.citas_gerente_api.consultas.controller;

import pe.edu.senati.citas_gerente_api.consultas.dto.*;
import pe.edu.senati.citas_gerente_api.consultas.service.ConsultaService;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/consultas")
public class ConsultaController {

    private final ConsultaService consultaService;

    public ConsultaController(ConsultaService consultaService) {
        this.consultaService = consultaService;
    }

    // 1. Listar todas las consultas
    @GetMapping
    public ResponseEntity<List<ConsultaResponse>> listar() {

        return ResponseEntity.ok(consultaService.listar());
    }

    // 2. Obtener una consulta por ID
    @GetMapping("/{id}")
    public ResponseEntity<ConsultaResponse> obtener(
            @PathVariable("id") Long id) {

        return ResponseEntity.ok(consultaService.obtener(id));
    }

    // 3. Listar consultas de un cliente
    @GetMapping("/cliente/{clienteId}")
    public ResponseEntity<List<ConsultaResponse>> listarPorCliente(
            @PathVariable("clienteId") Long clienteId) {

        return ResponseEntity.ok(
                consultaService.listarPorCliente(clienteId));
    }

    // 4. Consultar avance del tratamiento
    @GetMapping("/{id}/avance")
    public ResponseEntity<List<AvanceResponse>> avance(
            @PathVariable("id") Long id) {

        return ResponseEntity.ok(consultaService.avance(id));
    }

    // 5. Registrar una consulta
    @PostMapping
    public ResponseEntity<ConsultaResponse> crear(
            @Valid @RequestBody ConsultaRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(consultaService.crear(request));
    }

    // 6. Eliminar una consulta
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @PathVariable("id") Long id) {

        consultaService.eliminar(id);

        return ResponseEntity.noContent().build();
    }
}

