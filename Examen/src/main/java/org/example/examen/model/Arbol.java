package org.example.examen.model;

import java.time.LocalDate;

public class Arbol extends Especimen {

    public static final String TIPO = "Arbol";
    public static final String[] COLORES_HOJA = {"Verde","Rojiza","Amarilla","Variegada"};
    public static final String[] TIPOS_RAIZ = {"Pivotante","Fasciculada","Superficial"};

    private boolean daFruto;
    private String colorHoja;
    private String tipoRaiz;

    public Arbol(String codigo, String nombreCientifico, int alturaCm, String estacion, LocalDate fecha, boolean nativo, boolean daFruto, String colorHoja, String tipoRaiz) {
        super(codigo, nombreCientifico, alturaCm, estacion, fecha, nativo);
        if (!getCodigo().matches("AR[0-9]{5}")){
            throw new IllegalArgumentException("El codigo de un arbol debe ser AR y 5 numeros");
        }
        this.daFruto = daFruto;
        setColorHoja(colorHoja);
        setTipoRaiz(tipoRaiz);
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
        if(colorHoja == null){
            throw new IllegalArgumentException("Selecciona el color de hoja");
        }
        this.colorHoja = colorHoja;
    }

    public String getTipoRaiz() {
        return tipoRaiz;
    }

    public void setTipoRaiz(String tipoRaiz) {
        if (tipoRaiz == null){
            throw new IllegalArgumentException("Selecciona el tipo de raiz");
        }
        this.tipoRaiz = tipoRaiz;
    }

    @Override
    public String getTipo() {
        return TIPO;
    }

    @Override
    public int calcularPrecio() {
        int precio = 15000;
        if (daFruto){
            precio +=10000;
        }
        if (getAlturaCm() > 100){
            precio += 20000;
        }
        return precio;
    }

}
