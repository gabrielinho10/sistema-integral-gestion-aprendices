package com.sena.sistemaaprendices.dto;

public class DashboardResumen {

    private long totalAprendices;
    private long aprendicesActivos;
    private long totalInstructores;
    private long totalFichas;
    private long fichasActivas;
    private long totalCompetencias;
    private long totalEvaluaciones;
    private Double promedioGeneral;

    public DashboardResumen(
            long totalAprendices,
            long aprendicesActivos,
            long totalInstructores,
            long totalFichas,
            long fichasActivas,
            long totalCompetencias,
            long totalEvaluaciones,
            Double promedioGeneral) {

        this.totalAprendices = totalAprendices;
        this.aprendicesActivos = aprendicesActivos;
        this.totalInstructores = totalInstructores;
        this.totalFichas = totalFichas;
        this.fichasActivas = fichasActivas;
        this.totalCompetencias = totalCompetencias;
        this.totalEvaluaciones = totalEvaluaciones;
        this.promedioGeneral = promedioGeneral;
    }

    public long getTotalAprendices() {
        return totalAprendices;
    }

    public long getAprendicesActivos() {
        return aprendicesActivos;
    }

    public long getTotalInstructores() {
        return totalInstructores;
    }

    public long getTotalFichas() {
        return totalFichas;
    }

    public long getFichasActivas() {
        return fichasActivas;
    }

    public long getTotalCompetencias() {
        return totalCompetencias;
    }

    public long getTotalEvaluaciones() {
        return totalEvaluaciones;
    }

    public Double getPromedioGeneral() {
        return promedioGeneral;
    }
}
