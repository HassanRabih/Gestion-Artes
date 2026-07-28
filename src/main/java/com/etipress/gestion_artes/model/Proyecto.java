package com.etipress.gestion_artes.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "proyecto")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Proyecto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idproyecto")
    private Long idproyecto;

    @Column(name = "nombre", nullable = false, length = 45)
    private String nombre;

    @Column(name = "fecha", nullable = false)
    private LocalDate fecha;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idestado", nullable = false,
            foreignKey = @ForeignKey(name = "fk_proyecto_estado"))
    private Estado estado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idempresacliente", nullable = false,
            foreignKey = @ForeignKey(name = "fk_proyecto_empresa"))
    private EmpresaCliente empresaCliente;

    @OneToMany(mappedBy = "proyecto", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<Arte> artes;

    @OneToMany(mappedBy = "proyecto", fetch = FetchType.LAZY)
    private List<Asignacion> asignaciones;
}
