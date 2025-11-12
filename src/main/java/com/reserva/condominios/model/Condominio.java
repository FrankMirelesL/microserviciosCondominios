package com.reserva.condominios.model;

import jakarta.persistence.*;          
import lombok.*;                    
import java.util.List;


@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = {"unidades", "avisos", "mantenimientos", "reservas"})
public class Condominio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long condominio_id;

    private String nombre;
    private String direccion;
    private String telefono;
    private String correoAdmin;

    @OneToMany(mappedBy = "condominio")
    private List<UnidadHabitacional> unidades;

    @OneToMany(mappedBy = "condominio")
    private List<Aviso> avisos;

    @OneToMany(mappedBy = "condominio")
    private List<Mantenimiento> mantenimientos;

    @OneToMany(mappedBy = "condominio")
    private List<ReservaArea> reservas;
}
