package com.reserva.condominios.model;

import jakarta.persistence.*;          
import lombok.*;                      

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Visita {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long visita_id;

    private String nombreVisitante;
    private String fechaHoraEntrada;
    private String fechaHoraSalida;

    
    @ManyToOne
    private Usuario registradaPor;
    
    @ManyToOne
    private UnidadHabitacional unidad;

}
