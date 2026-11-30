package pe.edu.senati.citas_gerente_api.servicio.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.senati.citas_gerente_api.servicio.entity.Servicio;

public interface ServicioRepository extends JpaRepository<Servicio, Long> {
}