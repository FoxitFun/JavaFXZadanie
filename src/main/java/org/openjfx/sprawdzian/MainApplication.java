package org.openjfx.sprawdzian;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class MainApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(
                MainApplication.class.getResource("main-view.fxml")
        );

        // Rozmiar okna: szerokość 560, wysokość 440
        Scene scene = new Scene(fxmlLoader.load(), 560, 440);

        stage.setTitle("Sprawdzian JavaFX - Mateusz");
        stage.setScene(scene);
        stage.show();
    }
}
