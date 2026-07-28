package com.etipress.gestion_artes.service;

import com.etipress.gestion_artes.dao.IDao;
import com.etipress.gestion_artes.dto.HistorialDTO;
import com.etipress.gestion_artes.model.Arte;
import com.etipress.gestion_artes.model.Historial;
import com.etipress.gestion_artes.repository.ArteRepository;
import com.etipress.gestion_artes.repository.HistorialRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class HistorialService implements IDao<HistorialDTO, Long> {

    private final HistorialRepository historialRepository;
    private final ArteRepository arteRepository;

    @Override
    public List<HistorialDTO> listar() {
        return historialRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<HistorialDTO> buscarPorId(Long id) {
        return historialRepository.findById(id).map(this::toDTO);
    }

    @Override
    public Optional<HistorialDTO> guardar(HistorialDTO dto) {
        return arteRepository.findById(dto.getIdarchivoarte()).map(arte -> {
            Historial historial = toEntity(dto, arte);
            return toDTO(historialRepository.save(historial));
        });
    }

    @Override
    public Optional<HistorialDTO> actualizar(Long id, HistorialDTO dto) {
        Optional<Historial> existente = historialRepository.findById(id);
        Optional<Arte> arte = arteRepository.findById(dto.getIdarchivoarte());
        if (existente.isEmpty() || arte.isEmpty()) {
            return Optional.empty();
        }
        Historial historial = existente.get();
        historial.setDescripcion(dto.getDescripcion());
        historial.setFecha(dto.getFecha());
        historial.setArte(arte.get());
        return Optional.of(toDTO(historialRepository.save(historial)));
    }

    @Override
    public boolean eliminar(Long id) {
        if (historialRepository.existsById(id)) {
            historialRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public List<HistorialDTO> listarPorArte(Long idarchivoarte) {
        return historialRepository.findByArte_Idarchivoarte(idarchivoarte).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    private HistorialDTO toDTO(Historial h) {
        return new HistorialDTO(
                h.getIdhistorial(),
                h.getDescripcion(),
                h.getFecha(),
                h.getArte() != null ? h.getArte().getIdarchivoarte() : null
        );
    }

    private Historial toEntity(HistorialDTO dto, Arte arte) {
        Historial h = new Historial();
        h.setDescripcion(dto.getDescripcion());
        h.setFecha(dto.getFecha());
        h.setArte(arte);
        return h;
    }
}
