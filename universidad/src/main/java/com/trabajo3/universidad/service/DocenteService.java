package com.trabajo3.universidad.service;
import com.trabajo3.universidad.entity.Docente;
import com.trabajo3.universidad.repository.DocenteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DocenteService {

    private final DocenteRepository docenteRepository;

    public List<Docente> listarTodos() {
        return docenteRepository.findAll();
    }

    public Docente buscarPorId(Long id) {
        return docenteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Docente no encontrado: " + id));
    }

    public Docente guardar(Docente docente) {
        return docenteRepository.save(docente);
    }

    public Docente actualizar(Long id, Docente datos) {
        Docente existente = buscarPorId(id);
        existente.setNombre(datos.getNombre());
        existente.setApellido(datos.getApellido());
        existente.setTipoDocente(datos.getTipoDocente());
        existente.setTitulo(datos.getTitulo());
        return docenteRepository.save(existente);
    }

    public void eliminar(Long id) {
        docenteRepository.deleteById(id);
    }

    public List<Docente> porFacultad(Long facultadId) {
        return docenteRepository.findByFacultadId(facultadId);
    }
}