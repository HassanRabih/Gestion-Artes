package com.etipress.gestion_artes.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO que recibe los datos del formulario de login.
 * Solo necesita correo y contraseña para autenticar.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginRequestDTO {

    // Correo del usuario que intenta iniciar sesión
    private String correo;

    // Contraseña en texto plano que se comparará con la almacenada en DB
    private String contrasena;
}
