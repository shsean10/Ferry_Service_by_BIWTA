package login;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import nonUser.DataStore;

import java.io.IOException;

public class MainApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        DataStore.ensureSeeded();
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("/login/Login.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("BIWTA Ferry Service - Login");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
