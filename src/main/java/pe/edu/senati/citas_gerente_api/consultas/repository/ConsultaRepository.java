
package pe.edu.senati.citas_gerente_api.consultas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.senati.citas_gerente_api.consultas.entity.Consulta;
import java.util.List;

public interface ConsultaRepository extends JpaRepository<Consulta, Long> {

    List<Consulta> findAllByOrderByFechaDescIdDesc();

    List<Consulta> findByClienteIdOrderByFechaDescIdDesc(Long clienteId);

}
