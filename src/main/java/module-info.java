module org.example.examencirointerfacesclinica {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.examencirointerfacesclinica to javafx.fxml;
    exports org.example.examencirointerfacesclinica;

    opens com.cesur.ciro.controllers to javafx.fxml;
    opens com.cesur.ciro.models to javafx.base;
}