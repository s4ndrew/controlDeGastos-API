package pe.edu.cibertec.dto;

import java.time.LocalDate;

public record EgresoDto(
    LocalDate fecha,
    String nombre,
    Double monto
) {
}
