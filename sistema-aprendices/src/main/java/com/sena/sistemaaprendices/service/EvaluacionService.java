package com.sena.sistemaaprendices.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.sena.sistemaaprendices.model.Evaluacion;
import com.sena.sistemaaprendices.repository.EvaluacionRepository;
import com.sena.sistemaaprendices.repository.AprendizRepository;
import com.sena.sistemaaprendices.repository.CompetenciaRepository;

@Service
public class EvaluacionService {

    private final EvaluacionRepository evaluacionRepository;
    private final AprendizRepository aprendizRepository;
    private final CompetenciaRepository competenciaRepository;

    public EvaluacionService(
            EvaluacionRepository evaluacionRepository,
            AprendizRepository aprendizRepository,
            CompetenciaRepository competenciaRepository) {

        this.evaluacionRepository = evaluacionRepository;
        this.aprendizRepository = aprendizRepository;
        this.competenciaRepository = competenciaRepository;
    }

    // Listar todas las evaluaciones
    public List<Evaluacion> listarEvaluaciones() {
        return evaluacionRepository.findAll();
    }

    // Buscar una evaluación por su ID
    public Evaluacion buscarEvaluacion(Long id) {
        return evaluacionRepository.findById(id).orElse(null);
    }

    // Consultar evaluaciones de un aprendiz
    public List<Evaluacion> listarPorAprendiz(Long aprendizId) {

        if (!aprendizRepository.existsById(aprendizId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "El aprendiz no existe");
        }

        return evaluacionRepository.findByAprendizId(aprendizId);
    }

    // Consultar evaluaciones de una competencia
    public List<Evaluacion> listarPorCompetencia(Long competenciaId) {

        if (!competenciaRepository.existsById(competenciaId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "La competencia no existe");
        }

        return evaluacionRepository.findByCompetenciaId(competenciaId);
    }

    // Registrar una evaluación
    public Evaluacion registrarEvaluacion(Evaluacion evaluacion) {

        validarEvaluacion(evaluacion);

        return evaluacionRepository.save(evaluacion);
    }

    // Actualizar una evaluación
    public Evaluacion actualizarEvaluacion(
            Long id, Evaluacion datosNuevos) {

        Evaluacion existente = buscarEvaluacion(id);

        if (existente == null) {
            return null;
        }

        validarEvaluacion(datosNuevos);

        existente.setAprendizId(datosNuevos.getAprendizId());
        existente.setCompetenciaId(datosNuevos.getCompetenciaId());
        existente.setNota(datosNuevos.getNota());
        existente.setFechaEvaluacion(datosNuevos.getFechaEvaluacion());
        existente.setObservacion(datosNuevos.getObservacion());

        return evaluacionRepository.save(existente);
    }

    // Eliminar una evaluación
    public boolean eliminarEvaluacion(Long id) {

        if (!evaluacionRepository.existsById(id)) {
            return false;
        }

        evaluacionRepository.deleteById(id);

        return true;
    }

    // Calcular promedio de notas de un aprendiz
    public BigDecimal calcularPromedio(Long aprendizId) {

        List<Evaluacion> evaluaciones = listarPorAprendiz(aprendizId);

        if (evaluaciones.isEmpty()) {
            return BigDecimal.ZERO;
        }

        BigDecimal suma = evaluaciones.stream()
                .map(Evaluacion::getNota)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return suma.divide(
                BigDecimal.valueOf(evaluaciones.size()),
                2,
                java.math.RoundingMode.HALF_UP);
    }

    // Validaciones antes de guardar
    private void validarEvaluacion(Evaluacion evaluacion) {

        if (evaluacion.getAprendizId() == null ||
                !aprendizRepository.existsById(evaluacion.getAprendizId())) {

            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "El aprendiz no existe");
        }

        if (evaluacion.getCompetenciaId() == null ||
                !competenciaRepository.existsById(
                        evaluacion.getCompetenciaId())) {

            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "La competencia no existe");
        }

        if (evaluacion.getNota() == null ||
                evaluacion.getNota().compareTo(BigDecimal.ZERO) < 0 ||
                evaluacion.getNota().compareTo(
                        new BigDecimal("9.99")) > 0) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La nota debe estar entre 0.00 y 9.99");
        }

        if (evaluacion.getFechaEvaluacion() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La fecha de evaluación es obligatoria");
        }
    }
}