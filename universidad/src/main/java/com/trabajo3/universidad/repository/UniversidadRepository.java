// UniversidadRepository.java
package com.trabajo3.universidad.repository;

import com.trabajo3.universidad.entity.Universidad;  // ← corregido
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface UniversidadRepository extends JpaRepository<Universidad, Long> {
    List<Universidad> findByTipo(Universidad.TipoUniversidad tipo);
    List<Universidad> findByCiudad(String ciudad);
}