package com.trabajo3.universidad.controller;
import com.trabajo3.universidad.entity.Docente;
import com.trabajo3.universidad.service.DocenteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/docentes")
@RequiredArgsConstructor
public class DocenteController {

    private final DocenteService docenteService;

    @GetMapping
    public List<Docente> listar() {
        return docenteService.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Docente> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(docenteService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<Docente> crear(@RequestBody Docente docente) {
        return ResponseEntity.ok(docenteService.guardar(docente));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Docente> actualizar(
            @PathVariable Long id,
            @RequestBody Docente datos) {
        return ResponseEntity.ok(docenteService.actualizar(id, datos));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        docenteService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/facultad/{facultadId}")
    public List<Docente> porFacultad(@PathVariable Long facultadId) {
        return docenteService.porFacultad(facultadId);
    }
}