package pe.edu.senati.citas_gerente_api.recepcionista.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import pe.edu.senati.citas_gerente_api.recepcionista.entity.Recepcionista;

public interface RecepcionistaRepository extends JpaRepository<Recepcionista, Long> {

    List<Recepcionista> findAllByOrderByIdAsc();

    List<Recepcionista> findByTurnoOrderByApellidosAsc(String turno);

    // POST: ¿ese DNI o ese usuario ya los tiene otra recepcionista?
    boolean existsByDni(String dni);
    boolean existsByUsuarioId(Long usuarioId);

    // PUT: lo mismo pero sin contar a la recepcionista que se está editando
    boolean existsByDniAndIdNot(String dni, Long id);
    boolean existsByUsuarioIdAndIdNot(Long usuarioId, Long id);

    // Devuelve el nombre del rol del usuario (o null si el usuario no existe).
    // Se consulta aquí para no tocar los repositorios comunes de main (evita conflictos).
    @Query(value = "SELECT r.nombre FROM usuarios u JOIN roles r ON r.id = u.rol_id WHERE u.id = :usuarioId",
           nativeQuery = true)
    String buscarNombreRolDeUsuario(@Param("usuarioId") Long usuarioId);
}
