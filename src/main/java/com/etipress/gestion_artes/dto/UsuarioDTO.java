package com.etipress.gestion_artes.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioDTO {

    private Long idusuario;
    private String nombre;
    private String correo;
    private String contrasena;
    private String telefono;
    // FK representada como ID
    private Long idrol;
}
