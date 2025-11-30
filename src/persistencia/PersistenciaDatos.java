package persistencia;

import modelo.Cine;
import java.io.*;

public class PersistenciaDatos {
    private static final String NOMBRE_ARCHIVO = "cine.ser";

    public static Cine cargarCine() {
        try (
            FileInputStream fileIn = new FileInputStream(NOMBRE_ARCHIVO);
            ObjectInputStream objectIn = new ObjectInputStream(fileIn)
        ) {
            return (Cine) objectIn.readObject();
        
        } catch (FileNotFoundException e) {
            // Maneja la primera ejecución: el archivo no existe
            System.out.println("Archivo de persistencia no encontrado. Creando nuevo sistema.");
            Cine nuevo = new Cine();
            // Opcional: registrar un cliente de prueba para login rápido
            // nuevo.registrarCliente(new modelo.Cliente("Admin", "admin@cine.com", "123"));
            return nuevo;
            
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            System.err.println("Error al leer el estado persistido. Creando nuevo sistema.");
            return new Cine(); 
        }
    }

    public static void guardarCine(Cine cine) {
        try (
            FileOutputStream fileOut = new FileOutputStream(NOMBRE_ARCHIVO);
            ObjectOutputStream objectOut = new ObjectOutputStream(fileOut)
        ) {
            objectOut.writeObject(cine);
            System.out.println("Estado del cine guardado exitosamente.");
        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("Error al guardar el estado del cine.");
        }
    }
}