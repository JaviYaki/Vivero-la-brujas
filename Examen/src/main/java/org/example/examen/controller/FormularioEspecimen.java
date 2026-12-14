package org.example.examen.controller;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.example.examen.model.Arbol;
import org.example.examen.model.Arbusto;
import org.example.examen.model.Especimen;
import org.example.examen.model.PlantaOrnamental;

import java.time.LocalDate;

public abstract class FormularioEspecimen {

    public static final String[] AMBIENTES = {"Interior", "Exterior"};

    // Espécimen (datos comunes)
    @FXML protected ComboBox<String> cbxTipo;
    @FXML protected TextField txtCodigo;
    @FXML protected TextField txtNombreC;
    @FXML protected TextField txtAltura;
    @FXML protected ComboBox<String> cbxEstacion;
    @FXML protected DatePicker dateFecha;
    @FXML protected CheckBox chbNativa;

    //Planta ornamental
    @FXML protected ComboBox<String> cbxAmbiente;
    @FXML protected CheckBox chbFlor;

    //Árbol
    @FXML protected ComboBox<String> cbxColor;
    @FXML protected ComboBox<String> cbxRaiz;
    @FXML protected CheckBox chbFruto;

    //Arbusto
    @FXML protected CheckBox chbEspina;
    @FXML protected CheckBox chbCerco;

    @FXML protected Label lblMensaje;

    protected void prepararFormulario() {
        cbxTipo.setItems(FXCollections.observableArrayList(PlantaOrnamental.TIPO, Arbol.TIPO, Arbusto.TIPO));
        cbxEstacion.setItems(FXCollections.observableArrayList(Especimen.Estaciones));
        cbxAmbiente.setItems(FXCollections.observableArrayList(AMBIENTES));
        cbxColor.setItems(FXCollections.observableArrayList(Arbol.COLORES_HOJA));
        cbxRaiz.setItems(FXCollections.observableArrayList(Arbol.TIPOS_RAIZ));

        //Al elegir el tipo, solo quedan habilitados sus datos propios
        cbxTipo.valueProperty().addListener((obs, anterior, actual) ->actualizarCamposPorTipo());
        limpiarFormulario();
    }

    protected Especimen crearDesdeFormulario() {
        String tipo = cbxTipo.getValue();
        if (tipo == null) {
            throw new IllegalArgumentException("Selecciona el tipo de espécimen.");
        }
        String codigo = txtCodigo.getText();
        String nombre = txtNombreC.getText();
        int altura = leerEntero(txtAltura.getText(), "Altura: debe ser un número entero en cm.");
        String estacion = cbxEstacion.getValue();
        LocalDate fecha = dateFecha.getValue();
        boolean nativa = chbNativa.isSelected();

        if (PlantaOrnamental.TIPO.equals(tipo)) {
            if (cbxAmbiente.getValue() == null) {
                throw new IllegalArgumentException("Selecciona el tipo de ambiente (Interior o exterior).");
            }
            boolean interior = cbxAmbiente.getValue().equals("Interior");
            return new PlantaOrnamental(codigo, nombre, altura, estacion, fecha, nativa, chbFlor.isSelected(), interior);
        } else if (Arbol.TIPO.equals(tipo)) {
            return new Arbol(codigo, nombre, altura, estacion, fecha, nativa,
                    chbFruto.isSelected(), cbxColor.getValue(), cbxRaiz.getValue());
        }
        return new Arbusto(codigo, nombre, altura, estacion, fecha, nativa, chbEspina.isSelected(), chbCerco.isSelected());
    }

    protected void mostrarEnFormulario(Especimen e) {
        limpiarFormulario();
        cbxTipo.setValue(e.getTipo());
        txtCodigo.setText(e.getCodigo());
        txtNombreC.setText(e.getNombreCientifico());
        txtAltura.setText(String.valueOf(e.getAlturaCm()));
        cbxEstacion.setValue(e.getEstacion());
        dateFecha.setValue(e.getFecha());
        chbNativa.setSelected(e.isNativo());

        if (e instanceof PlantaOrnamental planta) {
            chbFlor.setSelected(planta.isDaFlor());
            cbxAmbiente.setValue(planta.isAptaInterior() ? "Interior" : "Exterior");
        } else if (e instanceof Arbol arbol) {
            chbFruto.setSelected(arbol.isDaFruto());
            cbxColor.setValue(arbol.getColorHoja());
            cbxRaiz.setValue(arbol.getTipoRaiz());
        } else if (e instanceof Arbusto arbusto) {
            chbEspina.setSelected(arbusto.isTieneEspinas());
            chbCerco.setSelected(arbusto.isCercoVivo());
        }
    }

    protected void limpiarFormulario() {
        cbxTipo.setValue(null);
        txtCodigo.clear();
        txtNombreC.clear();
        txtAltura.clear();
        cbxEstacion.setValue(null);
        dateFecha.setValue(LocalDate.now());
        chbNativa.setSelected(false);
        cbxAmbiente.setValue(null);
        chbFlor.setSelected(false);
        cbxColor.setValue(null);
        cbxRaiz.setValue(null);
        chbFruto.setSelected(false);
        chbEspina.setSelected(false);
        chbCerco.setSelected(false);
        actualizarCamposPorTipo();
    }

    protected void actualizarCamposPorTipo() {
        boolean esPlanta = PlantaOrnamental.TIPO.equals(cbxTipo.getValue());
        boolean esArbol = Arbol.TIPO.equals(cbxTipo.getValue());
        boolean esArbusto = Arbusto.TIPO.equals(cbxTipo.getValue());
        cbxAmbiente.setDisable(!esPlanta);
        chbFlor.setDisable(!esPlanta);
        cbxColor.setDisable(!esArbol);
        cbxRaiz.setDisable(!esArbol);
        chbFruto.setDisable(!esArbol);
        chbEspina.setDisable(!esArbusto);
        chbCerco.setDisable(!esArbusto);
    }

    protected int leerEntero(String texto, String mensajeError) {
        try {
            return Integer.parseInt(texto.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(mensajeError);
        }
    }

    protected void mostrarExito(String mensaje) {
        lblMensaje.getStyleClass().setAll("label", "mensaje-exito");
        lblMensaje.setText(mensaje);
    }

    protected void mostrarError(String mensaje) {
        lblMensaje.getStyleClass().setAll("label", "mensaje-error");
        lblMensaje.setText(mensaje);
    }
}
