
package com.sena.sistemaaprendices.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sena.sistemaaprendices.dto.DashboardResumen;
import com.sena.sistemaaprendices.service.DashboardService;

import org.springframework.web.bind.annotation.CrossOrigin;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final DashboardService dashboardService;

    // Constructor
    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    // Consultar las estadísticas del Dashboard
    @GetMapping("/resumen")
    public DashboardResumen obtenerResumen() {

        return dashboardService.obtenerResumen();
    }
}
