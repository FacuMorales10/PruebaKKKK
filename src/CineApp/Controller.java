package CineApp;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.event.ActionEvent;
import modelo.Cine;
import modelo.Cliente;
import javafx.scene.control.Alert.AlertType;
import java.io.IOException;
import javafx.stage.Stage;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.fxml.FXMLLoader;


public class Controller { 
    
    @FXML private TextField txtEmail;
    @FXML private PasswordField txtPassword;
    @FXML private Button btnLogin;
    @FXML private Button btnRegister;

    private Cine cineModelo;

    @FXML
    public void initialize() {
        this.cineModelo = SistemaCineUTN.getCineModelo();
    }
    
    // Lógica de Login
    @FXML
    public void handleLogin(ActionEvent event) {
        String email = txtEmail.getText();
        String password = txtPassword.getText();

        if (email.isEmpty() || password.isEmpty()) {
            mostrarAlerta(AlertType.ERROR, "Error", "Debe ingresar email y contraseña.");
            return;
        }

        Cliente clienteAutenticado = cineModelo.iniciarSesion(email, password);
        
        if (clienteAutenticado != null) {
            mostrarAlerta(AlertType.INFORMATION, "Éxito", "¡Bienvenido/a, " + clienteAutenticado.getNombre() + "!");

            try {
                // Navegación (Paso 1: Carga la vista, Paso 2: Cambia el Stage)
                FXMLLoader loader = new FXMLLoader(getClass().getResource("SalaSelection.fxml"));
                Parent salaView = loader.load();
                
                // Opcional: pasar el cliente logueado al siguiente controlador
                SalaController salaController = loader.getController();
                salaController.setClienteLogueado(clienteAutenticado);

                Stage window = (Stage)((Node)event.getSource()).getScene().getWindow();
                window.setTitle("Selección de Sala y Película");
                window.setScene(new Scene(salaView));
                window.show();
                
            } catch (IOException e) {
                e.printStackTrace();
                mostrarAlerta(AlertType.ERROR, "Error", "No se pudo cargar la pantalla de selección.");
            }
            
        } else {
            mostrarAlerta(AlertType.ERROR, "Error de Autenticación", "Email o contraseña incorrectos.");
        }
    }
    
    // Lógica de Registro
    @FXML
    public void handleRegister(ActionEvent event) {
        // Simplificación: pedir nombre en una alerta
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Registro");
        dialog.setHeaderText("Registro de Nuevo Cliente");
        dialog.setContentText("Por favor, ingrese su nombre:");
        
        String nombre = dialog.showAndWait().orElse("");
        
        String email = txtEmail.getText();
        String password = txtPassword.getText();

        if (email.isEmpty() || password.isEmpty() || nombre.isEmpty()) {
            mostrarAlerta(AlertType.ERROR, "Error", "Debe completar todos los campos.");
            return;
        }
        
        Cliente nuevoCliente = new Cliente(nombre, email, password); 
        
        if (cineModelo.registrarCliente(nuevoCliente)) {
            mostrarAlerta(AlertType.INFORMATION, "Registro Exitoso", "¡Usuario registrado!");
            txtEmail.clear();
            txtPassword.clear();
        } else {
            mostrarAlerta(AlertType.ERROR, "Error de Registro", "El email ya se encuentra registrado.");
        }
    }
    
    private void mostrarAlerta(AlertType type, String titulo, String mensaje) {
        Alert alert = new Alert(type);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}