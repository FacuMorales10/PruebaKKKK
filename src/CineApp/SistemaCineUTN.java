package CineApp;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import modelo.Cine;
import persistencia.PersistenciaDatos;

public class SistemaCineUTN extends Application {
    
    // Referencia estática al Modelo
    private static Cine cineModelo; 

    // Carga el modelo antes de iniciar la UI
    @Override
    public void init() throws Exception {
        super.init();
        cineModelo = PersistenciaDatos.cargarCine();
        System.out.println("Modelo de Cine cargado/inicializado en init().");
    }

    // Lanza la interfaz gráfica
    @Override
    public void start(Stage primaryStage) throws Exception {
        // Carga la primera vista: Login/Registro
        Parent root = FXMLLoader.load(getClass().getResource("CineApp.fxml")); 
        
        primaryStage.setTitle("Sistema de Venta de Entradas");
        primaryStage.setScene(new Scene(root));
        primaryStage.show();
    }

    // Guarda el estado al cerrar la aplicación
    @Override
    public void stop() throws Exception {
        super.stop();
        PersistenciaDatos.guardarCine(cineModelo);
        System.out.println("Estado del cine guardado en stop().");
    }
    
    // Método de acceso al Modelo para los controladores
    public static Cine getCineModelo() {
        return cineModelo;
    }

    public static void main(String[] args) {
        launch(args);
    }
}