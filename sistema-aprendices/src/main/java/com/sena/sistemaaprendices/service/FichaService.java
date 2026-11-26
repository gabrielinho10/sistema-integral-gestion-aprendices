
package com.sena.sistemaaprendices.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sena.sistemaaprendices.model.Ficha;
import com.sena.sistemaaprendices.repository.FichaRepository;

@Service
public class FichaService {

    private final FichaRepository fichaRepository;

    public FichaService(FichaRepository fichaRepository) {
        this.fichaRepository = fichaRepository;
    }

    public List<Ficha> listarFichas() {
        return fichaRepository.findAll();
    }

    public Ficha buscarFicha(Long id) {
        return fichaRepository.findById(id).orElse(null);
    }

    public Ficha registrarFicha(Ficha ficha) {
        return fichaRepository.save(ficha);
    }

    public Ficha actualizarFicha(Long id, Ficha datosNuevos) {

        Ficha fichaExistente = buscarFicha(id);

        if (fichaExistente == null) {
            return null;
        }

        fichaExistente.setNumeroFicha(datosNuevos.getNumeroFicha());
        fichaExistente.setNombrePrograma(datosNuevos.getNombrePrograma());
        fichaExistente.setFechaInicio(datosNuevos.getFechaInicio());
        fichaExistente.setFechaFin(datosNuevos.getFechaFin());
        fichaExistente.setEstado(datosNuevos.getEstado());
        fichaExistente.setInstructorId(datosNuevos.getInstructorId());

        return fichaRepository.save(fichaExistente);
    }

    public boolean eliminarFicha(Long id) {

        if (!fichaRepository.existsById(id)) {
            return false;
        }

        fichaRepository.deleteById(id);
        return true;
    }
}
