
package com.sena.sistemaaprendices.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.sena.sistemaaprendices.model.Competencia;
import com.sena.sistemaaprendices.model.FichaCompetencia;
import com.sena.sistemaaprendices.repository.CompetenciaRepository;
import com.sena.sistemaaprendices.repository.FichaCompetenciaRepository;
import com.sena.sistemaaprendices.repository.FichaRepository;

@Service
public class FichaCompetenciaService {

    private final FichaCompetenciaRepository relacionRepository;
    private final FichaRepository fichaRepository;
    private final CompetenciaRepository competenciaRepository;

    public FichaCompetenciaService(
            FichaCompetenciaRepository relacionRepository,
            FichaRepository fichaRepository,
            CompetenciaRepository competenciaRepository) {

        this.relacionRepository = relacionRepository;
        this.fichaRepository = fichaRepository;
        this.competenciaRepository = competenciaRepository;
    }

    // Consultar las competencias de una ficha
    public List<Competencia> listarCompetenciasPorFicha(Long fichaId) {

        if (!fichaRepository.existsById(fichaId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "La ficha no existe");
        }

        List<FichaCompetencia> relaciones =
                relacionRepository.findByFichaId(fichaId);

        List<Long> ids = relaciones.stream()
                .map(FichaCompetencia::getCompetenciaId)
                .toList();

        return competenciaRepository.findAllById(ids);
    }

    // Asignar una competencia a una ficha
    public FichaCompetencia asignarCompetencia(
            Long fichaId, Long competenciaId) {

        if (!fichaRepository.existsById(fichaId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "La ficha no existe");
        }

        if (!competenciaRepository.existsById(competenciaId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "La competencia no existe");
        }

        if (relacionRepository.existsByFichaIdAndCompetenciaId(
                fichaId, competenciaId)) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Esta competencia ya está asignada a la ficha");
        }

        FichaCompetencia relacion = new FichaCompetencia();

        relacion.setFichaId(fichaId);
        relacion.setCompetenciaId(competenciaId);

        return relacionRepository.save(relacion);
    }

    // Retirar una competencia de una ficha
    @Transactional
    public void retirarCompetencia(Long fichaId, Long competenciaId) {

        if (!relacionRepository.existsByFichaIdAndCompetenciaId(
                fichaId, competenciaId)) {

            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "La competencia no está asignada a esta ficha");
        }

        relacionRepository.deleteByFichaIdAndCompetenciaId(
                fichaId, competenciaId);
    }
}
