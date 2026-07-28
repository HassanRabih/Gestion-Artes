package com.etipress.gestion_artes.service;

import com.etipress.gestion_artes.dao.IDao;
import com.etipress.gestion_artes.dto.ArteDTO;
import com.etipress.gestion_artes.model.Arte;
import com.etipress.gestion_artes.model.Proyecto;
import com.etipress.gestion_artes.repository.ArteRepository;
import com.etipress.gestion_artes.repository.ProyectoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ArteService implements IDao<ArteDTO, Long> {

    private final ArteRepository arteRepository;
    private final ProyectoRepository proyectoRepository;

    @Override
    public List<ArteDTO> listar() {
        return arteRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<ArteDTO> buscarPorId(Long id) {
        return arteRepository.findById(id).map(this::toDTO);
    }

    @Override
    public Optional<ArteDTO> guardar(ArteDTO dto) {
        return proyectoRepository.findById(dto.getIdproyecto()).map(proyecto -> {
            Arte arte = toEntity(dto, proyecto);
            return toDTO(arteRepository.save(arte));
        });
    }

    @Override
    public Optional<ArteDTO> actualizar(Long id, ArteDTO dto) {
        Optional<Arte> existente = arteRepository.findById(id);
        Optional<Proyecto> proyecto = proyectoRepository.findById(dto.getIdproyecto());
        if (existente.isEmpty() || proyecto.isEmpty()) {
            return Optional.empty();
        }
        Arte arte = existente.get();
        arte.setNombre(dto.getNombre());
        arte.setVersion(dto.getVersion());
        arte.setRutaarchivo(dto.getRutaarchivo());
        arte.setFechacarga(dto.getFechacarga());
        arte.setProyecto(proyecto.get());
        return Optional.of(toDTO(arteRepository.save(arte)));
    }

    @Override
    public boolean eliminar(Long id) {
        if (arteRepository.existsById(id)) {
            arteRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public List<ArteDTO> listarPorProyecto(Long idproyecto) {
        return arteRepository.findByProyecto_Idproyecto(idproyecto).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    private ArteDTO toDTO(Arte a) {
        return new ArteDTO(
                a.getIdarchivoarte(),
                a.getNombre(),
                a.getVersion(),
                a.getRutaarchivo(),
                a.getFechacarga(),
                a.getProyecto() != null ? a.getProyecto().getIdproyecto() : null
        );
    }

    private Arte toEntity(ArteDTO dto, Proyecto proyecto) {
        Arte a = new Arte();
        a.setNombre(dto.getNombre());
        a.setVersion(dto.getVersion());
        a.setRutaarchivo(dto.getRutaarchivo());
        a.setFechacarga(dto.getFechacarga());
        a.setProyecto(proyecto);
        return a;
    }
}
