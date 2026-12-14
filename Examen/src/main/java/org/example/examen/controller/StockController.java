package org.example.examen.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.example.examen.HelloApplication;
import org.example.examen.dao.PersistenciaException;
import org.example.examen.model.Especimen;
import org.example.examen.repository.ViveroRepository;

import java.util.Optional;

public class StockController extends FormularioEspecimen{

    private final ViveroRepository repositorio = new ViveroRepository();

    @FXML private TableView<Especimen> tabla;
    @FXML private TableColumn<Especimen, String> colCodigo;
    @FXML private TableColumn <Especimen, String> colEspecimen;
    @FXML private TableColumn <Especimen, String> colNombre;
    @FXML private TableColumn <Especimen, String> colAltura;
    @FXML private TableColumn <Especimen, String> colEstacion;
    @FXML private TableColumn <Especimen, String> colFecha;
    @FXML private TableColumn <Especimen, String> colNativa;
    @FXML private TableColumn <Especimen, String> colEspina;
    @FXML private TableColumn <Especimen, String> colCerco;
    @FXML private TableColumn <Especimen, String> colColor;
    @FXML private TableColumn <Especimen, String> colRaiz;
    @FXML private TableColumn <Especimen, String> colFruto;
    @FXML private TableColumn <Especimen, String> colAmbiente;
    @FXML private TableColumn <Especimen, String> colFlor;
    @FXML private TableColumn <Especimen, String> colEstado;

    @FXML
    private void initialize() {
        prepararFormulario();
        TablaEspecimenes.configurar(colCodigo, colEspecimen, colNombre, colAltura, colEstacion, colFecha, colNativa,
                colEspina, colCerco, colColor, colRaiz, colFruto, colAmbiente, colFlor);
        colEstado.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getEstado()));
        tabla.setPlaceholder(new Label("No hay especimenes registrados."));

        //Al seleccionar una fila, sus datos pasan al formulario
        tabla.getSelectionModel().selectedItemProperty().addListener((obs, anterior, actual) -> {
            if (actual !=null) {
                mostrarEnFormulario(actual);
                cbxTipo.setDisable(true); // el tipo no se cambia
                txtCodigo.setDisable(true); // el codigo no se puede modificar
                actualizarCamposPorTipo();
                if (actual.estaEntregado()) {
                    mostrarError(actual.getCodigo() + " ya fue entregado: no se puede editar ni eliminar.");
                } else {
                    lblMensaje.setText("");
                }
            }
        });
        bloquearFormulario();
        cargarTabla();
    }

    @FXML
    private void onGuardar() {
        if (tabla.getSelectionModel().getSelectedItem() == null) {
            mostrarError("Selecciona un espécimen de la tabla para modificarlo.");
            return;
        }
        try {
            Especimen modificado = crearDesdeFormulario();
            repositorio.modificarEspecimen(modificado);
            cargarTabla();
            mostrarExito("Espécimen " + modificado.getCodigo() + "modificado. " + modificado.getManipulacion());
        } catch (IllegalArgumentException | PersistenciaException e) {
            mostrarError(e.getMessage());
        }
    }

    @FXML
    private void onEliminar() {
        Especimen seleccionado = tabla.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarError("Selecciona un espécimen de la tabla para eliminarlo.");
            return;
        }
        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Eliminar espécimen");
        confirmacion.setHeaderText(null);
        confirmacion.setContentText("¿Seguro que deseas eliminar " + seleccionado.getCodigo() + " ("
            + seleccionado.getNombreCientifico() + ")?");
        Optional<ButtonType> respuesta = confirmacion.showAndWait();
        if (respuesta.isEmpty() || respuesta.get() != ButtonType.OK) {
            return;
        }
        try {
            repositorio.eliminarEspecimen(seleccionado.getCodigo());
            cargarTabla();
            mostrarExito("Espécimen " + seleccionado.getCodigo() + " eliminado.");
        } catch (IllegalArgumentException | PersistenciaException e) {
            mostrarError(e.getMessage());
        }
    }

    @FXML
    private void onActualizar() {
        cargarTabla();
        mostrarExito("Stock actualizado.");
    }

    @FXML
    private void onRegresar() {
        HelloApplication.cambiarVista("inicio-view.fxml");
    }

    private void cargarTabla() {
        try {
            tabla.setItems(FXCollections.observableArrayList(repositorio.listarEspecimenes()));
        } catch (PersistenciaException e) {
            tabla.getItems().clear();
            mostrarError(e.getMessage());
        }
        limpiarFormulario();
        bloquearFormulario();
    }

    private void bloquearFormulario() {
        cbxTipo.setDisable(true);
        txtCodigo.setDisable(true);
    }
}
