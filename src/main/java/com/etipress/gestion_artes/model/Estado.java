package com.etipress.gestion_artes.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "estado")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Estado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idestado")
    private Long idestado;

    @Column(name = "estado", nullable = false, length = 45)
    private String estado;

    @OneToMany(mappedBy = "estado", fetch = FetchType.LAZY)
    private List<Proyecto> proyectos;
}
