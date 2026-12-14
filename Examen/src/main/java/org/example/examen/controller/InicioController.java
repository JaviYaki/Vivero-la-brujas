package org.example.examen.controller;

import javafx.application.Platform;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import org.example.examen.HelloApplication;
import org.example.examen.dao.PersistenciaException;
import org.example.examen.model.Especimen;
import org.example.examen.repository.ViveroRepository;

import java.util.ArrayList;
import java.util.List;

public class InicioController {

    private final ViveroRepository repositorio = new ViveroRepository();

    @FXML
    private TextField txtBusqueda;
    @FXML private TableView<Especimen> tabla;
    @FXML private TableColumn<Especimen, String> colCodigo;
    @FXML private TableColumn<Especimen, String> colTipo;
    @FXML private TableColumn<Especimen, String> colNombre;
    @FXML private TableColumn<Especimen, String> colCliente;
    @FXML private TableColumn<Especimen, String> colEstado;
    @FXML private TableColumn<Especimen, String> colValor;
    @FXML private Label lblMensaje;

    private List<Especimen> todos = new ArrayList<>();

    @FXML

    private void initialize() {
        colCodigo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCodigo()));
        colTipo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTipo()));
        colNombre.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getNombreCientifico()));
        colCliente.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getNombreCliente()));
        colEstado.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getEstado()));
        colValor.setCellValueFactory(c -> new SimpleStringProperty("$" + c.getValue().calcularPrecio()));
        tabla.setPlaceholder(new Label("No hay especímenes registrados."));

        txtBusqueda.textProperty().addListener((obs,anterior, actual ) -> filtrar());

        try {
            todos = repositorio.listarEspecimenes();
        }catch (PersistenciaException e) {
            lblMensaje.getStyleClass().setAll("label","mensaje-error");
            lblMensaje.setText(e.getMessage());
        }
        filtrar();
    }

    private void filtrar() {
        tabla.setItems(FXCollections.observableArrayList(repositorio.filtrar(todos, txtBusqueda.getText())));
    }

    @FXML
    private void onRegistrar() {
        HelloApplication.cambiarVista("registrar-view.fxml");
    }

    @FXML
    private void onVender() {
        HelloApplication.cambiarVista("vender-view.fxml");
    }

    @FXML
    private void onStock() {
        HelloApplication.cambiarVista("stock-view.fxml");
    }

    @FXML
    private void onEstadoVenta() {
        HelloApplication.cambiarVista("estadoventa-view.fxml");
    }

    @FXML
    private void onBuscar() {
        HelloApplication.cambiarVista("buscar-view.fxml");
    }

    @FXML
    private void onSalir() {
        Platform.exit();
    }

}
