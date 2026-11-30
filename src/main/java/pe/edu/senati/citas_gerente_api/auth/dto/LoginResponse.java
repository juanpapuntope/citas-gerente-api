package pe.edu.senati.citas_gerente_api.auth.dto;

public record LoginResponse(
    Long usuarioId,
    String email,
    String rol
) {}