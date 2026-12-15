package org.example.examencirointerfacesclinica;
import javafx.scene.image.Image;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ButtonBar;
import javafx.stage.Modality;

public class Navigation {

    public static FXMLLoader cargar(String archivo) {
        return new FXMLLoader(
                org.example.examencirointerfacesclinica.App.class.getResource("/" + archivo)
        );
    }

    public static void preparar(Stage stage,
                                Parent root,
                                String titulo) {

        Scene scene = new Scene(root);

        stage.setTitle(titulo);
        stage.setScene(scene);

        scene.getStylesheets().add(
                org.example.examencirointerfacesclinica.App.class.getResource("/estilos.css").toExternalForm()
        );

        stage.getIcons().add(
                new Image(
                        org.example.examencirointerfacesclinica.App.class.getResource("/logo.png").toExternalForm()
                )
        );
    }

    public static boolean confirmar(String mensaje) {

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);

        alert.setHeaderText(null);
        alert.setTitle("Confirmación");
        alert.setContentText(mensaje);

        ButtonType okButton =
                new ButtonType("Sí", ButtonBar.ButtonData.YES);

        ButtonType noButton =
                new ButtonType("No", ButtonBar.ButtonData.NO);

        alert.getButtonTypes().setAll(okButton, noButton);

        var resultado = alert.showAndWait();

        return resultado.isPresent() &&
                resultado.get() == okButton;
    }

    public static void error(String mensaje) {

        Alert alert = new Alert(Alert.AlertType.ERROR);

        alert.setHeaderText(null);
        alert.setTitle("Error");
        alert.setContentText(mensaje);

        alert.showAndWait();
    }

    public static void abrirModal(Stage propietario,
                                  Parent root,
                                  String titulo) {

        Stage stage = new Stage();

        stage.initOwner(propietario);

        stage.initModality(Modality.WINDOW_MODAL);

        preparar(stage, root, titulo);

        stage.showAndWait();
    }
}