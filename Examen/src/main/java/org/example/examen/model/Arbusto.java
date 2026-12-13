package org.example.examen.model;

import java.time.LocalDate;

public class Arbusto extends Especimen implements Trasplantable{

    public static String TIPO = "Arbusto";

    private boolean tieneEspinas;
    private boolean cercoVivo;

    public Arbusto(String codigo, String nombreCientifico, int alturaCm, String estacion, LocalDate fecha, boolean nativo, boolean tieneEspinas, boolean cercoVivo) {
        super(codigo, nombreCientifico, alturaCm, estacion, fecha, nativo);
        if(!getCodigo().matches("AB[0-9]{5}")){
            throw new IllegalArgumentException("El codigo de un arbusto debe ser AB y 5 nuemeros");
        }
        this.tieneEspinas = tieneEspinas;
        this.cercoVivo = cercoVivo;
    }

    @Override
    public String getTipo() {
        return TIPO;
    }

    @Override
    public int calcularPrecio() {
        int precio = 5000;
        if(cercoVivo){
            precio +=2000;
        }
        return precio;
    }

    @Override
    public boolean requiereGuantes() {
        return tieneEspinas;
    }

    @Override
    public String precauciones() {
        if (tieneEspinas){
            return "Usar guantes: Tiene espinas";
        }
        return "Sin guantes. Mantener la raiz con tierra";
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
