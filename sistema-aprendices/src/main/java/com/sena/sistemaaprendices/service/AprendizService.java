
package com.sena.sistemaaprendices.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sena.sistemaaprendices.model.Aprendiz;
import com.sena.sistemaaprendices.repository.AprendizRepository;

@Service
public class AprendizService {

    private final AprendizRepository aprendizRepository;

    // Constructor
    public AprendizService(AprendizRepository aprendizRepository) {
        this.aprendizRepository = aprendizRepository;
    }

    // Consultar todos los aprendices
    public List<Aprendiz> listarAprendices() {
        return aprendizRepository.findAll();
    }

    // Buscar un aprendiz por su ID
    public Aprendiz buscarAprendiz(Long id) {
        return aprendizRepository.findById(id).orElse(null);
    }

    // Registrar un aprendiz
    public Aprendiz registrarAprendiz(Aprendiz aprendiz) {
        return aprendizRepository.save(aprendiz);
    }

    // Actualizar un aprendiz
    public Aprendiz actualizarAprendiz(Long id, Aprendiz datosNuevos) {

        Aprendiz aprendizExistente = aprendizRepository.findById(id)
                .orElse(null);

        if (aprendizExistente == null) {
            return null;
        }

        aprendizExistente.setDocumento(datosNuevos.getDocumento());
        aprendizExistente.setNombres(datosNuevos.getNombres());
        aprendizExistente.setApellidos(datosNuevos.getApellidos());
        aprendizExistente.setCorreo(datosNuevos.getCorreo());
        aprendizExistente.setTelefono(datosNuevos.getTelefono());
        aprendizExistente.setEstado(datosNuevos.getEstado());
        aprendizExistente.setFichaId(datosNuevos.getFichaId());

        return aprendizRepository.save(aprendizExistente);
    }

    // Eliminar un aprendiz
    public boolean eliminarAprendiz(Long id) {

        if (!aprendizRepository.existsById(id)) {
            return false;
        }

        aprendizRepository.deleteById(id);
        return true;
    }
}
