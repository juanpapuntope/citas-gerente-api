package pe.edu.senati.citas_gerente_api.cliente.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record ClienteUpdateRequest(
    @NotBlank(message = "Los nombres son obligatorios")
    @Size(max = 60, message = "Los nombres no pueden exceder 60 caracteres")
    String nombres,

    @NotBlank(message = "Los apellidos son obligatorios")
    @Size(max = 60, message = "Los apellidos no pueden exceder 60 caracteres")
    String apellidos,

    @NotBlank(message = "El DNI es obligatorio")
    @Pattern(regexp = "\\d{8}", message = "El DNI debe tener exactamente 8 dígitos")
    String dni,

    @NotNull(message = "La fecha de nacimiento es obligatoria")
    @Past(message = "La fecha de nacimiento debe ser pasada")
    LocalDate fechaNacimiento,

    String telefono,

    @Email(message = "El correo no tiene un formato válido")
    String correo
) {}