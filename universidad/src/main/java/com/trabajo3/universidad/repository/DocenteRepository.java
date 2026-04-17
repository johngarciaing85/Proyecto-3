// DocenteRepository.java
package com.trabajo3.universidad.repository;

import com.trabajo3.universidad.entity.Docente;  // ← corregido
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DocenteRepository extends JpaRepository<Docente, Long> {
    List<Docente> findByTipoDocente(Docente.TipoDocente tipo);
    List<Docente> findByFacultadId(Long facultadId);
}