package com.etipress.gestion_artes.service;

import com.etipress.gestion_artes.dao.IDao;
import com.etipress.gestion_artes.dto.ProyectoDTO;
import com.etipress.gestion_artes.model.EmpresaCliente;
import com.etipress.gestion_artes.model.Estado;
import com.etipress.gestion_artes.model.Proyecto;
import com.etipress.gestion_artes.repository.EmpresaClienteRepository;
import com.etipress.gestion_artes.repository.EstadoRepository;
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
public class ProyectoService implements IDao<ProyectoDTO, Long> {

    private final ProyectoRepository proyectoRepository;
    private final EstadoRepository estadoRepository;
    private final EmpresaClienteRepository empresaClienteRepository;

    @Override
    public List<ProyectoDTO> listar() {
        return proyectoRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<ProyectoDTO> buscarPorId(Long id) {
        return proyectoRepository.findById(id).map(this::toDTO);
    }

    @Override
    public Optional<ProyectoDTO> guardar(ProyectoDTO dto) {
        Optional<Estado> estado = estadoRepository.findById(dto.getIdestado());
        Optional<EmpresaCliente> empresa = empresaClienteRepository.findById(dto.getIdempresacliente());
        if (estado.isEmpty() || empresa.isEmpty()) {
            return Optional.empty();
        }
        Proyecto proyecto = toEntity(dto, estado.get(), empresa.get());
        return Optional.of(toDTO(proyectoRepository.save(proyecto)));
    }

    @Override
    public Optional<ProyectoDTO> actualizar(Long id, ProyectoDTO dto) {
        Optional<Proyecto> existente = proyectoRepository.findById(id);
        Optional<Estado> estado = estadoRepository.findById(dto.getIdestado());
        Optional<EmpresaCliente> empresa = empresaClienteRepository.findById(dto.getIdempresacliente());
        if (existente.isEmpty() || estado.isEmpty() || empresa.isEmpty()) {
            return Optional.empty();
        }
        Proyecto proyecto = existente.get();
        proyecto.setNombre(dto.getNombre());
        proyecto.setFecha(dto.getFecha());
        proyecto.setEstado(estado.get());
        proyecto.setEmpresaCliente(empresa.get());
        return Optional.of(toDTO(proyectoRepository.save(proyecto)));
    }

    @Override
    public boolean eliminar(Long id) {
        if (proyectoRepository.existsById(id)) {
            proyectoRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public List<ProyectoDTO> listarPorEmpresa(Long idempresacliente) {
        return proyectoRepository.findByEmpresaCliente_Idempresacliente(idempresacliente).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public List<ProyectoDTO> listarPorEstado(Long idestado) {
        return proyectoRepository.findByEstado_Idestado(idestado).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    private ProyectoDTO toDTO(Proyecto p) {
        return new ProyectoDTO(
                p.getIdproyecto(),
                p.getNombre(),
                p.getFecha(),
                p.getEstado() != null ? p.getEstado().getIdestado() : null,
                p.getEmpresaCliente() != null ? p.getEmpresaCliente().getIdempresacliente() : null
        );
    }

    private Proyecto toEntity(ProyectoDTO dto, Estado estado, EmpresaCliente empresa) {
        Proyecto p = new Proyecto();
        p.setNombre(dto.getNombre());
        p.setFecha(dto.getFecha());
        p.setEstado(estado);
        p.setEmpresaCliente(empresa);
        return p;
    }
}
