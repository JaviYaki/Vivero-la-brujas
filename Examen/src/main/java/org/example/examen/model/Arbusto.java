package org.example.examen.model;

import java.time.LocalDate;

public class Arbusto extends Especimen{

    private boolean tieneEspinas;
    private boolean cercoVivo;

    public Arbusto(String codigo, String nombreCientifico, int alturaCm, String estacion, LocalDate fecha, boolean nativo, boolean tieneEspinas, boolean cercoVivo) {
        super(codigo, nombreCientifico, alturaCm, estacion, fecha, nativo);
        this.tieneEspinas = tieneEspinas;
        this.cercoVivo = cercoVivo;
    }

    public boolean isTieneEspinas() {
        return tieneEspinas;
    }

    public void setTieneEspinas(boolean tieneEspinas) {
        this.tieneEspinas = tieneEspinas;
    }

    public boolean isCercoVivo() {
        return cercoVivo;
    }

    public void setCercoVivo(boolean cercoVivo) {
        this.cercoVivo = cercoVivo;
    }
}
