package org.example.appextend.viewController;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.Button;
import org.example.appextend.controller.PersonController;
import org.example.appextend.model.Person;
import java.util.List;

public class PersonListViewController {

    @FXML private ListView<String> personListView;
    @FXML private Button refreshButton;
    @FXML private Button closeButton;

    private PersonController personController = new PersonController();

    @FXML
    private void initialize() {
        loadPersons();
    }

    @FXML
    public void handleRefresh() {
        loadPersons();
    }

    @FXML
    public void handleClose() {
        closeButton.getScene().getWindow().hide();
    }

    private void loadPersons() {
        List<Person> persons = personController.getAllPersons();
        List<String> personStrings = persons.stream()
                .map(p -> p.getUsername() + " (Registrado)")
                .toList();

        personListView.setItems(FXCollections.observableArrayList(personStrings));
    }
}