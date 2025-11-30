package CineApp;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import modelo.Cine;
import modelo.Sala;
import modelo.Cliente; // Importar Cliente
import java.util.List;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.fxml.FXMLLoader;
import java.io.IOException;
import javafx.stage.Stage;

public class SalaController {
    
    @FXML private ListView<Sala> listViewSalas;
    @FXML private Button btnSeleccionar;
    
    private Cine cineModelo;
    private Cliente clienteLogueado; // Necesario para la compra

    @FXML
    public void initialize() {
        this.cineModelo = SistemaCineUTN.getCineModelo();
        
        List<Sala> salas = cineModelo.getSalas();
        listViewSalas.setItems(FXCollections.observableArrayList(salas));
    }
    
    // Inyección de dependencia (Cliente)
    public void setClienteLogueado(Cliente cliente) {
        this.clienteLogueado = cliente;
    }
    
    @FXML
    public void handleSeleccionarSala(ActionEvent event) {
        Sala salaSeleccionada = listViewSalas.getSelectionModel().getSelectedItem();

        if (salaSeleccionada == null) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de Selección", "Debe seleccionar una sala para continuar.");
            return;
        }

        try {
            // 1. Cargar la vista de Butacas y obtener el controlador
            FXMLLoader loader = new FXMLLoader(getClass().getResource("ButacaView.fxml"));
            Parent butacaView = FXMLLoader.load(getClass().getResource("ButacaView.fxml"));
            ButacaController butacaController = loader.getController();

            // 2. Inyectar dependencias cruciales
            butacaController.setSala(salaSeleccionada); 
            butacaController.setClienteLogueado(clienteLogueado); // Pasar el cliente logueado

            // 3. Navegación
            Stage window = (Stage)((Node)event.getSource()).getScene().getWindow();
            window.setTitle("Selección de Asientos - " + salaSeleccionada.getPelicula());
            window.setScene(new Scene(butacaView));
            window.show();

        } catch (IOException e) {
            e.printStackTrace();
            mostrarAlerta(Alert.AlertType.ERROR, "Error de Sistema", "No se pudo cargar la vista de butacas.");
        }
    }

    private void mostrarAlerta(Alert.AlertType type, String titulo, String mensaje) {
        Alert alert = new Alert(type);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}