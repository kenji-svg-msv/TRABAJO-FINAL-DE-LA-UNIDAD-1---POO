package pe.edu.upeu.controller;


import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import pe.edu.upeu.model.Predio;
import java.net.URL;
import java.util.ResourceBundle;
public class MainController implements Initializable {

    @FXML private TextField txtClave, txtUbicacion, txtSuperficie, txtPropietario;
    @FXML private ComboBox<String> cbUsoSuelo;
    @FXML private TableView<Predio> tablaPredios;
    @FXML private TableColumn<Predio, String> colClave, colUbicacion, colPropietario;
    @FXML private TableColumn<Predio, Double> colSuperficie;

    private ObservableList<Predio> listaPredios = FXCollections.observableArrayList();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // Configurar el ComboBox
        cbUsoSuelo.setItems(FXCollections.observableArrayList("Habitacional", "Comercial", "Industrial", "Agrícola"));

        // Vincular columnas con el modelo Predio
        colClave.setCellValueFactory(new PropertyValueFactory<>("clave"));
        colUbicacion.setCellValueFactory(new PropertyValueFactory<>("ubicacion"));
        colPropietario.setCellValueFactory(new PropertyValueFactory<>("propietario"));
        colSuperficie.setCellValueFactory(new PropertyValueFactory<>("superficie"));

        // Asignar la lista a la tabla
        tablaPredios.setItems(listaPredios);
    }

    @FXML
    private void guardarPredio() {
        try {
            Predio p = new Predio();
            p.setClave(txtClave.getText());
            p.setUbicacion(txtUbicacion.getText());
            p.setSuperficie(Double.parseDouble(txtSuperficie.getText()));
            p.setUsoSuelo(cbUsoSuelo.getValue());
            p.setPropietario(txtPropietario.getText());

            listaPredios.add(p);
            limpiarFormulario();
        } catch (Exception e) {
            mostrarAlerta("Error", "Verifica que los datos sean correctos (Superficie debe ser número).");
        }
    }

    @FXML
    private void eliminarPredio() {
        Predio seleccionado = tablaPredios.getSelectionModel().getSelectedItem();
        if (seleccionado != null) {
            listaPredios.remove(seleccionado);
        } else {
            mostrarAlerta("Atención", "Selecciona un registro para eliminar.");
        }
    }

    @FXML
    private void cargarDatosParaEditar() {
        Predio seleccionado = tablaPredios.getSelectionModel().getSelectedItem();
        if (seleccionado != null) {
            txtClave.setText(seleccionado.getClave());
            txtUbicacion.setText(seleccionado.getUbicacion());
            txtSuperficie.setText(String.valueOf(seleccionado.getSuperficie()));
            txtPropietario.setText(seleccionado.getPropietario());
            cbUsoSuelo.setValue(seleccionado.getUsoSuelo());

            listaPredios.remove(seleccionado);
        } else {
            mostrarAlerta("Atención", "Selecciona un registro para editar.");
        }
    }

    private void limpiarFormulario() {
        txtClave.clear();
        txtUbicacion.clear();
        txtSuperficie.clear();
        txtPropietario.clear();
        cbUsoSuelo.getSelectionModel().clearSelection();
    }

    private void mostrarAlerta(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}