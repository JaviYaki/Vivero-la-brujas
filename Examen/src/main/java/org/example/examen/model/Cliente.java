package org.example.examen.model;

public class Cliente {

    private String rut;
    private String nombre;
    private String telefono;

    public Cliente(String rut, String nombre, String telefono) {
        setRut(rut);
        setNombre(nombre);
        setTelefono(telefono);
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        if (rut == null || rut.isBlank()) {
            throw new IllegalArgumentException("El rut no puede estar vacío.");
        }
        rut = rut.trim().toUpperCase();
        if (!rut.matches("[0-9]{7,8}-[0-9K]")) {
            throw new IllegalArgumentException("El rut debe tener el formato 12345678-K (sin puntos).");
        }
        this.rut = rut;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del cliente no puede estar vacío");
        }
        if (nombre.trim().length() < 3 || nombre.trim().length() > 60) {
            throw new IllegalArgumentException("El nombre del cliente debe tener entre 3 y 60 caracteres");
        }
        this.nombre = nombre.trim();
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        if (telefono == null || !telefono.trim().matches("9[0-9]{8}")) {
            throw new IllegalArgumentException("El teléfono debe tener 9 dígitos y empezar con 9 (ej: 912345678)");
        }
        this.telefono = telefono.trim();
    }

    @Override
    public String toString() {
        return nombre + " (" + rut + ")";
    }
}
