module com.example.musictiles_projectv2 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.ikonli.javafx;
    requires com.almasb.fxgl.all;

    opens com.example.musictiles_projectv2 to javafx.fxml;
    exports com.example.musictiles_projectv2;
}