package pe.edu.senati.citas_gerente_api.cliente.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.senati.citas_gerente_api.cliente.entity.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    List<Cliente> findAllByOrderByApellidosAsc();

    List<Cliente> findByNombresContainingIgnoreCaseOrApellidosContainingIgnoreCaseOrDniContainingIgnoreCase(
        String nombres, String apellidos, String dni);

    boolean existsByDniAndIdNot(String dni, Long id);
}