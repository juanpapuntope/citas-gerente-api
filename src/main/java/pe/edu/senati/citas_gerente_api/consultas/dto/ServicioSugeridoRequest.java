
package pe.edu.senati.citas_gerente_api.consultas.dto;

import jakarta.validation.constraints.*;

public record ServicioSugeridoRequest(

    @NotNull(message = "El servicio es obligatorio")
    Long servicioId,

    @NotNull(message = "Las sesiones son obligatorias")
    @Min(value = 1, message = "Debe indicar al menos una sesión")
    Integer sesiones

) {
}
