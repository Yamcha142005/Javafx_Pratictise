package sample;

import javafx.scene.control.Label;
import javafx.application.Application;
import javafx.scene.layout.VBox;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Exo1 extends Application
{
    @Override
    public void start(Stage primaryStage)
    { 
        Label label = new Label("Bonjour JavaFX");
        VBox root = new VBox(label);
        Scene scene = new Scene(root, 400, 200);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Exo1");
        primaryStage.show();
    }

    public static void main(String [] args)
    {
        launch();
    }
}
