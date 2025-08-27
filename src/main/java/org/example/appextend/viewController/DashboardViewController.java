package org.example.appextend.viewController;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import org.example.appextend.controller.NavigationController;
import org.example.appextend.controller.PersonController;

public class DashboardViewController {

    @FXML private Label welcomeLabel;
    @FXML private Label totalUsersLabel;
    @FXML private Button viewUsersButton;
    @FXML private Button logoutButton;

    private PersonController personController = new PersonController();

    @FXML
    private void initialize() {
        updateUserCount();
    }

    @FXML
    public void handleViewUsers() {
        NavigationController.openNewWindow("person-list.fxml", "Lista de Usuarios");
    }

    @FXML
    public void handleLogout() {
        NavigationController.navigateTo("login.fxml", "Iniciar Sesión");
    }

    private void updateUserCount() {
        int totalUsers = personController.getAllPersons().size();
        totalUsersLabel.setText("Total de usuarios registrados: " + totalUsers);
    }
}