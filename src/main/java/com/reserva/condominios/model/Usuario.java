package com.reserva.condominios.model;

import jakarta.persistence.*;          
import lombok.*;                      
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = "unidades")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long usuario_id;

    private String username;
    private String contraseña;
    private String nombre;
    private String apellido;
    private String tipo; 
    private String telefono;
    private String correo;

    @OneToMany(mappedBy = "propietario")
    private List<UnidadHabitacional> unidades;

    @OneToMany(mappedBy = "registradaPor")
    private List<Visita> visitasRegistradas;

    @OneToMany(mappedBy = "remitente")
    private List<Correo> correosEnviados;

    @OneToMany(mappedBy = "destinatario")
    private List<Correo> correosRecibidos;

    @OneToMany(mappedBy = "usuario")
    private List<BitacoraActividad> actividades;

    @OneToMany(mappedBy = "usuario")
    private List<ReservaArea> reservas;
}
