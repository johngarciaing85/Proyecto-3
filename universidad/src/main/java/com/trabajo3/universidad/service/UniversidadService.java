package com.trabajo3.universidad.service;
import com.trabajo3.universidad.entity.Universidad;
import com.trabajo3.universidad.repository.UniversidadRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UniversidadService {

    private final UniversidadRepository universidadRepository;

    public List<Universidad> listarTodas() {
        return universidadRepository.findAll();
    }

    public Universidad buscarPorId(Long id) {
        return universidadRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Universidad no encontrada: " + id));
    }

    public Universidad guardar(Universidad universidad) {
        return universidadRepository.save(universidad);
    }

    public void eliminar(Long id) {
        universidadRepository.deleteById(id);
    }
}