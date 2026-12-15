package org.example.examencirointerfacesclinica;
import javafx.scene.image.Image;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Navigation {

    public static FXMLLoader cargar(String archivo) {
        return new FXMLLoader(
                com.cesur.ciro.App.class.getResource("/" + archivo)
        );
    }

    public static void preparar(Stage stage,
                                Parent root,
                                String titulo) {

        Scene scene = new Scene(root);

        stage.setTitle(titulo);
        stage.setScene(scene);

        scene.getStylesheets().add(
                com.cesur.ciro.App.class.getResource("/estilos.css").toExternalForm()
        );

        stage.getIcons().add(
                new Image(
                        com.cesur.ciro.App.class.getResource("/logo.png").toExternalForm()
                )
        );
    }
}