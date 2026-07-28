package com.etipress.gestion_artes.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AsignacionDTO {

    // Clave primaria compuesta representada como IDs planos
    private Long idusuario;
    private Long idproyecto;
    private LocalDate fecha;
}
