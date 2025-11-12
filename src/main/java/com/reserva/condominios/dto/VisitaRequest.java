package com.reserva.condominios.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class VisitaRequest {
    private String nombreVisitante;
    private String fechaHoraEntrada;
    private String numeroUnidad;
    private String registradaPor;
}
