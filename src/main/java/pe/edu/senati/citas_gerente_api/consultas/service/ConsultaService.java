
package pe.edu.senati.citas_gerente_api.consultas.service;

import pe.edu.senati.citas_gerente_api.consultas.dto.*;
import pe.edu.senati.citas_gerente_api.consultas.entity.*;
import pe.edu.senati.citas_gerente_api.consultas.repository.*;
import pe.edu.senati.citas_gerente_api.seguridad.SesionActual;

import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;
import java.util.HashSet;
import java.util.Set;

@Service
@Transactional(readOnly = true)
public class ConsultaService {

    private final ConsultaRepository consultaRepository;
    private final ConsultaServicioRepository detalleRepository;
    private final EntityManager em;

    public ConsultaService(
            ConsultaRepository consultaRepository,
            ConsultaServicioRepository detalleRepository,
            EntityManager em) {

        this.consultaRepository = consultaRepository;
        this.detalleRepository = detalleRepository;
        this.em = em;
    }

    // 1. Listar todas las consultas
    public List<ConsultaResponse> listar() {

        return consultaRepository
                .findAllByOrderByFechaDescIdDesc()
                .stream()
                .map(this::convertir)
                .toList();
    }

    // 2. Obtener una consulta por ID
    public ConsultaResponse obtener(Long id) {

        return convertir(buscarConsulta(id));
    }

    // 3. Listar consultas de un cliente
    public List<ConsultaResponse> listarPorCliente(Long clienteId) {

        return consultaRepository
                .findByClienteIdOrderByFechaDescIdDesc(clienteId)
                .stream()
                .map(this::convertir)
                .toList();
    }

    // 4. Consultar avance del tratamiento
    public List<AvanceResponse> avance(Long id) {

        Consulta consulta = buscarConsulta(id);

        return detalleRepository.findByConsultaId(id)
                .stream()
                .map(detalle -> {

                    Number cantidad = (Number) em.createNativeQuery(
                            "SELECT COUNT(*) FROM citas " +
                            "WHERE cliente_id = :clienteId " +
                            "AND servicio_id = :servicioId " +
                            "AND estado = 'ATENDIDA' " +
                            "AND hora_programada >= :fecha")
                            .setParameter("clienteId", consulta.getClienteId())
                            .setParameter("servicioId", detalle.getServicioId())
                            .setParameter("fecha", consulta.getFecha().atStartOfDay())
                            .getSingleResult();

                    long realizadas = cantidad.longValue();

                    long faltantes = Math.max(
                            0L, detalle.getSesiones() - realizadas);

                    return new AvanceResponse(
                            detalle.getServicioId(),
                            nombreServicio(detalle.getServicioId()),
                            detalle.getSesiones(),
                            realizadas,
                            faltantes
                    );
                })
                .toList();
    }

    // 5. Registrar una consulta - OWASP API1
    @Transactional
    public ConsultaResponse crear(ConsultaRequest request) {

        // Solo el gerente autenticado puede registrar consultas
        if (!"GERENTE".equals(SesionActual.rol())) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Solo el Gerente registra consultas");
        }

        // La identidad se obtiene del token, no del body
        Long gerenteId = SesionActual.usuarioId();

        if (gerenteId == null) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "No hay una sesión válida");
        }

        Number clienteExiste = (Number) em.createNativeQuery(
                "SELECT COUNT(*) FROM clientes WHERE id = :id")
                .setParameter("id", request.clienteId())
                .getSingleResult();

        if (clienteExiste.longValue() == 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El cliente no existe");
        }

        // Validar al gerente usando el ID obtenido del token
        Number gerenteExiste = (Number) em.createNativeQuery(
                "SELECT COUNT(*) FROM usuarios u " +
                "INNER JOIN roles r ON u.rol_id = r.id " +
                "WHERE u.id = :id AND r.nombre = 'GERENTE'")
                .setParameter("id", gerenteId)
                .getSingleResult();

        if (gerenteExiste.longValue() == 0) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "El usuario debe tener el rol GERENTE");
        }

        Set<Long> serviciosRegistrados = new HashSet<>();

        for (ServicioSugeridoRequest item : request.servicios()) {

            if (!serviciosRegistrados.add(item.servicioId())) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "No se puede repetir un servicio");
            }

            Number servicioExiste = (Number) em.createNativeQuery(
                    "SELECT COUNT(*) FROM servicios WHERE id = :id")
                    .setParameter("id", item.servicioId())
                    .getSingleResult();

            if (servicioExiste.longValue() == 0) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "El servicio no existe: " + item.servicioId());
            }
        }

        Consulta consulta = new Consulta();

        consulta.setClienteId(request.clienteId());

        // OWASP API1: guardar la identidad autenticada
        consulta.setUsuarioId(gerenteId);

        consulta.setFecha(
                request.fecha() == null
                        ? LocalDate.now()
                        : request.fecha()
        );

        consulta.setIndicaciones(request.indicaciones());

        consulta = consultaRepository.save(consulta);

        for (ServicioSugeridoRequest item : request.servicios()) {

            ConsultaServicio detalle = new ConsultaServicio();

            detalle.setConsultaId(consulta.getId());
            detalle.setServicioId(item.servicioId());
            detalle.setSesiones(item.sesiones());

            detalleRepository.save(detalle);
        }

        detalleRepository.flush();

        return convertir(consulta);
    }

    // 6. Eliminar una consulta
    @Transactional
    public void eliminar(Long id) {

        Consulta consulta = buscarConsulta(id);

        detalleRepository.deleteByConsultaId(id);
        detalleRepository.flush();

        consultaRepository.delete(consulta);
        consultaRepository.flush();
    }

    // Buscar consulta o devolver error 404
    private Consulta buscarConsulta(Long id) {

        return consultaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "La consulta no existe"));
    }

    // Obtener el nombre del servicio
    private String nombreServicio(Long servicioId) {

        return (String) em.createNativeQuery(
                "SELECT titulo FROM servicios WHERE id = :id")
                .setParameter("id", servicioId)
                .getSingleResult();
    }

    // Convertir entidad a DTO
    private ConsultaResponse convertir(Consulta consulta) {

        List<ServicioSugeridoResponse> servicios =
                detalleRepository.findByConsultaId(consulta.getId())
                        .stream()
                        .map(detalle -> new ServicioSugeridoResponse(
                                detalle.getServicioId(),
                                nombreServicio(detalle.getServicioId()),
                                detalle.getSesiones()
                        ))
                        .toList();

        return new ConsultaResponse(
                consulta.getId(),
                consulta.getClienteId(),
                consulta.getUsuarioId(),
                consulta.getFecha(),
                consulta.getIndicaciones(),
                servicios
        );
    }
}
