import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ColorChangerApp extends Application {

    @Override
    public void start(Stage stage) {

        // Create buttons
        Button greenButton = new Button("Green Background");
        Button pinkButton = new Button("Pink Background");

        // Layout (root)
        VBox root = new VBox(10);
        root.setStyle("-fx-padding: 20;");

        // Add buttons to the layout
        root.getChildren().addAll(greenButton, pinkButton);

        // Create scene
        Scene scene = new Scene(root, 300, 200);

        // Button actions
        greenButton.setOnAction(e -> {
            root.setStyle("-fx-background-color: green; -fx-padding: 20;");
        });

        pinkButton.setOnAction(e -> {
            root.setStyle("-fx-background-color: pink; -fx-padding: 20;");
        });

        // Set scene to stage
        stage.setScene(scene);
        stage.setTitle("Color Changer");

        // Show window
        stage.show();
    }

    // Main method
    public static void main(String[] args) {
        launch(args);
    }
}
