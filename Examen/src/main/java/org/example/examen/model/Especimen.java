package org.example.examen.model;

import java.time.LocalDate;

public abstract class Especimen {

    private final String codigo;
    private String nombreCientifico;
    private int alturaCm;
    private String estacion;
    private LocalDate fecha;
    private boolean nativo;

    public Especimen(String codigo, String nombreCientifico, int alturaCm, String estacion, LocalDate fecha, boolean nativo) {
        this.codigo = codigo;
        this.nombreCientifico = nombreCientifico;
        this.alturaCm = alturaCm;
        this.estacion = estacion;
        this.fecha = fecha;
        this.nativo = nativo;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombreCientifico() {
        return nombreCientifico;
    }

    public void setNombreCientifico(String nombreCientifico) {
        this.nombreCientifico = nombreCientifico;
    }

    public int getAlturaCm() {
        return alturaCm;
    }

    public void setAlturaCm(int alturaCm) {
        this.alturaCm = alturaCm;
    }

    public String getEstacion() {
        return estacion;
    }

    public void setEstacion(String estacion) {
        this.estacion = estacion;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public boolean isNativo() {
        return nativo;
    }

    public void setNativo(boolean nativo) {
        this.nativo = nativo;
    }
}
