// EstudianteRepository.java
package com.trabajo3.universidad.repository;

import com.trabajo3.universidad.entity.Estudiante;  // ← corregido
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {
    List<Estudiante> findByProgramaId(Long programaId);
    List<Estudiante> findByTipoEstudiante(Estudiante.TipoEstudiante tipo);
}