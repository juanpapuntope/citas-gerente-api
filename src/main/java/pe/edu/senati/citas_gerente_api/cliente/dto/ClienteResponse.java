package pe.edu.senati.citas_gerente_api.cliente.dto;

import java.time.LocalDate;

public record ClienteResponse(
    Long id,
    Long usuarioId,
    String nombres,
    String apellidos,
    String dni,
    LocalDate fechaNacimiento,
    String telefono,
    String correo
) {}