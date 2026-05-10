package entidades;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class ventana extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        Scene scene = new Scene(
                FXMLLoader.load(getClass().getResource("/entidades/ventana.fxml"))
        );

        stage.setTitle("Timbres TCP");
        stage.setScene(scene);
        stage.show();
    }
}