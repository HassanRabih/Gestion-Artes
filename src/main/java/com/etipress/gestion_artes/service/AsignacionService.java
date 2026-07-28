package com.etipress.gestion_artes.service;

import com.etipress.gestion_artes.dto.AsignacionDTO;
import com.etipress.gestion_artes.model.Asignacion;
import com.etipress.gestion_artes.model.AsignacionId;
import com.etipress.gestion_artes.model.Proyecto;
import com.etipress.gestion_artes.model.Usuario;
import com.etipress.gestion_artes.repository.AsignacionRepository;
import com.etipress.gestion_artes.repository.ProyectoRepository;
import com.etipress.gestion_artes.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class AsignacionService {

    private final AsignacionRepository asignacionRepository;
    private final UsuarioRepository usuarioRepository;
    private final ProyectoRepository proyectoRepository;

    public List<AsignacionDTO> listar() {
        return asignacionRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public Optional<AsignacionDTO> buscarPorId(Long idusuario, Long idproyecto) {
        AsignacionId id = new AsignacionId(idusuario, idproyecto);
        return asignacionRepository.findById(id).map(this::toDTO);
    }

    public List<AsignacionDTO> listarPorUsuario(Long idusuario) {
        return asignacionRepository.findById_Idusuario(idusuario).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public List<AsignacionDTO> listarPorProyecto(Long idproyecto) {
        return asignacionRepository.findById_Idproyecto(idproyecto).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public Optional<AsignacionDTO> guardar(AsignacionDTO dto) {
        Optional<Usuario> usuario = usuarioRepository.findById(dto.getIdusuario());
        Optional<Proyecto> proyecto = proyectoRepository.findById(dto.getIdproyecto());
        if (usuario.isEmpty() || proyecto.isEmpty()) {
            return Optional.empty();
        }
        Asignacion asignacion = toEntity(dto, usuario.get(), proyecto.get());
        return Optional.of(toDTO(asignacionRepository.save(asignacion)));
    }

    public Optional<AsignacionDTO> actualizar(Long idusuario, Long idproyecto, AsignacionDTO dto) {
        AsignacionId id = new AsignacionId(idusuario, idproyecto);
        return asignacionRepository.findById(id).map(existente -> {
            existente.setFecha(dto.getFecha());
            return toDTO(asignacionRepository.save(existente));
        });
    }

    public boolean eliminar(Long idusuario, Long idproyecto) {
        AsignacionId id = new AsignacionId(idusuario, idproyecto);
        if (asignacionRepository.existsById(id)) {
            asignacionRepository.deleteById(id);
            return true;
        }
        return false;
    }

    private AsignacionDTO toDTO(Asignacion a) {
        return new AsignacionDTO(
                a.getId().getIdusuario(),
                a.getId().getIdproyecto(),
                a.getFecha()
        );
    }

    private Asignacion toEntity(AsignacionDTO dto, Usuario usuario, Proyecto proyecto) {
        AsignacionId id = new AsignacionId(dto.getIdusuario(), dto.getIdproyecto());
        Asignacion a = new Asignacion();
        a.setId(id);
        a.setFecha(dto.getFecha());
        a.setUsuario(usuario);
        a.setProyecto(proyecto);
        return a;
    }
}
