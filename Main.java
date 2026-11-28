import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    public static void main(String[] args) {
        launch(args); // launch
    }

    // The main entry point for all JavaFX applications.
    // The start() method is called after the init() method has returned,
    // and after the system is ready for the application to begin running.
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(Main.class.getResource("splash_menu.fxml")); // starts at splash screen
        Parent root = loader.load();

        Scene scene = new Scene(root);
        scene.getStylesheets().add(Main.class.getResource("app.css").toExternalForm());

        // window settings
        stage.setTitle("JavaFlash");
        stage.setScene(scene);
        stage.setMinWidth(900);
        stage.setMinHeight(600);
        stage.show(); // Display the window

    }

} // class Main
