
package com.sena.sistemaaprendices.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sena.sistemaaprendices.model.Ficha;
import com.sena.sistemaaprendices.service.FichaService;

@RestController
@RequestMapping("/api/fichas")
public class FichaController {

    private final FichaService fichaService;

    public FichaController(FichaService fichaService) {
        this.fichaService = fichaService;
    }

    @GetMapping
    public List<Ficha> listarFichas() {
        return fichaService.listarFichas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Ficha> buscarFicha(@PathVariable Long id) {

        Ficha ficha = fichaService.buscarFicha(id);

        if (ficha == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(ficha);
    }

    @PostMapping
    public ResponseEntity<Ficha> registrarFicha(@RequestBody Ficha ficha) {

        Ficha nueva = fichaService.registrarFicha(ficha);

        return ResponseEntity.status(201).body(nueva);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Ficha> actualizarFicha(
            @PathVariable Long id,
            @RequestBody Ficha datosNuevos) {

        Ficha actualizada = fichaService.actualizarFicha(id, datosNuevos);

        if (actualizada == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(actualizada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarFicha(@PathVariable Long id) {

        boolean eliminada = fichaService.eliminarFicha(id);

        if (!eliminada) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}
