package org.example.examen.model;

import java.time.LocalDate;

public abstract class  Especimen {

    public static final String[] Estaciones = {"Primavera", "Verano","Otoño","Invierno"};

    private final String codigo;
    private String nombreCientifico;
    private int alturaCm;
    private String estacion;
    private LocalDate fecha;
    private boolean nativo;
    private Pedido pedido;


    public Especimen(String codigo, String nombreCientifico, int alturaCm, String estacion, LocalDate fecha, boolean nativo) {
        if (codigo == null || codigo.isBlank()){
            throw new IllegalArgumentException("El codigo no puede estar vacio");
        }
        this.codigo = codigo.trim().toUpperCase();
        setNombreCientifico(nombreCientifico);
        setAlturaCm(alturaCm);
        setEstacion(estacion);
        setFecha(fecha);
        setNativo(nativo);
    }

    public abstract String getTipo();

    public abstract int calcularPrecio();

    public String getTamano(){
        if(alturaCm <= 60){
            return "Normal";
        } else if (alturaCm <= 100) {
            return "Alto";
        }
        return "Grande";
    }

    public boolean estaDisponible(){
        return  pedido == null;
    }
    public boolean estaEntregado(){
        return pedido != null && pedido.estaEntregado();
    }
    public String getEstado(){
        if (pedido == null){
            return "En stock";
        }
        return pedido.getEstado();
    }

    public String getNombreCliente(){
        if (pedido == null){
            return "-";
        }
        return pedido.getCliente().toString();
    }

    public boolean necesitaGuantes(){
        if (this instanceof Trasplantable t){
            return t.requiereGuantes();
        }
        return false;
    }

    public String getManipulacion(){
        if (this instanceof Trasplantable t){
            return t.precauciones();
        }
        return "Arbol no se transplanta. moverlo con cuidado por el tamaño";
    }

    @Override
    public String toString() {
        return codigo + " - " + nombreCientifico + " ($" + calcularPrecio() + ")";
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombreCientifico() {
        return nombreCientifico;
    }

    public void setNombreCientifico(String nombreCientifico) {
        if (nombreCientifico == null || nombreCientifico.isBlank()) {
            throw new IllegalArgumentException("El nombre cientifico no puede estar vacio");
        }
        if (nombreCientifico.trim().length() > 80){
            throw new IllegalArgumentException("El nombre cientifico no puede tener mas de 80 caracteres");
        }
        this.nombreCientifico = nombreCientifico;
    }

    public int getAlturaCm() {
        return alturaCm;
    }

    public void setAlturaCm(int alturaCm) {
        if (alturaCm <1 || alturaCm > 3000){
            throw new IllegalArgumentException("La altura debe estar entre 1 y 3000 cm");
        }
        this.alturaCm = alturaCm;
    }

    public String getEstacion() {
        return estacion;
    }

    public void setEstacion(String estacion) {
        if (estacion == null){
            throw new IllegalArgumentException("Seleccione una estación");
        }
        this.estacion = estacion;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        if (fecha == null){
            throw new IllegalArgumentException("Selecciona la fecha");
        }
        if (fecha.isAfter(LocalDate.now())){
            throw new IllegalArgumentException("La fecha no puede ser posterior a hor");
        }
        this.fecha = fecha;
    }

    public boolean isNativo() {
        return nativo;
    }

    public void setNativo(boolean nativo) {
        this.nativo = nativo;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public  void setPedido(Pedido pedido){
        this.pedido = pedido;
    }
}

//ver bien esta clase. me dio un problema pero ni idea de como lo resolvi xddd. creo que fue un erro al hacer push o commit