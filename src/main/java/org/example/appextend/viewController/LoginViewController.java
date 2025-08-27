package org.example.appextend.viewController;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.example.appextend.controller.NavigationController;
import org.example.appextend.controller.PersonController;

public class LoginViewController {

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Button loginButton;
    @FXML private Button registerButton;

    private PersonController personController = new PersonController();

    @FXML
    public void handleLogin() {
        String username = usernameField.getText();
        String password = passwordField.getText();

        if (personController.loginPerson(username, password)) {
            NavigationController.navigateTo("dashboard.fxml", "Dashboard - " + username);
        } else {
            showAlert("Error", "Credenciales incorrectas", Alert.AlertType.ERROR);
        }
    }

    @FXML
    public void handleGoToRegister() {
        NavigationController.navigateTo("register.fxml", "Registro de Usuario");
    }

    private void showAlert(String title, String message, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
