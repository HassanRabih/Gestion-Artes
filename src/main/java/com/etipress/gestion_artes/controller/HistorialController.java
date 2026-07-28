package com.etipress.gestion_artes.controller;

import com.etipress.gestion_artes.dto.HistorialDTO;
import com.etipress.gestion_artes.service.HistorialService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/historial")
@RequiredArgsConstructor
public class HistorialController {

    private final HistorialService historialService;

    @GetMapping
    public ResponseEntity<List<HistorialDTO>> listar() {
        return ResponseEntity.ok(historialService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<HistorialDTO> buscarPorId(@PathVariable Long id) {
        return historialService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/arte/{idarchivoarte}")
    public ResponseEntity<List<HistorialDTO>> listarPorArte(@PathVariable Long idarchivoarte) {
        return ResponseEntity.ok(historialService.listarPorArte(idarchivoarte));
    }

    @PostMapping
    public ResponseEntity<HistorialDTO> guardar(@RequestBody HistorialDTO dto) {
        return historialService.guardar(dto)
                .map(saved -> ResponseEntity.status(HttpStatus.CREATED).body(saved))
                .orElse(ResponseEntity.badRequest().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<HistorialDTO> actualizar(@PathVariable Long id,
                                                    @RequestBody HistorialDTO dto) {
        return historialService.actualizar(id, dto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        return historialService.eliminar(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
}
