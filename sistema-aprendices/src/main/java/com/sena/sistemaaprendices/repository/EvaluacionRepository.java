
package com.sena.sistemaaprendices.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.sena.sistemaaprendices.model.Evaluacion;

public interface EvaluacionRepository
        extends JpaRepository<Evaluacion, Long> {

    // Buscar evaluaciones de un aprendiz
    List<Evaluacion> findByAprendizId(Long aprendizId);

    // Buscar evaluaciones de una competencia
    List<Evaluacion> findByCompetenciaId(Long competenciaId);

    // Calcular el promedio general de todas las notas
    @Query("SELECT AVG(e.nota) FROM Evaluacion e")
    Double calcularPromedioGeneral();

}
