
package com.sena.sistemaaprendices.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sena.sistemaaprendices.model.Instructor;
import com.sena.sistemaaprendices.service.InstructorService;

@RestController
@RequestMapping("/api/instructores")
public class InstructorController {

    private final InstructorService instructorService;

    public InstructorController(InstructorService instructorService) {
        this.instructorService = instructorService;
    }

    @GetMapping
    public List<Instructor> listarInstructores() {
        return instructorService.listarInstructores();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Instructor> buscarInstructor(@PathVariable Long id) {

        Instructor instructor = instructorService.buscarInstructor(id);

        if (instructor == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(instructor);
    }

    @PostMapping
    public ResponseEntity<Instructor> registrarInstructor(
            @RequestBody Instructor instructor) {

        Instructor nuevo = instructorService.registrarInstructor(instructor);

        return ResponseEntity.status(201).body(nuevo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Instructor> actualizarInstructor(
            @PathVariable Long id,
            @RequestBody Instructor datosNuevos) {

        Instructor actualizado =
                instructorService.actualizarInstructor(id, datosNuevos);

        if (actualizado == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(actualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarInstructor(@PathVariable Long id) {

        boolean eliminado = instructorService.eliminarInstructor(id);

        if (!eliminado) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}
