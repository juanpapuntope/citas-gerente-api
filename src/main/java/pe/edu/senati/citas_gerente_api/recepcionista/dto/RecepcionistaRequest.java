package pe.edu.senati.citas_gerente_api.recepcionista.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record RecepcionistaRequest(

    @NotNull(message = "El usuarioId es obligatorio")
    Long usuarioId,

    @NotBlank(message = "Los nombres son obligatorios")
    @Size(max = 60, message = "Los nombres tienen máximo 60 caracteres")
    String nombres,

    @NotBlank(message = "Los apellidos son obligatorios")
    @Size(max = 60, message = "Los apellidos tienen máximo 60 caracteres")
    String apellidos,

    @NotBlank(message = "El DNI es obligatorio")
    @Pattern(regexp = "\\d{8}", message = "El DNI debe tener 8 dígitos")
    String dni,

    @Pattern(regexp = "\\d{9}", message = "El teléfono debe tener 9 dígitos")
    String telefono,

    @NotBlank(message = "El turno es obligatorio")
    @Pattern(regexp = "MANANA|TARDE", message = "El turno solo puede ser MANANA o TARDE")
    String turno
) {}
