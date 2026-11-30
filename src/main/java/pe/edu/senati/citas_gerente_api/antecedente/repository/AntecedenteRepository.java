package pe.edu.senati.citas_gerente_api.antecedente.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.senati.citas_gerente_api.antecedente.entity.Antecedente;

import java.util.List;

public interface AntecedenteRepository extends JpaRepository<Antecedente, Long> {

    // Los más recientes primero (si dos tienen la misma fecha, el último creado va primero)
    List<Antecedente> findByClienteIdOrderByFechaDescIdDesc(Long clienteId);
}
