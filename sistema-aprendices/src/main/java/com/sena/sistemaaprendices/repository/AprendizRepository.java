package com.sena.sistemaaprendices.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sena.sistemaaprendices.model.Aprendiz;

public interface AprendizRepository extends JpaRepository<Aprendiz, Long> {

    long countByEstado(String estado);

}