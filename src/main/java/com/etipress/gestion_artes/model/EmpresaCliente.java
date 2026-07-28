package com.etipress.gestion_artes.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "empresacliente")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmpresaCliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idempresacliente")
    private Long idempresacliente;

    @Column(name = "nombre", nullable = false, length = 45)
    private String nombre;

    @Column(name = "nit", nullable = false, unique = true, length = 45)
    private String nit;

    @Column(name = "direccion", length = 45)
    private String direccion;

    @Column(name = "telefono", length = 10)
    private String telefono;

    @OneToMany(mappedBy = "empresaCliente", fetch = FetchType.LAZY)
    private List<Proyecto> proyectos;
}
