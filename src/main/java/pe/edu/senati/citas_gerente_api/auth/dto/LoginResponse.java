package pe.edu.senati.citas_gerente_api.auth.dto;

/** Respuesta del login: los datos de la sesión y el TOKEN que se envía en cada petición. */
public record LoginResponse(
    Long usuarioId,
    String email,
    String rol,
    String token,
    long expiraEnMinutos
) {}
