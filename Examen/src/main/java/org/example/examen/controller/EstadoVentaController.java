package org.example.examen.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import org.example.examen.HelloApplication;
import org.example.examen.dao.PersistenciaException;
import org.example.examen.model.Especimen;
import org.example.examen.model.Pedido;
import org.example.examen.repository.ViveroRepository;

import java.util.Optional;

public class EstadoVentaController {

    private final ViveroRepository repositorio = new ViveroRepository();

    @FXML
    private TableView<Pedido> tabla;
    @FXML
    private TableColumn<Pedido, String> colNumero;
    @FXML
    private TableColumn<Pedido, String> colFecha;
    @FXML
    private TableColumn<Pedido, String> colCliente;
    @FXML
    private TableColumn<Pedido, String> colEspecimenes;
    @FXML
    private TableColumn<Pedido, String> colTotal;
    @FXML
    private TableColumn<Pedido, String> colEstado;
    @FXML
    private TableColumn<Pedido, String> colPrecaucion;
    @FXML
    private Label lblSiguiente;
    @FXML
    private Label lblMensaje;

    @FXML
    private void initialize() {
        colNumero.setCellValueFactory(c -> new SimpleStringProperty(String.valueOf(c.getValue().getId())));
        colFecha.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getFecha().toString()));
        colCliente.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCliente().toString()));
        colEspecimenes.setCellValueFactory(c -> new SimpleStringProperty(listarCodigos(c.getValue())));
        colTotal.setCellValueFactory(c -> new SimpleStringProperty("$" + c.getValue().calcularTotal()));
        colEstado.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getEstado()));
        colPrecaucion.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getPrecaucion()));
        tabla.setPlaceholder(new Label("No hay pedidos registrados."));
        tabla.getSelectionModel().selectedItemProperty().addListener((obs, anterior, actual) -> mostrarSiguiente(actual));
        cargarTabla();
    }

    @FXML
    private void onAvanzarEstado() {
        Pedido seleccionado = tabla.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarError("Selecciona un pedido de la tabla");
            return;
        }
        if (seleccionado.estaEntregado()) {
            mostrarError("El pedido #" + seleccionado.getId() + " ya fue entregado y no se puede cambiar");
            return;
        }
        String siguiente = seleccionado.getSiguienteEstado();
        String texto = "¿Avanzar el pedido #" + seleccionado.getId() + " de \"" + seleccionado.getEstado()
                + "\" a \"" + siguiente + "\"? No se puede volver atrás";
        if (Pedido.ENTREGADO.equals(siguiente) && seleccionado.necesitaGuantes()) {
            texto += "\n\nAtención: " + seleccionado.getPrecaucion() + ".";
        }
        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Avanzar estado");
        confirmacion.setHeaderText(null);
        confirmacion.setContentText(texto);
        Optional<ButtonType> respuesta = confirmacion.showAndWait();
        if (respuesta.isEmpty() || respuesta.get() != ButtonType.OK) {
            return;
        }
        try {
            repositorio.avanzarEstado(seleccionado);
            int id = seleccionado.getId();
            cargarTabla();
            mostrarExito("Pedido #" + id + " ahora está en: " + siguiente + ".");
        } catch (IllegalArgumentException | PersistenciaException e) {
            cargarTabla();
            mostrarError(e.getMessage());
        }
    }

    @FXML
    private void onRegresar() {
        HelloApplication.cambiarVista("inicio-view.fxml");
    }

    private void cargarTabla() {
        try {
            tabla.setItems(FXCollections.observableArrayList(repositorio.listarPedidos()));
            mostrarSiguiente(null);
        } catch (PersistenciaException e) {
            tabla.getItems().clear();
            mostrarError(e.getMessage());
        }
    }

    private void mostrarSiguiente(Pedido pedido) {
        if (pedido == null) {
            lblSiguiente.setText("Selecciona un pedido.");
        } else if (pedido.estaEntregado()) {
            lblSiguiente.setText("Pedido entregado: ya no se puede cambiar.");
        } else {
            lblSiguiente.setText(pedido.getEstado() + "  →  " + pedido.getSiguienteEstado());
        }
    }

    private String listarCodigos(Pedido pedido) {
        String texto = "";
        for (Especimen e : pedido.getEspecimenes()) {
            if (!texto.isEmpty()) {
                texto += ", ";
            }
            texto += e.getCodigo();
        }
        return texto;
    }

    private void mostrarExito(String mensaje) {
        lblMensaje.getStyleClass().setAll("label", "mensaje-exito");
        lblMensaje.setText(mensaje);
    }

    private void mostrarError(String mensaje) {
        lblMensaje.getStyleClass().setAll("label", "mensaje-error");
        lblMensaje.setText(mensaje);
    }
}