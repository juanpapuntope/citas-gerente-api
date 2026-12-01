package pe.edu.senati.citas_gerente_api.consultas.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.util.List;

public record ConsultaRequest(

    @NotNull(message = "El cliente es obligatorio")
    Long clienteId,

    // OWASP API1: campo opcional, no determina la identidad
    Long usuarioId,

    LocalDate fecha,

    @NotBlank(message = "Las indicaciones son obligatorias")
    @Size(max = 500, message = "Las indicaciones no deben superar los 500 caracteres")
    String indicaciones,

    @NotEmpty(message = "Debe agregar al menos un servicio")
    List<@NotNull @Valid ServicioSugeridoRequest> servicios

) {
}