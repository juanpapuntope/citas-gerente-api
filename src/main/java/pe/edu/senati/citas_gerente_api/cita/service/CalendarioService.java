package pe.edu.senati.citas_gerente_api.cita.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.YearMonth;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import pe.edu.senati.citas_gerente_api.cita.dto.CalendarioCitaResponse;
import pe.edu.senati.citas_gerente_api.cita.entity.Cita;
import pe.edu.senati.citas_gerente_api.cita.repository.CitaRepository;

@Service
public class CalendarioService {

    private final CitaRepository citaRepository;

    public CalendarioService(CitaRepository citaRepository) {
        this.citaRepository = citaRepository;
    }

    public List<CalendarioCitaResponse> obtenerCitasDelMes(Integer anio, Integer mes) {
        LocalDate hoy = LocalDate.now();
        int anioConsulta = (anio != null) ? anio : hoy.getYear();
        int mesConsulta = (mes != null) ? mes : hoy.getMonthValue();

        if (mesConsulta < 1 || mesConsulta > 12) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "El mes debe estar entre 1 y 12");
        }

        YearMonth ym = YearMonth.of(anioConsulta, mesConsulta);
        LocalDateTime inicioMes = ym.atDay(1).atStartOfDay();
        LocalDateTime finMes = ym.atEndOfMonth().atTime(LocalTime.MAX);

        return citaRepository
            .findByHoraProgramadaBetweenOrderByHoraProgramadaAsc(inicioMes, finMes)
            .stream()
            .map(this::aResponse)
            .toList();
    }

    private CalendarioCitaResponse aResponse(Cita c) {
        String nombreCliente = c.getCliente().getNombres() + " " + c.getCliente().getApellidos();
        String nombreTerapista = c.getTerapista().getNombres() + " " + c.getTerapista().getApellidos();

        return new CalendarioCitaResponse(
            c.getId(),
            c.getHoraProgramada(),
            c.getEstado(),
            c.getCliente().getId(),
            nombreCliente,
            c.getTerapista().getId(),
            nombreTerapista,
            c.getServicio().getId(),
            c.getServicio().getTitulo()
        );
    }
}