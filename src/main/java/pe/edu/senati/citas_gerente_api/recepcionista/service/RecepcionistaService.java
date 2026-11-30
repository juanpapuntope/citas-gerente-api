package pe.edu.senati.citas_gerente_api.recepcionista.service;

import java.util.List;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import pe.edu.senati.citas_gerente_api.recepcionista.dto.RecepcionistaRequest;
import pe.edu.senati.citas_gerente_api.recepcionista.dto.RecepcionistaResponse;
import pe.edu.senati.citas_gerente_api.recepcionista.entity.Recepcionista;
import pe.edu.senati.citas_gerente_api.recepcionista.repository.RecepcionistaRepository;

@Service
public class RecepcionistaService {

    private final RecepcionistaRepository repo;

    public RecepcionistaService(RecepcionistaRepository repo) {
        this.repo = repo;
    }

    // GET /api/recepcionistas
    public List<RecepcionistaResponse> listar() {
        return repo.findAllByOrderByIdAsc().stream().map(RecepcionistaResponse::desde).toList();
    }

    // GET /api/recepcionistas/turno/{turno}
    public List<RecepcionistaResponse> listarPorTurno(String turno) {
        String t = turno.toUpperCase();
        if (!t.equals("MANANA") && !t.equals("TARDE")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "El turno solo puede ser MANANA o TARDE");
        }
        return repo.findByTurnoOrderByApellidosAsc(t).stream().map(RecepcionistaResponse::desde).toList();
    }

    // GET /api/recepcionistas/{id}
    public RecepcionistaResponse obtener(Long id) {
        return RecepcionistaResponse.desde(buscar(id));
    }

    // POST /api/recepcionistas
    public RecepcionistaResponse crear(RecepcionistaRequest req) {
        validarUsuarioRecepcionista(req.usuarioId());
        if (repo.existsByUsuarioId(req.usuarioId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "El usuario " + req.usuarioId() + " ya está registrado como recepcionista");
        }
        if (repo.existsByDni(req.dni())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Ya existe una recepcionista con el DNI " + req.dni());
        }
        Recepcionista r = new Recepcionista();
        copiar(req, r);
        return RecepcionistaResponse.desde(repo.save(r));
    }

    // PUT /api/recepcionistas/{id}
    public RecepcionistaResponse actualizar(Long id, RecepcionistaRequest req) {
        Recepcionista r = buscar(id);
        validarUsuarioRecepcionista(req.usuarioId());
        if (repo.existsByUsuarioIdAndIdNot(req.usuarioId(), id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "El usuario " + req.usuarioId() + " ya está registrado como otra recepcionista");
        }
        if (repo.existsByDniAndIdNot(req.dni(), id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "El DNI " + req.dni() + " ya pertenece a otra recepcionista");
        }
        copiar(req, r);
        return RecepcionistaResponse.desde(repo.save(r));
    }

    // DELETE /api/recepcionistas/{id}
    public void eliminar(Long id) {
        Recepcionista r = buscar(id);
        try {
            repo.delete(r);
            repo.flush(); // fuerza el DELETE ahora para atrapar el error de clave foránea aquí
        } catch (DataIntegrityViolationException e) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se puede eliminar la recepcionista " + id + " porque tiene citas registradas");
        }
    }

    // ---------- métodos de apoyo ----------

    private Recepcionista buscar(Long id) {
        return repo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                "No existe la recepcionista con id " + id));
    }

    private void validarUsuarioRecepcionista(Long usuarioId) {
        String rol = repo.buscarNombreRolDeUsuario(usuarioId);
        if (rol == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "No existe el usuario con id " + usuarioId);
        }
        if (!rol.equalsIgnoreCase("RECEPCIONISTA")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "El usuario " + usuarioId + " no tiene el rol RECEPCIONISTA (rol: " + rol + ")");
        }
    }

    private void copiar(RecepcionistaRequest req, Recepcionista r) {
        r.setUsuarioId(req.usuarioId());
        r.setNombres(req.nombres().trim());
        r.setApellidos(req.apellidos().trim());
        r.setDni(req.dni());
        r.setTelefono(req.telefono());
        r.setTurno(req.turno());
    }
}
