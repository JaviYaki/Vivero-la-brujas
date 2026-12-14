package org.example.examen.controller;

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

public class BuscarController {

    private final ViveroRepository repositorio = new ViveroRepository();

    @FXML private TextField txtBusqueda;
    @FXML private TableView<Especimen> tabla;
    @FXML private TableColumn <Especimen, String> colCodigo;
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
    @FXML private TableColumn <Especimen, String> colCliente;
    @FXML private TableColumn <Especimen, String> colEstado;
    @FXML private TableColumn <Especimen, String> colValor;
    @FXML private Label lblMensaje;

    private List<Especimen> todos = new ArrayList<>();

    @FXML
    private void initialize() {
        TablaEspecimenes.configurar(colCodigo, colEspecimen, colNombre, colAltura, colEstacion, colFecha, colNativa,
                colEspina, colCerco, colColor, colRaiz, colFruto, colAmbiente, colFlor);
        colCliente.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getNombreCliente()));
        colEstado.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getEstado()));
        colValor.setCellValueFactory(c -> new SimpleStringProperty("$" + c.getValue().calcularPrecio()));
        tabla.setPlaceholder(new Label("No se encontraron especímenes."));

        //Búsqueda en tiempo real: filtra cada vez que cambia el texto
        txtBusqueda.textProperty().addListener((obs, anterior, actual) -> filtrar());

        onBuscar();
    }

    @FXML
    private void onBuscar() {
        try {
            todos = repositorio.listarEspecimenes();
            lblMensaje.setText("");
        } catch (PersistenciaException e) {
            lblMensaje.getStyleClass().setAll("label", "mensaje-error");
            lblMensaje.setText(e.getMessage());
        }
        filtrar();
    }

    @FXML
    private void onRegresar() {
        HelloApplication.cambiarVista("inicio-view.fxml");
    }

    private void filtrar() {
        tabla.setItems(FXCollections.observableArrayList(repositorio.filtrar(todos, txtBusqueda.getText())));
    }

}
