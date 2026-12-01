package com.instituto.endoscopia.repository;

import com.instituto.endoscopia.model.SaldoVacaciones;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface SaldoVacacionesRepository extends JpaRepository<SaldoVacaciones, Long> {
    Optional<SaldoVacaciones> findByUsernameAndAnio(String username, int anio);
}