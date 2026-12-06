package org.openjfx.sprawdzian;

import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.util.Locale;

public class TabelaController {

    @FXML
    private TableView<Wskaznik> table;
    @FXML
    private TableColumn<Wskaznik, Integer> rokColumn;
    @FXML
    private TableColumn<Wskaznik, String> wojewodztwoColumn;
    @FXML
    private TableColumn<Wskaznik, String> wskaznikColumn;
    @FXML
    private TableColumn<Wskaznik, String> wartoscColumn;
    @FXML
    private TextField valueField;
    @FXML
    private Label errorLabel;

    @FXML
    private void initialize() {
        rokColumn.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().rok()));
        wojewodztwoColumn.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().wojewodztwo()));
        wskaznikColumn.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().nazwa()));
        wartoscColumn.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().wartosc()));

        // Dwa wiersze początkowe
        table.getItems().addAll(
                new Wskaznik(2024, "Podkarpackie", "Stopa bezrobocia", "6,10"),
                new Wskaznik(2024, "Mazowieckie", "Stopa bezrobocia", "3,80")
        );
    }

    // 5. Dodanie wiersza dla roku 2025 z wpisaną wartością
    @FXML
    private void onAdd() {
        String text = valueField.getText().trim().replace(',', '.');
        double value;
        try {
            value = Double.parseDouble(text);
        } catch (NumberFormatException e) {
            errorLabel.setText("Wpisz poprawną liczbę, np. 5,20");
            return;
        }

        String formatted = String.format(Locale.forLanguageTag("pl-PL"), "%.2f", value);
        table.getItems().add(new Wskaznik(2025, "Podkarpackie", "Stopa bezrobocia", formatted));

        errorLabel.setText("");
        valueField.clear();
    }
}
