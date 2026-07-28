package com.etipress.gestion_artes.repository;

import com.etipress.gestion_artes.model.Historial;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HistorialRepository extends JpaRepository<Historial, Long> {

    List<Historial> findByArte_Idarchivoarte(Long idarchivoarte);
}
