package com.etipress.gestion_artes.service;

import com.etipress.gestion_artes.dao.IDao;
import com.etipress.gestion_artes.dto.RolDTO;
import com.etipress.gestion_artes.model.Rol;
import com.etipress.gestion_artes.repository.RolRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class RolService implements IDao<RolDTO, Long> {

    private final RolRepository rolRepository;

    @Override
    public List<RolDTO> listar() {
        return rolRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<RolDTO> buscarPorId(Long id) {
        return rolRepository.findById(id).map(this::toDTO);
    }

    @Override
    public Optional<RolDTO> guardar(RolDTO dto) {
        Rol rol = toEntity(dto);
        return Optional.of(toDTO(rolRepository.save(rol)));
    }

    @Override
    public Optional<RolDTO> actualizar(Long id, RolDTO dto) {
        return rolRepository.findById(id).map(existente -> {
            existente.setRol(dto.getRol());
            return toDTO(rolRepository.save(existente));
        });
    }

    @Override
    public boolean eliminar(Long id) {
        if (rolRepository.existsById(id)) {
            rolRepository.deleteById(id);
            return true;
        }
        return false;
    }

    private RolDTO toDTO(Rol rol) {
        return new RolDTO(rol.getIdrol(), rol.getRol());
    }

    private Rol toEntity(RolDTO dto) {
        Rol rol = new Rol();
        rol.setRol(dto.getRol());
        return rol;
    }
}
