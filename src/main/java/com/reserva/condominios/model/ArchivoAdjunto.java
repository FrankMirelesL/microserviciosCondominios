package com.reserva.condominios.model;
import jakarta.persistence.*;          
import lombok.*;                  

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ArchivoAdjunto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombreArchivo;

    @ManyToOne
    private Aviso aviso;

    @ManyToOne
    private Condominio condominio;
}
