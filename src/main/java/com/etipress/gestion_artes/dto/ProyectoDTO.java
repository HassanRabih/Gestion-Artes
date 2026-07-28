package com.etipress.gestion_artes.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProyectoDTO {

    private Long idproyecto;
    private String nombre;
    private LocalDate fecha;
    // FKs representadas como IDs
    private Long idestado;
    private Long idempresacliente;
}
