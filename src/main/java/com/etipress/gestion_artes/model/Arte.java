package com.etipress.gestion_artes.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "arte")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Arte {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idarchivoarte")
    private Long idarchivoarte;

    @Column(name = "nombre", nullable = false, length = 50)
    private String nombre;

    @Column(name = "version", length = 30)
    private String version;

    @Column(name = "rutaarchivo", length = 60)
    private String rutaarchivo;

    @Column(name = "fechacarga")
    private LocalDate fechacarga;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idproyecto", nullable = false,
            foreignKey = @ForeignKey(name = "fk_arte_proyecto"))
    private Proyecto proyecto;

    @OneToMany(mappedBy = "arte", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<Historial> historiales;
}
