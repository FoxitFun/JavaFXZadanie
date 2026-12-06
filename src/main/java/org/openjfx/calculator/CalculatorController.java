package org.openjfx.calculator;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

import java.io.IOException;
import java.io.UncheckedIOException;

public class CalculatorController {

    private static final String LIGHT_BG = "#FFFFFF";
    private static final String DARK_BG = "#1E1E1E";

    @FXML
    private BorderPane root;
    @FXML
    private VBox counterView;
    @FXML
    private Label nameLabel;
    @FXML
    private Button clickButton;

    private int clickCount = 0;
    private boolean darkMode = false;
    private Parent tableView; // ładowany przy pierwszym wyborze "Tabela"

    // 2. Licznik kliknięć
    @FXML
    private void onClickButton() {
        clickCount++;
        String word = (clickCount == 1) ? "raz" : "razy";
        clickButton.setText("Kliknięcia: " + clickCount + " " + word);
    }

    // 3. Programowa zmiana tła okna i koloru tekstu etykiety
    @FXML
    private void onChangeBackground() {
        darkMode = !darkMode;
        root.setStyle("-fx-background-color: " + (darkMode ? DARK_BG : LIGHT_BG) + ";");
        nameLabel.setTextFill(darkMode ? Color.WHITE : Color.BLACK);
    }

    // 4. Podmiana środkowej części okna (bez otwierania nowego okna)
    @FXML
    private void onShowCounter() {
        root.setCenter(counterView);
    }

    @FXML
    private void onShowTable() {
        if (tableView == null) {
            try {
                tableView = FXMLLoader.load(
                        CalculatorController.class.getResource("table-view.fxml")
                );
            } catch (IOException e) {
                throw new UncheckedIOException(e);
            }
        }
        root.setCenter(tableView);
    }
}
