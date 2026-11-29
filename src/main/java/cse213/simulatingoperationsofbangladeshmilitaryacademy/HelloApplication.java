package cse213.simulatingoperationsofbangladeshmilitaryacademy;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource(
                "/cse213/simulatingoperationsofbangladeshmilitaryacademy/Common/loggingView.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Bangladesh Military Academy");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}