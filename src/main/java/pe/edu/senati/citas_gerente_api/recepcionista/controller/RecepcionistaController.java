package pe.edu.senati.citas_gerente_api.recepcionista.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import pe.edu.senati.citas_gerente_api.recepcionista.dto.RecepcionistaRequest;
import pe.edu.senati.citas_gerente_api.recepcionista.dto.RecepcionistaResponse;
import pe.edu.senati.citas_gerente_api.recepcionista.service.RecepcionistaService;

@RestController
@RequestMapping("/api/recepcionistas")
public class RecepcionistaController {

    private final RecepcionistaService service;

    public RecepcionistaController(RecepcionistaService service) {
        this.service = service;
    }

    @GetMapping
    public List<RecepcionistaResponse> listar() {
        return service.listar();
    }

    @GetMapping("/turno/{turno}")
    public List<RecepcionistaResponse> listarPorTurno(@PathVariable String turno) {
        return service.listarPorTurno(turno);
    }

    @GetMapping("/{id}")
    public RecepcionistaResponse obtener(@PathVariable Long id) {
        return service.obtener(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RecepcionistaResponse crear(@Valid @RequestBody RecepcionistaRequest req) {
        return service.crear(req);
    }

    @PutMapping("/{id}")
    public RecepcionistaResponse actualizar(@PathVariable Long id, @Valid @RequestBody RecepcionistaRequest req) {
        return service.actualizar(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}
