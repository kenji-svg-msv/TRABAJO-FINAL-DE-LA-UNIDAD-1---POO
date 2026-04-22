
module pe.edu.upeu {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.kordamp.bootstrapfx.core;

    opens pe.edu.upeu.controller to javafx.fxml;
    opens pe.edu.upeu.model to javafx.base; // Esto permite que la tabla lea los datos
    exports pe.edu.upeu;
}
