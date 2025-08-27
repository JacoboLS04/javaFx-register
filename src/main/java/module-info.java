module org.example.appextend {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;

    exports org.example.appextend;
    exports org.example.appextend.viewController to javafx.fxml;
    exports org.example.appextend.controller;
    exports org.example.appextend.model;

    opens org.example.appextend.viewController to javafx.fxml;
    opens org.example.appextend.controller to javafx.fxml;
    opens org.example.appextend.model to javafx.base;
}