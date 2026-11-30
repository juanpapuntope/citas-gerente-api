package pe.edu.senati.citas_gerente_api.cliente.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.senati.citas_gerente_api.cliente.entity.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}