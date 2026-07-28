package com.etipress.gestion_artes.repository;

import com.etipress.gestion_artes.model.Proyecto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProyectoRepository extends JpaRepository<Proyecto, Long> {

    List<Proyecto> findByEmpresaCliente_Idempresacliente(Long idempresacliente);

    List<Proyecto> findByEstado_Idestado(Long idestado);
}
