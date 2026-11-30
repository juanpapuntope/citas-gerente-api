
package pe.edu.senati.citas_gerente_api.consultas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.senati.citas_gerente_api.consultas.entity.ConsultaServicio;
import java.util.List;

public interface ConsultaServicioRepository extends JpaRepository<ConsultaServicio, Long> {

    List<ConsultaServicio> findByConsultaId(Long consultaId);

    void deleteByConsultaId(Long consultaId);

}
