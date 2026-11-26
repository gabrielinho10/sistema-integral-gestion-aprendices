
package com.sena.sistemaaprendices.controller;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sena.sistemaaprendices.model.Evaluacion;
import com.sena.sistemaaprendices.service.EvaluacionService;

@RestController
@RequestMapping("/api/evaluaciones")
public class EvaluacionController {

    private final EvaluacionService evaluacionService;

    public EvaluacionController(EvaluacionService evaluacionService) {
        this.evaluacionService = evaluacionService;
    }

    @GetMapping
    public List<Evaluacion> listarEvaluaciones() {
        return evaluacionService.listarEvaluaciones();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Evaluacion> buscarEvaluacion(
            @PathVariable Long id) {

        Evaluacion evaluacion =
                evaluacionService.buscarEvaluacion(id);

        if (evaluacion == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(evaluacion);
    }

    @GetMapping("/aprendiz/{aprendizId}")
    public List<Evaluacion> listarPorAprendiz(
            @PathVariable Long aprendizId) {

        return evaluacionService.listarPorAprendiz(aprendizId);
    }

    @GetMapping("/competencia/{competenciaId}")
    public List<Evaluacion> listarPorCompetencia(
            @PathVariable Long competenciaId) {

        return evaluacionService.listarPorCompetencia(competenciaId);
    }

    @GetMapping("/promedio/{aprendizId}")
    public BigDecimal calcularPromedio(
            @PathVariable Long aprendizId) {

        return evaluacionService.calcularPromedio(aprendizId);
    }

    @PostMapping
    public ResponseEntity<Evaluacion> registrarEvaluacion(
            @RequestBody Evaluacion evaluacion) {

        Evaluacion nueva =
                evaluacionService.registrarEvaluacion(evaluacion);

        return ResponseEntity.status(201).body(nueva);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Evaluacion> actualizarEvaluacion(
            @PathVariable Long id,
            @RequestBody Evaluacion datosNuevos) {

        Evaluacion actualizada =
                evaluacionService.actualizarEvaluacion(id, datosNuevos);

        if (actualizada == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(actualizada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarEvaluacion(
            @PathVariable Long id) {

        boolean eliminada =
                evaluacionService.eliminarEvaluacion(id);

        if (!eliminada) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}
