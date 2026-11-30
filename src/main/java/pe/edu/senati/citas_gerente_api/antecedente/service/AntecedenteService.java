package pe.edu.senati.citas_gerente_api.antecedente.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import pe.edu.senati.citas_gerente_api.antecedente.dto.AntecedenteRequest;
import pe.edu.senati.citas_gerente_api.antecedente.dto.AntecedenteResponse;
import pe.edu.senati.citas_gerente_api.antecedente.entity.Antecedente;
import pe.edu.senati.citas_gerente_api.antecedente.repository.AntecedenteRepository;
// OJO: este import depende de dónde el integrante 1 puso ClienteRepository en main.
// Si VS Code lo marca en rojo, bórralo y usa Ctrl + . para importarlo de su paquete real.
import pe.edu.senati.citas_gerente_api.cliente.repository.ClienteRepository;

import java.time.LocalDate;
import java.util.List;

@Service
public class AntecedenteService {

    private final AntecedenteRepository antecedenteRepository;
    private final ClienteRepository clienteRepository;

    public AntecedenteService(AntecedenteRepository antecedenteRepository,
                              ClienteRepository clienteRepository) {
        this.antecedenteRepository = antecedenteRepository;
        this.clienteRepository = clienteRepository;
    }

    // GET /api/antecedentes/cliente/{clienteId}
    public List<AntecedenteResponse> listarPorCliente(Long clienteId) {
        return antecedenteRepository.findByClienteIdOrderByFechaDescIdDesc(clienteId)
                .stream()
                .map(AntecedenteResponse::desde)
                .toList();
    }

    // GET /api/antecedentes/{id}
    public AntecedenteResponse obtener(Long id) {
        return AntecedenteResponse.desde(buscar(id));
    }

    // POST /api/antecedentes
    public AntecedenteResponse crear(AntecedenteRequest req) {
        validarCliente(req.clienteId());

        LocalDate fecha = (req.fecha() == null) ? LocalDate.now() : req.fecha();
        validarFecha(fecha);

        Antecedente a = new Antecedente();
        a.setClienteId(req.clienteId());
        a.setFecha(fecha);
        a.setDescripcion(req.descripcion().trim());

        return AntecedenteResponse.desde(antecedenteRepository.save(a));
    }

    // PUT /api/antecedentes/{id}
    public AntecedenteResponse actualizar(Long id, AntecedenteRequest req) {
        Antecedente a = buscar(id);
        validarCliente(req.clienteId());

        // Si no mandan fecha en el PUT, se queda la que tenía
        LocalDate fecha = (req.fecha() == null) ? a.getFecha() : req.fecha();
        validarFecha(fecha);

        a.setClienteId(req.clienteId());
        a.setFecha(fecha);
        a.setDescripcion(req.descripcion().trim());

        return AntecedenteResponse.desde(antecedenteRepository.save(a));
    }

    // DELETE /api/antecedentes/{id}
    public void eliminar(Long id) {
        Antecedente a = buscar(id);
        antecedenteRepository.delete(a);
    }

    // ---------- reglas ----------

    private Antecedente buscar(Long id) {
        return antecedenteRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "No existe el antecedente con id " + id));
    }

    private void validarCliente(Long clienteId) {
        if (clienteId == null || !clienteRepository.existsById(clienteId)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "No existe el cliente con id " + clienteId);
        }
    }

    private void validarFecha(LocalDate fecha) {
        if (fecha != null && fecha.isAfter(LocalDate.now())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "La fecha no puede ser futura");
        }
    }
}
