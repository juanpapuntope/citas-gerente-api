
package pe.edu.senati.citas_gerente_api.consultas.dto;

public record AvanceResponse(

    Long servicioId,
    String servicio,
    Integer sesionesSugeridas,
    Long sesionesRealizadas,
    Long sesionesFaltantes

) {
}
