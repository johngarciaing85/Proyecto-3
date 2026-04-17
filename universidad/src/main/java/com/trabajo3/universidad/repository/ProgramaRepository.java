
package com.trabajo3.universidad.repository;

import com.trabajo3.universidad.entity.Programa;  // ← corregido
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProgramaRepository extends JpaRepository<Programa, Long> {
    List<Programa> findByFacultadId(Long facultadId);
    List<Programa> findByTipo(Programa.TipoPrograma tipo);
}