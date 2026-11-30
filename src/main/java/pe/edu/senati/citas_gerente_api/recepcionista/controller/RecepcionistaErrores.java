package pe.edu.senati.citas_gerente_api.recepcionista.controller;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

/**
 * Manejo de errores SOLO para el controlador de recepcionistas
 * (assignableTypes), así no choca con lo que hagan tus compañeros.
 */
@RestControllerAdvice(assignableTypes = RecepcionistaController.class)
public class RecepcionistaErrores {

    // 400 cuando falla una validación del DTO (@NotBlank, @Pattern, ...)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> validacion(MethodArgumentNotValidException e) {
        String mensaje = e.getBindingResult().getFieldErrors().get(0).getDefaultMessage();
        return cuerpo(HttpStatus.BAD_REQUEST, mensaje);
    }

    // 400 / 404 / 409 lanzados desde el servicio
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<Map<String, Object>> estado(ResponseStatusException e) {
        return cuerpo(HttpStatus.valueOf(e.getStatusCode().value()), e.getReason());
    }

    private ResponseEntity<Map<String, Object>> cuerpo(HttpStatus status, String mensaje) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("status", status.value());
        body.put("error", status.getReasonPhrase());
        body.put("message", mensaje);
        return ResponseEntity.status(status).body(body);
    }
}
