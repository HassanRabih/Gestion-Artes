package com.etipress.gestion_artes.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AsignacionId implements Serializable {

    @Column(name = "idusuario")
    private Long idusuario;

    @Column(name = "idproyecto")
    private Long idproyecto;
}
