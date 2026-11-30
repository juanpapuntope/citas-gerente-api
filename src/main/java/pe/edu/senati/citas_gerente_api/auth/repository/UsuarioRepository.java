package pe.edu.senati.citas_gerente_api.auth.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.senati.citas_gerente_api.auth.entity.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}