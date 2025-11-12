package com.reserva.condominios.dto;

import java.util.List;

import com.reserva.condominios.model.ArchivoAdjunto;

import lombok.Data;

@Data
public class AvisoRequest {
    private String titulo;
    private String descripcion;
    private String publicadaPor;
    private String numeroUnidad;
    private String nombreCondominio;
}
