package com.etipress.gestion_artes.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class HistorialDTO {

    private Long idhistorial;
    private String descripcion;
    private LocalDate fecha;
    // FK representada como ID
    private Long idarchivoarte;
}
