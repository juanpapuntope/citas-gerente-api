package pe.edu.senati.citas_gerente_api.antecedente.dto;

import pe.edu.senati.citas_gerente_api.antecedente.entity.Antecedente;

import java.time.LocalDate;

public record AntecedenteResponse(
        Long id,
        Long clienteId,
        LocalDate fecha,
        String descripcion
) {
    public static AntecedenteResponse desde(Antecedente a) {
        return new AntecedenteResponse(a.getId(), a.getClienteId(), a.getFecha(), a.getDescripcion());
    }
}
