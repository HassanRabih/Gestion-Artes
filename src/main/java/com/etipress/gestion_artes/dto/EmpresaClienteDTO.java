package com.etipress.gestion_artes.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmpresaClienteDTO {

    private Long idempresacliente;
    private String nombre;
    private String nit;
    private String direccion;
    private String telefono;
}
