package com.instituto.endoscopia.repository;

import com.instituto.endoscopia.model.Licencia;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LicenciaRepository extends JpaRepository<Licencia, Long> {
    List<Licencia> findByUsername(String username);
    List<Licencia> findByEstado(String estado);
}

