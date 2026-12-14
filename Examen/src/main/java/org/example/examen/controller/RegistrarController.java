package org.example.examen.controller;

import javafx.fxml.FXML;
import org.example.examen.HelloApplication;
import org.example.examen.dao.PersistenciaException;
import org.example.examen.model.Especimen;
import org.example.examen.repository.ViveroRepository;

public class RegistrarController extends FormularioEspecimen {

    private final ViveroRepository repositorio = new ViveroRepository();

    @FXML
    private void onGuardar() {
        Especimen especimen;
        try {
            especimen = crearDesdeFormulario();
        } catch (IllegalArgumentException e) {
            mostrarError(e.getMessage());
            return;
        }

        try {
            repositorio.registrarEspecimen(especimen);
            limpiarFormulario();
            mostrarExito(especimen.getTipo() + " " + especimen.getCodigo() + " registrado. valor: $"
                + especimen.calcularPrecio() + ", " + especimen.getManipulacion());

        }catch (IllegalArgumentException | PersistenciaException e) {
            mostrarError(e.getMessage());
        }
    }

    @FXML
    private void onRegresar() { HelloApplication.cambiarVista("inicio-view.fxml");}

    @FXML
    private void initialize() {
        prepararFormulario();
    }


}
