package pe.edu.senati.citas_gerente_api.cliente.service;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import pe.edu.senati.citas_gerente_api.cliente.dto.ClienteResponse;
import pe.edu.senati.citas_gerente_api.cliente.dto.ClienteUpdateRequest;
import pe.edu.senati.citas_gerente_api.cliente.entity.Cliente;
import pe.edu.senati.citas_gerente_api.cliente.repository.ClienteRepository;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public List<ClienteResponse> listarOrdenados() {
        return clienteRepository.findAllByOrderByApellidosAsc()
            .stream()
            .map(this::aResponse)
            .toList();
    }

    public List<ClienteResponse> buscar(String texto) {
        String filtro = (texto == null) ? "" : texto.trim();
        return clienteRepository
            .findByNombresContainingIgnoreCaseOrApellidosContainingIgnoreCaseOrDniContainingIgnoreCase(
                filtro, filtro, filtro)
            .stream()
            .map(this::aResponse)
            .toList();
    }

    public ClienteResponse obtenerPorId(Long id) {
        Cliente cliente = clienteRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Cliente no encontrado"));
        return aResponse(cliente);
    }

    public ClienteResponse actualizar(Long id, ClienteUpdateRequest request) {
        Cliente cliente = clienteRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Cliente no encontrado"));

        if (clienteRepository.existsByDniAndIdNot(request.dni(), id)) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT, "El DNI ya pertenece a otro cliente");
        }

        cliente.setNombres(request.nombres());
        cliente.setApellidos(request.apellidos());
        cliente.setDni(request.dni());
        cliente.setFechaNacimiento(request.fechaNacimiento());
        cliente.setTelefono(request.telefono());
        cliente.setCorreo(request.correo());

        return aResponse(clienteRepository.save(cliente));
    }

    private ClienteResponse aResponse(Cliente c) {
        return new ClienteResponse(
            c.getId(),
            c.getUsuarioId(),
            c.getNombres(),
            c.getApellidos(),
            c.getDni(),
            c.getFechaNacimiento(),
            c.getTelefono(),
            c.getCorreo()
        );
    }
}