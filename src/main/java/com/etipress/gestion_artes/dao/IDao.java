package com.etipress.gestion_artes.dao;

import java.util.List;
import java.util.Optional;

/**
 * Contrato genérico de operaciones CRUD.
 * Todos los Services del sistema implementarán esta interfaz.
 *
 * @param <D>  Tipo del DTO
 * @param <ID> Tipo del identificador de la entidad
 */
public interface IDao<D, ID> {

    List<D> listar();

    Optional<D> buscarPorId(ID id);

    Optional<D> guardar(D dto);

    Optional<D> actualizar(ID id, D dto);

    boolean eliminar(ID id);
}
