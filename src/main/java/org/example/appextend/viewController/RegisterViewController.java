package org.example.appextend.viewController;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.example.appextend.controller.NavigationController;
import org.example.appextend.controller.PersonController;

public class RegisterViewController {

    @FXML private TextField usernameFieldId;
    @FXML private PasswordField passwordFieldId;
    @FXML private Button registerButtonId;

    private PersonController personController = new PersonController();

    @FXML
    public void handleRegister() {
        String username = usernameFieldId.getText();
        String password = passwordFieldId.getText();

        if (personController.registerPerson(username, password)) {
            showAlert("Éxito", "Usuario registrado correctamente", Alert.AlertType.INFORMATION);
            NavigationController.navigateTo("login.fxml", "Iniciar Sesión");
        } else {
            showAlert("Error", "No se pudo registrar el usuario. Verifique que el usuario no exista y cumpla los requisitos.", Alert.AlertType.ERROR);
        }
    }

    @FXML
    public void handleGoToLogin() {
        NavigationController.navigateTo("login.fxml", "Iniciar Sesión");
    }

    private void showAlert(String title, String message, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}