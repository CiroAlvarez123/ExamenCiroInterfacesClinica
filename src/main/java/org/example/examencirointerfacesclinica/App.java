package org.example.examencirointerfacesclinica;

import org.example.examencirointerfacesclinica.service.MascotaService;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;
import org.example.examencirointerfacesclinica.Navigation;

import java.io.IOException;

public class App extends Application {

    private static final MascotaService service =
            new MascotaService();

    public static MascotaService getService() {
        return service;
    }


    @Override
    public void start(Stage stage) throws IOException {

        FXMLLoader loader = Navigation.cargar("main.fxml");

        Navigation.preparar(
                stage,
                loader.load(),
                "Clínica Huellas"
        );

        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}