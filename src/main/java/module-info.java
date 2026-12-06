module org.openjfx.sprawdzian {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.openjfx.sprawdzian to javafx.fxml;
    exports org.openjfx.sprawdzian;
}