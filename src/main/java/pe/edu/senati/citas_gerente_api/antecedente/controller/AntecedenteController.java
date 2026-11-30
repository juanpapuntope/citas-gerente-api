package pe.edu.senati.citas_gerente_api.antecedente.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.edu.senati.citas_gerente_api.antecedente.dto.AntecedenteRequest;
import pe.edu.senati.citas_gerente_api.antecedente.dto.AntecedenteResponse;
import pe.edu.senati.citas_gerente_api.antecedente.service.AntecedenteService;

import java.util.List;

@RestController
@RequestMapping("/api/antecedentes")
public class AntecedenteController {

    private final AntecedenteService service;

    public AntecedenteController(AntecedenteService service) {
        this.service = service;
    }

    @GetMapping("/cliente/{clienteId}")
    public List<AntecedenteResponse> listarPorCliente(@PathVariable Long clienteId) {
        return service.listarPorCliente(clienteId);
    }

    @GetMapping("/{id}")
    public AntecedenteResponse obtener(@PathVariable Long id) {
        return service.obtener(id);
    }

    @PostMapping
    public ResponseEntity<AntecedenteResponse> crear(@Valid @RequestBody AntecedenteRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(req));
    }

    @PutMapping("/{id}")
    public AntecedenteResponse actualizar(@PathVariable Long id,
                                          @Valid @RequestBody AntecedenteRequest req) {
        return service.actualizar(id, req);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
