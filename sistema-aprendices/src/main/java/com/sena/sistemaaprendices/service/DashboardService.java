
package com.sena.sistemaaprendices.service;

import org.springframework.stereotype.Service;

import com.sena.sistemaaprendices.dto.DashboardResumen;

import com.sena.sistemaaprendices.repository.AprendizRepository;
import com.sena.sistemaaprendices.repository.InstructorRepository;
import com.sena.sistemaaprendices.repository.FichaRepository;
import com.sena.sistemaaprendices.repository.CompetenciaRepository;
import com.sena.sistemaaprendices.repository.EvaluacionRepository;

@Service
public class DashboardService {

    // Repositorios que necesitamos utilizar
    private final AprendizRepository aprendizRepository;
    private final InstructorRepository instructorRepository;
    private final FichaRepository fichaRepository;
    private final CompetenciaRepository competenciaRepository;
    private final EvaluacionRepository evaluacionRepository;

    // Constructor: recibe los cinco repositorios
    public DashboardService(
            AprendizRepository aprendizRepository,
            InstructorRepository instructorRepository,
            FichaRepository fichaRepository,
            CompetenciaRepository competenciaRepository,
            EvaluacionRepository evaluacionRepository) {

        this.aprendizRepository = aprendizRepository;
        this.instructorRepository = instructorRepository;
        this.fichaRepository = fichaRepository;
        this.competenciaRepository = competenciaRepository;
        this.evaluacionRepository = evaluacionRepository;
    }

    // Método que obtiene todas las estadísticas
    public DashboardResumen obtenerResumen() {

        // Contar todos los aprendices
        long totalAprendices = aprendizRepository.count();

        // Contar aprendices activos
        long aprendicesActivos =
                aprendizRepository.countByEstado("ACTIVO");

        // Contar todos los instructores
        long totalInstructores = instructorRepository.count();

        // Contar todas las fichas
        long totalFichas = fichaRepository.count();

        // Contar fichas activas
        long fichasActivas =
                fichaRepository.countByEstado("ACTIVA");

        // Contar todas las competencias
        long totalCompetencias = competenciaRepository.count();

        // Contar todas las evaluaciones
        long totalEvaluaciones = evaluacionRepository.count();

        // Calcular el promedio general
        Double promedioGeneral =
                evaluacionRepository.calcularPromedioGeneral();

        // Si todavía no hay evaluaciones, mostrar cero
        if (promedioGeneral == null) {
            promedioGeneral = 0.0;
        }

        // Organizar todos los resultados
        return new DashboardResumen(
                totalAprendices,
                aprendicesActivos,
                totalInstructores,
                totalFichas,
                fichasActivas,
                totalCompetencias,
                totalEvaluaciones,
                promedioGeneral
        );
    }
}
