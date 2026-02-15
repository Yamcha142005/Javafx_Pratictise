package sample;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Exo2 extends Application
{
    @Override
    public void start(Stage primaryStage)
    {
        VBox root = new VBox(15);

        Label label = new Label("Entrez votre nom: ");
        TextField field = new TextField();
        Button button = new Button("Validez");

        root.getChildren().addAll(label, field, button);

        Scene scene = new Scene(root, 400, 200);

        primaryStage.setScene(scene);
        primaryStage.setTitle("Exo2");
        primaryStage.show();
    }

    public static void main(String[]args)
    {
        launch();
    }
}
