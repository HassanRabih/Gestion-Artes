package com.etipress.gestion_artes.repository;

import com.etipress.gestion_artes.model.Arte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ArteRepository extends JpaRepository<Arte, Long> {

    List<Arte> findByProyecto_Idproyecto(Long idproyecto);
}
