package com.etipress.gestion_artes.controller;

import com.etipress.gestion_artes.dto.ArteDTO;
import com.etipress.gestion_artes.service.ArteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/artes")
@RequiredArgsConstructor
public class ArteController {

    private final ArteService arteService;

    @GetMapping
    public ResponseEntity<List<ArteDTO>> listar() {
        return ResponseEntity.ok(arteService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ArteDTO> buscarPorId(@PathVariable Long id) {
        return arteService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/proyecto/{idproyecto}")
    public ResponseEntity<List<ArteDTO>> listarPorProyecto(@PathVariable Long idproyecto) {
        return ResponseEntity.ok(arteService.listarPorProyecto(idproyecto));
    }

    @PostMapping
    public ResponseEntity<ArteDTO> guardar(@RequestBody ArteDTO dto) {
        return arteService.guardar(dto)
                .map(saved -> ResponseEntity.status(HttpStatus.CREATED).body(saved))
                .orElse(ResponseEntity.badRequest().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ArteDTO> actualizar(@PathVariable Long id, @RequestBody ArteDTO dto) {
        return arteService.actualizar(id, dto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        return arteService.eliminar(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
}
