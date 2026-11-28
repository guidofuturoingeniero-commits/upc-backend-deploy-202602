package com.empresa.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UsuarioRegistroDto {
    private String nombres;
    private String apellidos;
    private String dni;
    private String login;
    private String password;
    private String correo;
    private String fechaNacimiento;
    private String direccion;
    private List<Integer> idRoles;
}
