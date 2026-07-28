package com.etipress.gestion_artes.controller;

import com.etipress.gestion_artes.dto.EmpresaClienteDTO;
import com.etipress.gestion_artes.service.EmpresaClienteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/empresas")
@RequiredArgsConstructor
public class EmpresaClienteController {

    private final EmpresaClienteService empresaClienteService;

    @GetMapping
    public ResponseEntity<List<EmpresaClienteDTO>> listar() {
        return ResponseEntity.ok(empresaClienteService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmpresaClienteDTO> buscarPorId(@PathVariable Long id) {
        return empresaClienteService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/nit/{nit}")
    public ResponseEntity<EmpresaClienteDTO> buscarPorNit(@PathVariable String nit) {
        return empresaClienteService.buscarPorNit(nit)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<EmpresaClienteDTO> guardar(@RequestBody EmpresaClienteDTO dto) {
        return empresaClienteService.guardar(dto)
                .map(saved -> ResponseEntity.status(HttpStatus.CREATED).body(saved))
                .orElse(ResponseEntity.badRequest().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmpresaClienteDTO> actualizar(@PathVariable Long id,
                                                         @RequestBody EmpresaClienteDTO dto) {
        return empresaClienteService.actualizar(id, dto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        return empresaClienteService.eliminar(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
}
