
package com.sena.sistemaaprendices.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sena.sistemaaprendices.model.Competencia;
import com.sena.sistemaaprendices.service.CompetenciaService;

@RestController
@RequestMapping("/api/competencias")
public class CompetenciaController {

    private final CompetenciaService competenciaService;

    public CompetenciaController(CompetenciaService competenciaService) {
        this.competenciaService = competenciaService;
    }

    @GetMapping
    public List<Competencia> listarCompetencias() {
        return competenciaService.listarCompetencias();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Competencia> buscarCompetencia(@PathVariable Long id) {

        Competencia competencia = competenciaService.buscarCompetencia(id);

        if (competencia == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(competencia);
    }

    @PostMapping
    public ResponseEntity<Competencia> registrarCompetencia(
            @RequestBody Competencia competencia) {

        Competencia nueva =
                competenciaService.registrarCompetencia(competencia);

        return ResponseEntity.status(201).body(nueva);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Competencia> actualizarCompetencia(
            @PathVariable Long id,
            @RequestBody Competencia datosNuevos) {

        Competencia actualizada =
                competenciaService.actualizarCompetencia(id, datosNuevos);

        if (actualizada == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(actualizada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCompetencia(@PathVariable Long id) {

        boolean eliminada = competenciaService.eliminarCompetencia(id);

        if (!eliminada) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}
