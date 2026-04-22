package pe.edu.upeu;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        // Esta línea carga tu archivo main.fxml
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("/vfxml/main.fxml"));
        Scene scene = new Scene(fxmlLoader.load() , 950, 600);
        stage.setTitle("Padrón Catastral - Gestión de Predios");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}