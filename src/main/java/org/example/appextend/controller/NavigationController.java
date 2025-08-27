package org.example.appextend.controller;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class NavigationController {
    // Variable estática para mantener referencia a la ventana principal
    private static Stage primaryStage;

    // Método para establecer la ventana principal de la aplicación
    public static void setPrimaryStage(Stage stage) {
        primaryStage = stage; // Asigna la ventana principal
    }

    // Método para navegar a una nueva vista en la ventana principal
    public static void navigateTo(String fxmlFile, String title) {
        try {
            // Crea un cargador FXML con la ruta del archivo especificado
            FXMLLoader loader = new FXMLLoader(NavigationController.class.getResource("/org/example/appextend/" + fxmlFile));
            // Carga el archivo FXML y crea una nueva escena
            Scene scene = new Scene(loader.load());
            // Establece la nueva escena en la ventana principal
            primaryStage.setScene(scene);
            // Cambia el título de la ventana
            primaryStage.setTitle(title);
            // Muestra la ventana (en caso de que esté oculta)
            primaryStage.show();
        } catch (IOException e) {
            // Imprime mensaje de error en caso de fallo
            System.err.println("Error al navegar: " + e.getMessage());
            // Imprime el stack trace completo del error
            e.printStackTrace();
        }
    }

    // Método para abrir una nueva ventana independiente
    public static void openNewWindow(String fxmlFile, String title) {
        try {
            // Crea un cargador FXML con la ruta del archivo especificado
            FXMLLoader loader = new FXMLLoader(NavigationController.class.getResource("/org/example/appextend/" + fxmlFile));
            // Carga el archivo FXML y crea una nueva escena
            Scene scene = new Scene(loader.load());
            // Crea una nueva ventana independiente
            Stage newStage = new Stage();
            // Establece la escena en la nueva ventana
            newStage.setScene(scene);
            // Establece el título de la nueva ventana
            newStage.setTitle(title);
            // Muestra la nueva ventana
            newStage.show();
        } catch (IOException e) {
            // Imprime mensaje de error en caso de fallo
            System.err.println("Error al abrir ventana: " + e.getMessage());
            // Imprime el stack trace completo del error
            e.printStackTrace();
        }
    }
}