package pe.edu.cibertec.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "egresos")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Egreso {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private LocalDate fecha;
    private String nombre;
    private Double monto;
}
