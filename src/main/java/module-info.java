module org.example.examencirointerfacesclinica {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.examencirointerfacesclinica to javafx.fxml;
    exports org.example.examencirointerfacesclinica;

    opens org.example.examencirointerfacesclinica.controllers to javafx.fxml;
    opens org.example.examencirointerfacesclinica.models to javafx.base;
}