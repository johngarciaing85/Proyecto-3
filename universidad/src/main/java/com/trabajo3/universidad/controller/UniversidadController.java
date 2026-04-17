package com.trabajo3.universidad.controller;
import com.trabajo3.universidad.entity.Universidad;
import com.trabajo3.universidad.service.UniversidadService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/universidades")
@RequiredArgsConstructor
public class UniversidadController {

    private final UniversidadService universidadService;

    @GetMapping
    public List<Universidad> listar() {
        return universidadService.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Universidad> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(universidadService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<Universidad> crear(@RequestBody Universidad universidad) {
        return ResponseEntity.ok(universidadService.guardar(universidad));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        universidadService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}