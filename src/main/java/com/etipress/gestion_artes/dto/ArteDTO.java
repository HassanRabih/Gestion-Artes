package com.etipress.gestion_artes.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ArteDTO {

    private Long idarchivoarte;
    private String nombre;
    private String version;
    private String rutaarchivo;
    private LocalDate fechacarga;
    // FK representada como ID
    private Long idproyecto;
}
