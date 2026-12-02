module com.example.module7 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.example.module7.controller to javafx.fxml;
    opens com.example.module7.model to javafx.base;
    opens com.example.module7.dao to javafx.base;
    opens com.example.module7.dao.impl to javafx.base;
    opens com.example.module7.service to javafx.base;
    opens com.example.module7 to javafx.fxml;

    exports com.example.module7;
}