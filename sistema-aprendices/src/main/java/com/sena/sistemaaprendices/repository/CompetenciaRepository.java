package com.sena.sistemaaprendices.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sena.sistemaaprendices.model.Competencia;

public interface CompetenciaRepository extends JpaRepository<Competencia, Long> {

    long countByEstadoTrue();

}