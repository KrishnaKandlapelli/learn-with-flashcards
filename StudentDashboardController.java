import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.stage.Stage;
import java.io.IOException;
import java.util.List;

public class StudentDashboardController {
    @FXML
    private Label welcomeLabel;
    @FXML
    private Label totalSetsLabel;
    @FXML
    private Label totalCardsLabel;
    @FXML
    private ListView<FlashcardSet> dashboardSetList; // the list of sets to display

    private DataManager dataManager = new DataManager(); // DAO

    @FXML
    public void initialize() {
        String firstName = UserSession.getInstance().getFirstName(); // Set the welcome message with the user's name
        welcomeLabel.setText("Welcome back, " + firstName + "!");
        loadDashboardData();
    }

    private void loadDashboardData() {
        // load the user's study sets from the database
        int userId = UserSession.getInstance().getUserId();
        List<FlashcardSet> sets = dataManager.getSetsForUser(userId);

        // refreshes the ListView
        dashboardSetList.getItems().clear();
        dashboardSetList.getItems().addAll(sets);

        // refreshes statistics
        totalSetsLabel.setText(String.valueOf(sets.size()));

        int cardCount = 0;
        for (int i = 0; i < sets.size(); i++) {
            FlashcardSet set = sets.get(i);
            cardCount += dataManager.getAllForSet(set.getId()).size();
        }
        totalCardsLabel.setText(String.valueOf(cardCount));
    }

    @FXML
    // for the random quickstart test button
    // point is that it intialises testview and calls DAO
    // to get 10 random cards directly from the database
    private void handleQuickStart(ActionEvent event) {
        List<Flashcard> quickDeck = dataManager.getRandomCards(10);

        // If the deck is empty stop the process.
        if (quickDeck.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("No Content");
            alert.setHeaderText(null);
            alert.setContentText("No cards found! Create some sets first.");
            alert.showAndWait();
            return;
        }

        try {
            // Load the FXML
            FXMLLoader loader = new FXMLLoader(getClass().getResource("test_session.fxml"));
            Parent root = loader.load();

            // get the controller and pass the random deck to it
            TestSessionController controller = loader.getController();
            controller.initSession(quickDeck);

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            // replace the root of the current scene with the new Test Session view
            stage.getScene().setRoot(root);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // button handling
    @FXML
    private void handlePracticeButton(ActionEvent event) {
        SceneNavigator.loadScene(event, "flashcard_studio.fxml");
    }

    @FXML
    private void handleTestButton(ActionEvent event) {
        SceneNavigator.loadScene(event, "test_setup.fxml");
    }

    @FXML
    private void handleHome(ActionEvent event) {
        SceneNavigator.loadScene(event, "splash_menu.fxml");
    }

    @FXML
    private void handleLogout(ActionEvent event) {
        UserSession.getInstance().logout(); // logout
        SceneNavigator.loadScene(event, "splash_menu.fxml");
    }
} // class StudentDashboardController