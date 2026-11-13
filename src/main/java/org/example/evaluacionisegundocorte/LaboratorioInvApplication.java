package org.example.evaluacionisegundocorte;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class LaboratorioInvApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(LaboratorioInvApplication.class.getResource("/org/example/evaluacionisegundocorte/laboratorioinv.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Laboratorio Inv");
        stage.setScene(scene);
        stage.show();
    }
}
