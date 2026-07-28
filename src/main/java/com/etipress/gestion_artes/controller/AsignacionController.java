package com.etipress.gestion_artes.controller;

import com.etipress.gestion_artes.dto.AsignacionDTO;
import com.etipress.gestion_artes.service.AsignacionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/asignaciones")
@RequiredArgsConstructor
public class AsignacionController {

    private final AsignacionService asignacionService;

    @GetMapping
    public ResponseEntity<List<AsignacionDTO>> listar() {
        return ResponseEntity.ok(asignacionService.listar());
    }

    @GetMapping("/usuario/{idusuario}/proyecto/{idproyecto}")
    public ResponseEntity<AsignacionDTO> buscarPorId(@PathVariable Long idusuario,
                                                      @PathVariable Long idproyecto) {
        return asignacionService.buscarPorId(idusuario, idproyecto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/usuario/{idusuario}")
    public ResponseEntity<List<AsignacionDTO>> listarPorUsuario(@PathVariable Long idusuario) {
        return ResponseEntity.ok(asignacionService.listarPorUsuario(idusuario));
    }

    @GetMapping("/proyecto/{idproyecto}")
    public ResponseEntity<List<AsignacionDTO>> listarPorProyecto(@PathVariable Long idproyecto) {
        return ResponseEntity.ok(asignacionService.listarPorProyecto(idproyecto));
    }

    @PostMapping
    public ResponseEntity<AsignacionDTO> guardar(@RequestBody AsignacionDTO dto) {
        return asignacionService.guardar(dto)
                .map(saved -> ResponseEntity.status(HttpStatus.CREATED).body(saved))
                .orElse(ResponseEntity.badRequest().build());
    }

    @PutMapping("/usuario/{idusuario}/proyecto/{idproyecto}")
    public ResponseEntity<AsignacionDTO> actualizar(@PathVariable Long idusuario,
                                                     @PathVariable Long idproyecto,
                                                     @RequestBody AsignacionDTO dto) {
        return asignacionService.actualizar(idusuario, idproyecto, dto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/usuario/{idusuario}/proyecto/{idproyecto}")
    public ResponseEntity<Void> eliminar(@PathVariable Long idusuario,
                                          @PathVariable Long idproyecto) {
        return asignacionService.eliminar(idusuario, idproyecto)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
}
