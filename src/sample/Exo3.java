package sample;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Exo3 extends Application 
{
    @Override
    public void start(Stage primaryStage)
    {
        VBox root = new VBox(15);

        Label label = new Label("Entrez votre age: ");
        TextField field = new TextField();
        Button button = new Button("Valider");

        button.setOnAction(e -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText("Votre age est : " + field.getText());
            alert.show();
        });

        root.getChildren().addAll(label, field, button);

        Scene scene = new Scene(root, 400, 200);

        primaryStage.setScene(scene);
        primaryStage.setTitle("Exo3");
        primaryStage.show();
    }

    public static void main(String[]args)
    {
        launch();
    }
}
