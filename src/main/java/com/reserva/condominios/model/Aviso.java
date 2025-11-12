package com.reserva.condominios.model;

import jakarta.persistence.*;          
import lombok.*;                      

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = "creadoPor")
public class Aviso {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long aviso_id;

    private String titulo;
    private String contenido;
    private String fechaPublicacion;

    @ManyToOne
    private Condominio condominio;

    @ManyToOne
    private Usuario creadoPor;

    @OneToMany(mappedBy = "aviso")
    private List<ArchivoAdjunto> archivos;
}
