package com.etipress.gestion_artes.service;

import com.etipress.gestion_artes.dao.IDao;
import com.etipress.gestion_artes.dto.EmpresaClienteDTO;
import com.etipress.gestion_artes.model.EmpresaCliente;
import com.etipress.gestion_artes.repository.EmpresaClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class EmpresaClienteService implements IDao<EmpresaClienteDTO, Long> {

    private final EmpresaClienteRepository empresaClienteRepository;

    @Override
    public List<EmpresaClienteDTO> listar() {
        return empresaClienteRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<EmpresaClienteDTO> buscarPorId(Long id) {
        return empresaClienteRepository.findById(id).map(this::toDTO);
    }

    @Override
    public Optional<EmpresaClienteDTO> guardar(EmpresaClienteDTO dto) {
        
        if (empresaClienteRepository.findByNit(dto.getNit()).isPresent()) {
            return Optional.empty();
        }

        EmpresaCliente empresa = toEntity(dto);
        return Optional.of(toDTO(empresaClienteRepository.save(empresa)));
    }

    @Override
    public Optional<EmpresaClienteDTO> actualizar(Long id, EmpresaClienteDTO dto) {
        return empresaClienteRepository.findById(id).map(existente -> {
            existente.setNombre(dto.getNombre());
            existente.setNit(dto.getNit());
            existente.setDireccion(dto.getDireccion());
            existente.setTelefono(dto.getTelefono());
            return toDTO(empresaClienteRepository.save(existente));
        });
    }

    @Override
    public boolean eliminar(Long id) {
        if (empresaClienteRepository.existsById(id)) {
            empresaClienteRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Optional<EmpresaClienteDTO> buscarPorNit(String nit) {
        return empresaClienteRepository.findByNit(nit).map(this::toDTO);
    }

    private EmpresaClienteDTO toDTO(EmpresaCliente e) {
        return new EmpresaClienteDTO(
                e.getIdempresacliente(),
                e.getNombre(),
                e.getNit(),
                e.getDireccion(),
                e.getTelefono()
        );
    }

    private EmpresaCliente toEntity(EmpresaClienteDTO dto) {
        EmpresaCliente e = new EmpresaCliente();
        e.setNombre(dto.getNombre());
        e.setNit(dto.getNit());
        e.setDireccion(dto.getDireccion());
        e.setTelefono(dto.getTelefono());
        return e;
    }
}
