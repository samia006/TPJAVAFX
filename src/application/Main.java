package application;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        // CORRECTION : "interface.fxml" au lieu de "interface.html"
        Parent root = FXMLLoader.load(getClass().getResource("/resources/interface.fxml"));
        Scene scene = new Scene(root);
        primaryStage.setTitle("Interface JavaFX - TP Initiation");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}