package org.example.appextend;

import javafx.application.Application;
import javafx.stage.Stage;
import org.example.appextend.controller.NavigationController;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) {
        NavigationController.setPrimaryStage(stage);
        NavigationController.navigateTo("login.fxml", "Iniciar Sesión");
    }

    public static void main(String[] args) {
        launch();
    }
}