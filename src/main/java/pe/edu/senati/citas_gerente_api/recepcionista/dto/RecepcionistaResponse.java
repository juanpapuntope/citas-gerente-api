package pe.edu.senati.citas_gerente_api.recepcionista.dto;

import pe.edu.senati.citas_gerente_api.recepcionista.entity.Recepcionista;

public record RecepcionistaResponse(
    Long id,
    Long usuarioId,
    String nombres,
    String apellidos,
    String dni,
    String telefono,
    String turno
) {
    public static RecepcionistaResponse desde(Recepcionista r) {
        return new RecepcionistaResponse(r.getId(), r.getUsuarioId(), r.getNombres(),
                r.getApellidos(), r.getDni(), r.getTelefono(), r.getTurno());
    }
}
