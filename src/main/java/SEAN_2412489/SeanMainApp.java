package SEAN_2412489;

import SEAN_2412489.nonUser.*;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class SeanMainApp extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        DataStore.ensureSeeded();
        FXMLLoader fxmlLoader = new FXMLLoader(SeanMainApp.class.getResource("/SEAN_2412489/Login.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("BIWTA Ferry Service - Login");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
