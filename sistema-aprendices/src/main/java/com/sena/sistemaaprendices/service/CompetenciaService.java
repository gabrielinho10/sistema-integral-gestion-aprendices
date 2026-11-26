
package com.sena.sistemaaprendices.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sena.sistemaaprendices.model.Competencia;
import com.sena.sistemaaprendices.repository.CompetenciaRepository;

@Service
public class CompetenciaService {

    private final CompetenciaRepository competenciaRepository;

    public CompetenciaService(CompetenciaRepository competenciaRepository) {
        this.competenciaRepository = competenciaRepository;
    }

    public List<Competencia> listarCompetencias() {
        return competenciaRepository.findAll();
    }

    public Competencia buscarCompetencia(Long id) {
        return competenciaRepository.findById(id).orElse(null);
    }

    public Competencia registrarCompetencia(Competencia competencia) {
        return competenciaRepository.save(competencia);
    }

    public Competencia actualizarCompetencia(Long id, Competencia datosNuevos) {

        Competencia existente = buscarCompetencia(id);

        if (existente == null) {
            return null;
        }

        existente.setCodigo(datosNuevos.getCodigo());
        existente.setNombre(datosNuevos.getNombre());
        existente.setDescripcion(datosNuevos.getDescripcion());
        existente.setEstado(datosNuevos.getEstado());

        return competenciaRepository.save(existente);
    }

    public boolean eliminarCompetencia(Long id) {

        if (!competenciaRepository.existsById(id)) {
            return false;
        }

        competenciaRepository.deleteById(id);
        return true;
    }
}
