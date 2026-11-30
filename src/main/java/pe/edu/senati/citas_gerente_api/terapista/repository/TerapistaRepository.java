package pe.edu.senati.citas_gerente_api.terapista.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.senati.citas_gerente_api.terapista.entity.Terapista;

public interface TerapistaRepository extends JpaRepository<Terapista, Long> {
}