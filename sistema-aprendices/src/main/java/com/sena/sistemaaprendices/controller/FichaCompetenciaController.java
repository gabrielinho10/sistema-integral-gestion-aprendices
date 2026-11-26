
package com.sena.sistemaaprendices.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sena.sistemaaprendices.model.Competencia;
import com.sena.sistemaaprendices.model.FichaCompetencia;
import com.sena.sistemaaprendices.service.FichaCompetenciaService;

@RestController
@RequestMapping("/api/fichas")
public class FichaCompetenciaController {

    private final FichaCompetenciaService service;

    public FichaCompetenciaController(FichaCompetenciaService service) {
        this.service = service;
    }

    // Consultar competencias asignadas a una ficha
    @GetMapping("/{fichaId}/competencias")
    public List<Competencia> listarCompetencias(
            @PathVariable Long fichaId) {

        return service.listarCompetenciasPorFicha(fichaId);
    }

    // Asignar una competencia a una ficha
    @PostMapping("/{fichaId}/competencias/{competenciaId}")
    public ResponseEntity<FichaCompetencia> asignarCompetencia(
            @PathVariable Long fichaId,
            @PathVariable Long competenciaId) {

        FichaCompetencia relacion =
                service.asignarCompetencia(fichaId, competenciaId);

        return ResponseEntity.status(201).body(relacion);
    }

    // Retirar una competencia de una ficha
    @DeleteMapping("/{fichaId}/competencias/{competenciaId}")
    public ResponseEntity<Void> retirarCompetencia(
            @PathVariable Long fichaId,
            @PathVariable Long competenciaId) {

        service.retirarCompetencia(fichaId, competenciaId);

        return ResponseEntity.noContent().build();
    }
}
