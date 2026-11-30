
package pe.edu.senati.citas_gerente_api.consultas.dto;

import java.time.LocalDate;
import java.util.List;

public record ConsultaResponse(

    Long id,
    Long clienteId,
    Long usuarioId,
    LocalDate fecha,
    String indicaciones,
    List<ServicioSugeridoResponse> servicios

) {
}
