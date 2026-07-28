package com.etipress.gestion_artes.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "asignacion")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Asignacion {

    @EmbeddedId
    private AsignacionId id;

    @Column(name = "fecha", nullable = false)
    private LocalDate fecha;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("idusuario")
    @JoinColumn(name = "idusuario",
            foreignKey = @ForeignKey(name = "fk_asignacion_usuario"))
    private Usuario usuario;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("idproyecto")
    @JoinColumn(name = "idproyecto",
            foreignKey = @ForeignKey(name = "fk_asignacion_proyecto"))
    private Proyecto proyecto;
}
