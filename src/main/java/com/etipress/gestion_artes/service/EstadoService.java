package com.etipress.gestion_artes.service;

import com.etipress.gestion_artes.dao.IDao;
import com.etipress.gestion_artes.dto.EstadoDTO;
import com.etipress.gestion_artes.model.Estado;
import com.etipress.gestion_artes.repository.EstadoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class EstadoService implements IDao<EstadoDTO, Long> {

    private final EstadoRepository estadoRepository;

    @Override
    public List<EstadoDTO> listar() {
        return estadoRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<EstadoDTO> buscarPorId(Long id) {
        return estadoRepository.findById(id).map(this::toDTO);
    }

    @Override
    public Optional<EstadoDTO> guardar(EstadoDTO dto) {
        Estado estado = toEntity(dto);
        return Optional.of(toDTO(estadoRepository.save(estado)));
    }

    @Override
    public Optional<EstadoDTO> actualizar(Long id, EstadoDTO dto) {
        return estadoRepository.findById(id).map(existente -> {
            existente.setEstado(dto.getEstado());
            return toDTO(estadoRepository.save(existente));
        });
    }

    @Override
    public boolean eliminar(Long id) {
        if (estadoRepository.existsById(id)) {
            estadoRepository.deleteById(id);
            return true;
        }
        return false;
    }

    private EstadoDTO toDTO(Estado estado) {
        return new EstadoDTO(estado.getIdestado(), estado.getEstado());
    }

    private Estado toEntity(EstadoDTO dto) {
        Estado estado = new Estado();
        estado.setEstado(dto.getEstado());
        return estado;
    }
}
