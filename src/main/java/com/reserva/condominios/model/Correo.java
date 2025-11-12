package com.reserva.condominios.model;
import jakarta.persistence.*;          
import lombok.*;                      

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Correo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String asunto;
    private String contenido;
    private LocalDateTime fechaEnvio;

    @ManyToOne
    private Usuario remitente;

    @ManyToOne
    private Usuario destinatario;
}
