package com.etipress.gestion_artes.repository;

import com.etipress.gestion_artes.model.Asignacion;
import com.etipress.gestion_artes.model.AsignacionId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AsignacionRepository extends JpaRepository<Asignacion, AsignacionId> {

    List<Asignacion> findById_Idusuario(Long idusuario);

    List<Asignacion> findById_Idproyecto(Long idproyecto);
}
