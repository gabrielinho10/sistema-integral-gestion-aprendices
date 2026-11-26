
package com.sena.sistemaaprendices.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sena.sistemaaprendices.model.Instructor;
import com.sena.sistemaaprendices.repository.InstructorRepository;

@Service
public class InstructorService {

    private final InstructorRepository instructorRepository;

    public InstructorService(InstructorRepository instructorRepository) {
        this.instructorRepository = instructorRepository;
    }

    public List<Instructor> listarInstructores() {
        return instructorRepository.findAll();
    }

    public Instructor buscarInstructor(Long id) {
        return instructorRepository.findById(id).orElse(null);
    }

    public Instructor registrarInstructor(Instructor instructor) {
        return instructorRepository.save(instructor);
    }

    public Instructor actualizarInstructor(Long id, Instructor datosNuevos) {

        Instructor instructorExistente = buscarInstructor(id);

        if (instructorExistente == null) {
            return null;
        }

        instructorExistente.setDocumento(datosNuevos.getDocumento());
        instructorExistente.setNombres(datosNuevos.getNombres());
        instructorExistente.setApellidos(datosNuevos.getApellidos());
        instructorExistente.setCorreo(datosNuevos.getCorreo());
        instructorExistente.setEspecialidad(datosNuevos.getEspecialidad());
        instructorExistente.setEstado(datosNuevos.getEstado());

        return instructorRepository.save(instructorExistente);
    }

    public boolean eliminarInstructor(Long id) {

        if (!instructorRepository.existsById(id)) {
            return false;
        }

        instructorRepository.deleteById(id);
        return true;
    }
}
