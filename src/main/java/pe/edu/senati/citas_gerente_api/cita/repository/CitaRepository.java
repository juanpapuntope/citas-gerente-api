package pe.edu.senati.citas_gerente_api.cita.repository;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.senati.citas_gerente_api.cita.entity.Cita;

public interface CitaRepository extends JpaRepository<Cita, Long> {

    List<Cita> findByHoraProgramadaBetweenOrderByHoraProgramadaAsc(
        LocalDateTime inicio, LocalDateTime fin);
}