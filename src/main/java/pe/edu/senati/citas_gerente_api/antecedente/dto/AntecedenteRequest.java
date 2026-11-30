package pe.edu.senati.citas_gerente_api.antecedente.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

// Se usa para POST y PUT
public record AntecedenteRequest(

        @NotNull(message = "El clienteId es obligatorio")
        Long clienteId,

        // Opcional: si no se envía, el servidor pone la fecha de hoy
        @PastOrPresent(message = "La fecha no puede ser futura")
        LocalDate fecha,

        @NotBlank(message = "La descripción es obligatoria")
        @Size(max = 2000, message = "La descripción no puede tener más de 2000 caracteres")
        String descripcion
) {
}
