package pe.edu.senati.citas_gerente_api.seguridad;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import pe.edu.senati.citas_gerente_api.auth.entity.Usuario;
import pe.edu.senati.citas_gerente_api.auth.repository.UsuarioRepository;

@Component
public class MigradorPasswords implements CommandLineRunner {

    private final UsuarioRepository usuarios;
    private final PasswordEncoder encoder;

    public MigradorPasswords(UsuarioRepository usuarios, PasswordEncoder encoder) {
        this.usuarios = usuarios;
        this.encoder = encoder;
    }

    @Override
    public void run(String... args) {
        int cifradas = 0;
        for (Usuario u : usuarios.findAll()) {
            if (!u.getPassword().startsWith("$2")) {
                u.setPassword(encoder.encode(u.getPassword()));
                usuarios.save(u);
                cifradas++;
            }
        }
        if (cifradas > 0) {
            System.out.println("MigradorPasswords: " + cifradas + " contraseñas cifradas con BCrypt");
        }
    }
}