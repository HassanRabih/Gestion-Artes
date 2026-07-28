package com.etipress.gestion_artes.controller;

import com.etipress.gestion_artes.dto.ProyectoDTO;
import com.etipress.gestion_artes.service.ProyectoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/proyectos")
@RequiredArgsConstructor
public class ProyectoController {

    private final ProyectoService proyectoService;

    @GetMapping
    public ResponseEntity<List<ProyectoDTO>> listar() {
        return ResponseEntity.ok(proyectoService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProyectoDTO> buscarPorId(@PathVariable Long id) {
        return proyectoService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/empresa/{idempresacliente}")
    public ResponseEntity<List<ProyectoDTO>> listarPorEmpresa(@PathVariable Long idempresacliente) {
        return ResponseEntity.ok(proyectoService.listarPorEmpresa(idempresacliente));
    }

    @GetMapping("/estado/{idestado}")
    public ResponseEntity<List<ProyectoDTO>> listarPorEstado(@PathVariable Long idestado) {
        return ResponseEntity.ok(proyectoService.listarPorEstado(idestado));
    }

    @PostMapping
    public ResponseEntity<ProyectoDTO> guardar(@RequestBody ProyectoDTO dto) {
        return proyectoService.guardar(dto)
                .map(saved -> ResponseEntity.status(HttpStatus.CREATED).body(saved))
                .orElse(ResponseEntity.badRequest().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProyectoDTO> actualizar(@PathVariable Long id,
                                                   @RequestBody ProyectoDTO dto) {
        return proyectoService.actualizar(id, dto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        return proyectoService.eliminar(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
}
