package pe.edu.senati.citas_gerente_api.cita.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.senati.citas_gerente_api.cita.entity.Cita;

public interface CitaRepository extends JpaRepository<Cita, Long> {
}   