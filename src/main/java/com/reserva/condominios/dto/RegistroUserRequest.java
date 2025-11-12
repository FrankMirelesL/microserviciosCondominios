package com.reserva.condominios.dto;

import lombok.Data;

@Data
public class RegistroUserRequest {
    private String username;
    private String contraseña;
    private String nombre;
    private String apellido;
    private String tipo;
    private String telefono;
    private String correo;
}
