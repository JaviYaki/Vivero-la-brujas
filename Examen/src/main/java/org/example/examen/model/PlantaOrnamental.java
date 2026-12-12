package org.example.examen.model;

import java.time.LocalDate;

public class PlantaOrnamental extends Especimen{

    private boolean daFlor;
    private boolean aptaInterior;

    public PlantaOrnamental(String codigo, String nombreCientifico, int alturaCm, String estacion, LocalDate fecha, boolean nativo, boolean daFlor, boolean aptaInterior) {
        super(codigo, nombreCientifico, alturaCm, estacion, fecha, nativo);
        this.daFlor = daFlor;
        this.aptaInterior = aptaInterior;
    }

    public boolean isDaFlor() {
        return daFlor;
    }

    public void setDaFlor(boolean daFlor) {
        this.daFlor = daFlor;
    }

    public boolean isAptaInterior() {
        return aptaInterior;
    }

    public void setAptaInterior(boolean aptaInterior) {
        this.aptaInterior = aptaInterior;
    }


}
