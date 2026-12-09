module com.example.module7 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.example.module7.controller to javafx.fxml;
    opens com.example.module7.model to javafx.base;

    exports com.example.module7;
}
