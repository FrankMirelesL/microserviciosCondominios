package com.reserva.condominios.model;

import jakarta.persistence.*;          
import lombok.*;                      

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Mantenimiento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String tipo;
    private String descripcion;
    private LocalDate fechaProgramada;
    private String estatus;

    @ManyToOne
    private UnidadHabitacional unidad;

    @ManyToOne
    private Condominio condominio;
}
