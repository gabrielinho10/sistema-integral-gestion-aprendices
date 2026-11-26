package com.sena.sistemaaprendices.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InicioController {

    @GetMapping("/inicio")
    public String inicio() {

        return "Bienvenidos al Sistema Integral de Gestion de Aprendices";

    }

}