import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.control.cell.CheckBoxListCell;
import javafx.stage.Stage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TestSetupController {

    @FXML
    private ListView<SetSelectionItem> setSelectionList; // list of available sets to choose from
    @FXML
    private TextField questionLimitField; // optional limit on number of questions

    private DataManager dataManager = new DataManager();

    @FXML
    public void initialize() {
        // Load all sets for the current user and populate the list View
        int userId = UserSession.getInstance().getUserId();
        List<FlashcardSet> availableStudySets = dataManager.getSetsForUser(userId);

        for (FlashcardSet studySet : availableStudySets) {
            // wrap each set in an item that tracks whether it is selected or not
            setSelectionList.getItems().add(new SetSelectionItem(studySet));
        }

        // Enable checkboxes for selecting sets
        setSelectionList.setCellFactory(CheckBoxListCell.forListView(SetSelectionItem::selectedProperty));
    }

    @FXML
    private void handleStartTest(ActionEvent event) {
        List<Flashcard> finalTestDeck = new ArrayList<>();

        // for gathering cards from all selected sets
        for (SetSelectionItem item : setSelectionList.getItems()) {
            if (item.isSelected()) {
                finalTestDeck.addAll(dataManager.getAllForSet(item.getSet().getId()));
            }
        }

        // Validate that at least one card is available
        if (finalTestDeck.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please select at least one set with cards.").showAndWait();
            return;
        }

        Collections.shuffle(finalTestDeck); // to randomise the deck order

        // Apply question limit if specified
        try {
            int limit = Integer.parseInt(questionLimitField.getText());
            if (limit > 0 && limit < finalTestDeck.size()) {
                finalTestDeck = finalTestDeck.subList(0, limit);
            }
        } catch (NumberFormatException e) {
        }

        // Start the test session
        startSession(event, finalTestDeck);
    }

    private void startSession(ActionEvent event, List<Flashcard> deck) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("test_session.fxml"));
            Parent root = loader.load();

            // Pass the generated deck to the test controller
            TestSessionController controller = loader.getController();
            controller.initSession(deck);

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.getScene().setRoot(root);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleBack(ActionEvent event) {
        SceneNavigator.loadScene(event, "student_dash.fxml");
    }

    // Wrapper class to link a FlashcardSet with a selection checkbox state.
    // This allows the UI to track selection without modifying the FlashcardSet data
    // model directly.
    public static class SetSelectionItem {
        private final FlashcardSet set;
        private final BooleanProperty selected = new SimpleBooleanProperty(false);
        // This part is necessary as users need to select multiple study sets for a
        // test,
        // (JavaFX ListView required checkbox tracking)
        // Rather than hardcoding a temporary UI boolean, I use the SetSelectionItem
        // Wrapper Class.

        // This class takes a FlashcardSet object and just pairs it with a JavaFX
        // SimpleBooleanProperty(false)
        // just for the TestSetupController to bind its checkboxes to.

        public SetSelectionItem(FlashcardSet set) {
            this.set = set; // wraps the db object
        }

        public FlashcardSet getSet() {
            return set;
        }

        // Property access for JavaFX (checkboxes)
        public BooleanProperty selectedProperty() {
            return selected;
        }

        public boolean isSelected() {
            return selected.get();
        }

        public void setSelected(boolean isSelected) {
            this.selected.set(isSelected);
        }

        @Override
        public String toString() {
            return set.getSetName();
        }
    }
}