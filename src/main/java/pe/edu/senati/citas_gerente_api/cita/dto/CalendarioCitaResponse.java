package pe.edu.senati.citas_gerente_api.cita.dto;

import java.time.LocalDateTime;

public record CalendarioCitaResponse(
    Long id,
    LocalDateTime horaProgramada,
    String estado,
    Long clienteId,
    String cliente,
    Long terapistaId,
    String terapista,
    Long servicioId,
    String servicio
) {}