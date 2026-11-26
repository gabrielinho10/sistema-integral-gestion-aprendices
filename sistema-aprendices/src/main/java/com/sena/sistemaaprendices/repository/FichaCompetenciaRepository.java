
package com.sena.sistemaaprendices.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.sistemaaprendices.model.FichaCompetencia;

public interface FichaCompetenciaRepository
        extends JpaRepository<FichaCompetencia, Long> {

    List<FichaCompetencia> findByFichaId(Long fichaId);

    boolean existsByFichaIdAndCompetenciaId(
            Long fichaId, Long competenciaId);

    void deleteByFichaIdAndCompetenciaId(
            Long fichaId, Long competenciaId);
}
