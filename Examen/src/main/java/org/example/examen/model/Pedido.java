package org.example.examen.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Pedido {

    public static final String RECIBIDO = "Recibido";
    public static final String BUSCANDO = "Buscando espécimen";
    public static final String PREPARANDO = "Preparando espécimen";
    public static final String LISTO = "Listo";
    public static final String ENTREGADO = "Entregado";

    public static final String[] ESTADOS = {RECIBIDO, BUSCANDO, PREPARANDO, LISTO, ENTREGADO};

    private int id;
    private Cliente cliente;
    private LocalDate fecha;
    private String estado;
    private List<Especimen> especimenes = new ArrayList<>();

    public Pedido(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("El pedido debe tener un cliente.");
        }
        this.cliente = cliente;
        this.fecha = LocalDate.now();
        this.estado = RECIBIDO;
    }

    public int calcularTotal() {
        int total = 0;
        for (Especimen e : especimenes) {
            total += e.calcularPrecio();
        }
        return total;
    }

    public boolean estaEntregado() {
        return estado.equals(ENTREGADO);
    }

    public String getSiguienteEstado() {
        for (int i = 0; i < ESTADOS.length - 1; i++) {
            if (ESTADOS[i].equals(estado)) {
                return ESTADOS[i + 1];
            }
        }
        return null;
    }

    public void avanzarEstado() {
        if (estaEntregado()) {
            throw new IllegalArgumentException("El pedido #" + id + "ya fue entregado (último estado) y no se puede cambiar");
        }
        this.estado = getSiguienteEstado();
    }

    public void agregarEspecimen(Especimen especimen) {
        especimenes.add(especimen);
    }

    public int getId() {
        return id;
    }

    public void setId (int id) {
        this.id = id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        boolean valido = false;
        for (String e : ESTADOS) {
            if (e.equals(estado)) {
                valido = true;
            }
        }
        if (!valido) {
            throw new IllegalArgumentException("Estado de pedido desconocido: " + estado);
        }
        this.estado = estado;
    }

    public boolean necesitaGuantes() {
        for (Especimen e : especimenes) {
            if (e.necesitaGuantes()) {
                return true;
            }
        }
        return false;
    }

    public String getPrecaucion() {
        String codigos = "";
        for (Especimen e : especimenes) {
            if (e.necesitaGuantes()) {
                if (!codigos.isEmpty()) {
                    codigos += ", ";
                }
                codigos += e.getCodigo();
            }
        }
        if (codigos.isEmpty()) {
            return "-";
        }
        return "Usar guantes con: " + codigos;
    }

    public List<Especimen> getEspecimenes() {
        return especimenes;
    }
}
