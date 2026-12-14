package org.example.examen.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.example.examen.HelloApplication;
import org.example.examen.dao.PersistenciaException;
import org.example.examen.model.*;
import org.example.examen.repository.ViveroRepository;

public class VenderController {

    private final ViveroRepository repositorio = new ViveroRepository();

    @FXML private TextField txtRut;
    @FXML private TextField txtNombre;
    @FXML private TextField txtTelefono;

    @FXML private ComboBox<Especimen> cbxPlanta;
    @FXML private ComboBox<Especimen> cbxArbol;
    @FXML private ComboBox<Especimen> cbxArbusto;

    @FXML private TableView<Especimen> tabla;
    @FXML private TableColumn<Especimen, String> colCodigo;
    @FXML private TableColumn<Especimen, String> colEspecimen;
    @FXML private TableColumn<Especimen, String> colNombre;
    @FXML private TableColumn<Especimen, String> colAltura;
    @FXML private TableColumn<Especimen, String> colEstacion;
    @FXML private TableColumn<Especimen, String> colFecha;
    @FXML private TableColumn<Especimen, String> colNativa;
    @FXML private TableColumn<Especimen, String> colEspina;
    @FXML private TableColumn<Especimen, String> colCerco;
    @FXML private TableColumn<Especimen, String> colColor;
    @FXML private TableColumn<Especimen, String> colRaiz;
    @FXML private TableColumn<Especimen, String> colFruto;
    @FXML private TableColumn<Especimen, String> colAmbiente;
    @FXML private TableColumn<Especimen, String> colFlor;
    @FXML private TableColumn<Especimen, String> colValor;

    @FXML private Label lblTotal;
    @FXML private Label lblMensaje;

    @FXML
    private void initialize() {
        TablaEspecimenes.configurar(colCodigo, colEspecimen, colNombre, colAltura, colEstacion, colFecha, colNativa,
                colEspina, colCerco, colColor, colRaiz, colFruto, colAmbiente, colFlor);
        colValor.setCellValueFactory(c -> new SimpleStringProperty("$" + c.getValue().calcularPrecio()));
        tabla.setPlaceholder(new Label("Agrega especímenes a la venta."));
        cargarEspecies();
        actualizarTotal();
    }

    @FXML
    private void onRegistrarCliente() {
        try {
            Cliente existente = repositorio.buscarCliente(txtRut.getText());
            if (existente != null) {
                txtNombre.setText(existente.getNombre());
                txtTelefono.setText(existente.getTelefono());
                mostrarExito("Cliente ya registrado: " + existente.getNombre() + ".");
                return;
            }
            Cliente nuevo = repositorio.obtenerORegistrarCliente(
                    new Cliente(txtRut.getText(), txtNombre.getText(), txtTelefono.getText()));
            mostrarExito("Cliente " + nuevo.getNombre() + " registrado.");
        } catch (IllegalArgumentException | PersistenciaException e) {
            mostrarError(e.getMessage());
        }
    }

    @FXML
    private void onBuscarCliente() {
        try {
            Cliente existente = repositorio.buscarCliente(txtRut.getText());
            if (existente == null) {
                mostrarAviso("Cliente nuevo: completa nombre y teléfono y presiona Registrar.");
            } else {
                txtNombre.setText(existente.getNombre());
                txtTelefono.setText(existente.getTelefono());
                mostrarExito("Cliente encontrado: " + existente.getNombre() + ".");
            }
        } catch (PersistenciaException e) {
            mostrarError(e.getMessage());
        }
    }

    @FXML
    private void onAgregar() {
        int agregados = 0;
        agregados += agregarDesde(cbxPlanta);
        agregados += agregarDesde(cbxArbol);
        agregados += agregarDesde(cbxArbusto);
        if (agregados == 0) {
            mostrarError("Elige una planta, un árbol o un arbusto para agregar.");
            return;
        }
        actualizarTotal();
        avisarEspinas();
    }

    @FXML
    private void onQuitar() {
        Especimen seleccionado = tabla.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarError("Selecciona un espécimen de la tabla para quitarlo.");
            return;
        }
        tabla.getItems().remove(seleccionado);
        if (seleccionado instanceof PlantaOrnamental) {
            cbxPlanta.getItems().add(seleccionado);
        } else if (seleccionado instanceof Arbol) {
            cbxArbol.getItems().add(seleccionado);
        } else {
            cbxArbusto.getItems().add(seleccionado);
        }
        actualizarTotal();
    }

    @FXML
    private void onConfirmar() {
        try {
            // Si el RUT ya está registrado se usa ese cliente; si no, se registra ahora (RF1)
            Cliente cliente = new Cliente(txtRut.getText(), txtNombre.getText(), txtTelefono.getText());
            Pedido pedido = repositorio.registrarPedido(cliente, tabla.getItems());
            cliente = pedido.getCliente();

            tabla.getItems().clear();
            txtRut.clear();
            txtNombre.clear();
            txtTelefono.clear();
            cargarEspecies();
            actualizarTotal();
            mostrarExito("Pedido #" + pedido.getId() + " registrado para " + cliente.getNombre()
                    + " por $" + pedido.calcularTotal() + ". Estado: " + pedido.getEstado() + "."
                    + (pedido.necesitaGuantes() ? " " + pedido.getPrecaucion() + "." : ""));
        } catch (IllegalArgumentException | PersistenciaException e) {
            mostrarError(e.getMessage());
        }
    }

    @FXML
    private void onRegresar() {
        HelloApplication.cambiarVista("inicio-view.fxml");
    }

    private void cargarEspecies() {
        cbxPlanta.getItems().clear();
        cbxArbol.getItems().clear();
        cbxArbusto.getItems().clear();
        try {
            for (Especimen e : repositorio.listarDisponibles()) {
                if (e instanceof PlantaOrnamental) {
                    cbxPlanta.getItems().add(e);
                } else if (e instanceof Arbol) {
                    cbxArbol.getItems().add(e);
                } else if (e instanceof Arbusto) {
                    cbxArbusto.getItems().add(e);
                }
            }
        } catch (PersistenciaException e) {
            mostrarError(e.getMessage());
        }
    }

    private int agregarDesde(ComboBox<Especimen> combo) {
        Especimen elegido = combo.getValue();
        if (elegido == null) {
            return 0;
        }
        tabla.getItems().add(elegido);
        combo.getItems().remove(elegido);
        combo.setValue(null);
        return 1;
    }

    private void avisarEspinas() {
        String codigos = "";
        for (Especimen e : tabla.getItems()) {
            if (e.necesitaGuantes()) {
                if (!codigos.isEmpty()) {
                    codigos += ", ";
                }
                codigos += e.getCodigo();
            }
        }
        if (codigos.isEmpty()) {
            lblMensaje.setText("");
        } else {
            mostrarAviso("Atención: " + codigos + " tiene(n) espinas. Usar guantes al prepararlo(s).");
        }
    }

    private void actualizarTotal() {
        int total = 0;
        for (Especimen e : tabla.getItems()) {
            total += e.calcularPrecio();
        }
        lblTotal.setText("Total: $" + total + " (" + tabla.getItems().size() + " especímenes)");
    }

    private void mostrarExito(String mensaje) {
        lblMensaje.getStyleClass().setAll("label", "mensaje-exito");
        lblMensaje.setText(mensaje);
    }

    private void mostrarAviso(String mensaje) {
        lblMensaje.getStyleClass().setAll("label", "mensaje-aviso");
        lblMensaje.setText(mensaje);
    }

    private void mostrarError(String mensaje) {
        lblMensaje.getStyleClass().setAll("label", "mensaje-error");
        lblMensaje.setText(mensaje);
    }

}
