module com.example.operaciones {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;
    requires java.desktop;

    opens com.example.operaciones to javafx.fxml;
    exports com.example.operaciones;
}