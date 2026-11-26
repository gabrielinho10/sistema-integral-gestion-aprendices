package com.sena.sistemaaprendices.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sena.sistemaaprendices.model.Ficha;

public interface FichaRepository extends JpaRepository<Ficha, Long> {

    long countByEstado(String estado);

}