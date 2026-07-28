package com.etipress.gestion_artes.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO que devuelve el resultado del intento de login.
 * Responde con un booleano y un mensaje descriptivo.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginResponseDTO {

    // true si las credenciales son correctas, false si no
    private boolean success;

    // Mensaje que describe el resultado de la autenticación
    private String message;
}
