package com.reserva.condominios.model;

import jakarta.persistence.*;          
import lombok.*;                      

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UnidadHabitacional {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long unidad_id;

    private String numero;

    @ManyToOne
    private Usuario propietario;

    @ManyToOne
    private Condominio condominio;

    @OneToMany(mappedBy = "unidad")
    private List<Visita> visitas;

    @OneToMany(mappedBy = "unidad")
    private List<Pago> pagos;
}
