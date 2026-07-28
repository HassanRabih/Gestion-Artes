package com.etipress.gestion_artes.repository;

import com.etipress.gestion_artes.model.EmpresaCliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EmpresaClienteRepository extends JpaRepository<EmpresaCliente, Long> {

    Optional<EmpresaCliente> findByNit(String nit);
}
