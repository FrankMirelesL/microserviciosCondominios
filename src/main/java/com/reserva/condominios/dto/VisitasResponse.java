package com.reserva.condominios.dto;

import java.time.LocalDateTime;
import java.util.List;

import com.reserva.condominios.model.Visita;

import lombok.Data;

@Data
public class VisitasResponse {
    private String numeroUnidad;
    private String nombreVisitante;
    private String fechaHoraEntrada;
    private String fechaHoraSalida;
    private String registradaPor;
}
