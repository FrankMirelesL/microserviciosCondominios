package com.reserva.condominios.dto;

import lombok.Data;

@Data
public class CondominioRequest {
    private String nombreCondominio;
    private String direccion;
    private String telefono;
    private String correoAdmin;
}
