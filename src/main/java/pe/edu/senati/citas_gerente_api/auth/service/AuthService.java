package pe.edu.senati.citas_gerente_api.auth.service;

import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import pe.edu.senati.citas_gerente_api.auth.dto.LoginRequest;
import pe.edu.senati.citas_gerente_api.auth.dto.LoginResponse;
import pe.edu.senati.citas_gerente_api.auth.entity.Usuario;
import pe.edu.senati.citas_gerente_api.auth.repository.UsuarioRepository;
import pe.edu.senati.citas_gerente_api.seguridad.JwtService;

@Service
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder encoder;
    private final JwtService jwt;   // NUEVO (paso 3): genera el token

    public AuthService(UsuarioRepository usuarioRepository, PasswordEncoder encoder, JwtService jwt) {
        this.usuarioRepository = usuarioRepository;
        this.encoder = encoder;
        this.jwt = jwt;
    }

    public LoginResponse login(LoginRequest request) {
        Usuario usuario = usuarioRepository.findByEmail(request.email())
            .filter(u -> encoder.matches(request.password(), u.getPassword()))
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.UNAUTHORIZED, "Correo o contraseña incorrectos"));

        if (usuario.getActivo() == null || !usuario.getActivo()) {
            throw new ResponseStatusException(
                HttpStatus.FORBIDDEN, "El usuario está inactivo");
        }

        String rolNombre = usuario.getRol().getNombre();
        if (!"GERENTE".equals(rolNombre) && !"ADMIN".equals(rolNombre)) {
            throw new ResponseStatusException(
                HttpStatus.FORBIDDEN, "Solo el Gerente o el Admin pueden usar esta API (rol: " + rolNombre + ")");
        }

        // NUEVO (paso 3): token firmado con los datos que las demás rutas necesitan
        String token = jwt.generar(usuario.getEmail(),
                Map.of("usuarioId", usuario.getId(), "rol", rolNombre));
        return new LoginResponse(usuario.getId(), usuario.getEmail(), rolNombre, token, jwt.getMinutos());
    }
}