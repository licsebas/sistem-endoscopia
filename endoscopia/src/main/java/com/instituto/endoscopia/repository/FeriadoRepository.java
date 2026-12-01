package com.instituto.endoscopia.repository;

import com.instituto.endoscopia.model.Feriado;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FeriadoRepository extends JpaRepository<Feriado, Long> {
}