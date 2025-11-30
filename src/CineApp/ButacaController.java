package CineApp;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.shape.Rectangle;
import javafx.scene.paint.Color;
import javafx.event.ActionEvent;
import modelo.*;
import java.util.ArrayList;
import java.util.List;

public class ButacaController {
    
    // **CAMPOS FXML VERIFICADOS**
    @FXML private GridPane gridButacas;
    @FXML private Label lblPeliculaTitulo;
    @FXML private Label lblAsientosSeleccionados;
    // Asegúrate de que los IDs del FXML coincidan exactamente con estos nombres.

    private Sala salaActual;
    private Cine cineModelo;
    private Cliente clienteLogueado;
    private List<Butaca> butacasSeleccionadas = new ArrayList<>(); 

    @FXML
    public void initialize() {
        this.cineModelo = SistemaCineUTN.getCineModelo();
    }
    
    // Método de inyección de dependencia (1)
    public void setSala(Sala sala) {
        this.salaActual = sala;
        if (lblPeliculaTitulo != null) {
            lblPeliculaTitulo.setText(sala.getPelicula());
        }
        dibujarButacas(); 
    }
    
    // Método de inyección de dependencia (2)
    public void setClienteLogueado(Cliente cliente) { 
        this.clienteLogueado = cliente;
    }

    // LÓGICA DE DIBUJO DINÁMICO
    private void dibujarButacas() {
        if (salaActual == null || gridButacas == null) return; 

        gridButacas.getChildren().clear();
        Butaca[][] matriz = salaActual.getButacas();
        
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[0].length; j++) {
                final Butaca butaca = matriz[i][j];
                Rectangle rect = new Rectangle(30, 25);
                rect.setStroke(Color.BLACK);
                actualizarColorButaca(butaca, rect);
                
                rect.setOnMouseClicked(e -> {
                    if (butaca.getEstado() == EstadoButaca.LIBRE) {
                        seleccionarButaca(butaca, rect);
                    } else {
                        mostrarAlerta(Alert.AlertType.WARNING, "Asiento Ocupado", "Asiento vendido.");
                    }
                });
                
                gridButacas.add(rect, j, i);
                if (j == 0) {
                     gridButacas.add(new Label("Fila " + butaca.getFila()), 0, i);
                }
            }
        }
    }
    
    private void seleccionarButaca(Butaca butaca, Rectangle rect) {
        if (butacasSeleccionadas.contains(butaca)) {
            butacasSeleccionadas.remove(butaca);
            rect.setFill(Color.LIGHTGREEN);
        } else {
            butacasSeleccionadas.add(butaca);
            rect.setFill(Color.YELLOW);
        }
        lblAsientosSeleccionados.setText("Asientos seleccionados: " + butacasSeleccionadas.size());
    }

    private void actualizarColorButaca(Butaca butaca, Rectangle rect) {
        if (butaca.getEstado() == EstadoButaca.OCUPADA) {
            rect.setFill(Color.RED);
        } else {
            rect.setFill(Color.LIGHTGREEN);
        }
    }
    
    @FXML
    public void handleConfirmarCompra(ActionEvent event) {
        if (butacasSeleccionadas.isEmpty() || clienteLogueado == null) {
             mostrarAlerta(Alert.AlertType.ERROR, "Compra Fallida", "Seleccione asientos y verifique login.");
            return;
        }
        
        int entradasVendidas = cineModelo.comprarEntradas(clienteLogueado, salaActual, butacasSeleccionadas);
        
        if (entradasVendidas > 0) {
            mostrarAlerta(Alert.AlertType.INFORMATION, "Éxito", "Compra exitosa.");
            butacasSeleccionadas.clear();
            dibujarButacas(); // Redibujar para mostrar asientos rojos
        } else {
             mostrarAlerta(Alert.AlertType.ERROR, "Error", "Error al procesar la compra.");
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