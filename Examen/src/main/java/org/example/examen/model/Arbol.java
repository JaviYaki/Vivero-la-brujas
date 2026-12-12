package org.example.examen.model;

import java.time.LocalDate;

public class Arbol extends Especimen {

    private boolean daFruto;
    private String colorHoja;
    private String tipoRaiz;

    public Arbol(String codigo, String nombreCientifico, int alturaCm, String estacion, LocalDate fecha, boolean nativo, boolean daFruto, String colorHoja, String tipoRaiz) {
        super(codigo, nombreCientifico, alturaCm, estacion, fecha, nativo);
        this.daFruto = daFruto;
        this.colorHoja = colorHoja;
        this.tipoRaiz = tipoRaiz;
    }

    public boolean isDaFruto() {
        return daFruto;
    }

    public void setDaFruto(boolean daFruto) {
        this.daFruto = daFruto;
    }

    public String getColorHoja() {
        return colorHoja;
    }

    public void setColorHoja(String colorHoja) {
        this.colorHoja = colorHoja;
    }

    public String getTipoRaiz() {
        return tipoRaiz;
    }

    public void setTipoRaiz(String tipoRaiz) {
        this.tipoRaiz = tipoRaiz;
    }
}
