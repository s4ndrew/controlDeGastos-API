package pe.edu.cibertec.dto;

import java.time.LocalDate;

public record IngresoDto(
        LocalDate fecha,
        String nombre,
        Double monto
) {
}
