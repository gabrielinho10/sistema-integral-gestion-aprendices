
package com.sena.sistemaaprendices.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sena.sistemaaprendices.model.Aprendiz;
import com.sena.sistemaaprendices.service.AprendizService;

@RestController
@RequestMapping("/api/aprendices")
public class AprendizController {

    private final AprendizService aprendizService;

    // Constructor
    public AprendizController(AprendizService aprendizService) {
        this.aprendizService = aprendizService;
    }

    // 1. Consultar todos los aprendices
    @GetMapping
    public List<Aprendiz> listarAprendices() {
        return aprendizService.listarAprendices();
    }

    // 2. Consultar un aprendiz por ID
    @GetMapping("/{id}")
    public ResponseEntity<Aprendiz> buscarAprendiz(@PathVariable Long id) {

        Aprendiz aprendiz = aprendizService.buscarAprendiz(id);

        if (aprendiz == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(aprendiz);
    }

    // 3. Registrar un aprendiz
    @PostMapping
    public ResponseEntity<Aprendiz> registrarAprendiz(
            @RequestBody Aprendiz aprendiz) {

        Aprendiz nuevoAprendiz =
                aprendizService.registrarAprendiz(aprendiz);

        return ResponseEntity.status(201).body(nuevoAprendiz);
    }

    // 4. Actualizar un aprendiz
    @PutMapping("/{id}")
    public ResponseEntity<Aprendiz> actualizarAprendiz(
            @PathVariable Long id,
            @RequestBody Aprendiz datosNuevos) {

        Aprendiz aprendizActualizado =
                aprendizService.actualizarAprendiz(id, datosNuevos);

        if (aprendizActualizado == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(aprendizActualizado);
    }

    // 5. Eliminar un aprendiz
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarAprendiz(@PathVariable Long id) {

        boolean eliminado = aprendizService.eliminarAprendiz(id);

        if (!eliminado) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}
