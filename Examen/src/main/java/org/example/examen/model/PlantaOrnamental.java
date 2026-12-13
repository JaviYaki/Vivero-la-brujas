package org.example.examen.model;

import java.time.LocalDate;

public class PlantaOrnamental extends Especimen implements Trasplantable{

    public static final String TIPO = "Planta ornamental";

    private boolean daFlor;
    private boolean aptaInterior;

    public PlantaOrnamental(String codigo, String nombreCientifico, int alturaCm, String estacion, LocalDate fecha, boolean nativo, boolean daFlor, boolean aptaInterior) {
        super(codigo, nombreCientifico, alturaCm, estacion, fecha, nativo);
        if (!getCodigo().matches("[A-Z] {3} [0-9] {3}")) {
            throw new IllegalArgumentException("El código de una planta debe tener 3 letras y 3 números (ej: TLP680)");
        }
        this.daFlor = daFlor;
        this.aptaInterior = aptaInterior;
    }

    @Override
    public String getTipo() {
        return TIPO;
    }

    @Override
    public int calcularPrecio() {
        int precio = 3000;
        if (daFlor) {
            precio += 2500;
        }
        if (getAlturaCm() > 60) {
            precio += 800;
        }
        return precio;
    }

    @Override
    public boolean requiereGuantes() {
        return false;
    }

    @Override
    public String precauciones() {
        if (daFlor) {
            return "Sin guantes. Cuidado con las flores.";
        }
        return "Sin guantes. Manipular con cuidado.";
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
