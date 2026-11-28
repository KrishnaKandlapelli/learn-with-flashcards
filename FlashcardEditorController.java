import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import java.util.ArrayList;
import java.util.List;
import java.io.File;
import javafx.stage.FileChooser;

public class FlashcardEditorController {

    // set
    @FXML
    private ListView<FlashcardSet> setsListView;
    @FXML
    private TextField newSetNameField;

    // card
    @FXML
    private Label questionLabel;
    @FXML
    private Label answerLabel;
    @FXML
    private VBox codeBox;
    @FXML
    private Label codeLabel;

    // input fields
    @FXML
    private TextField newQuestionField;
    @FXML
    private TextField newAnswerField;
    @FXML
    private TextField newCodeField;

    private DataManager dataManager = new DataManager();

    private List<Flashcard> currentDeck;
    private int currentIndex = 0;
    private FlashcardSet currentSet = null;

    @FXML
    public void initialize() {
        refreshSets();

        // Listen for selection changes in the list view
        setsListView.getSelectionModel().selectedItemProperty().addListener((observable, oldSet, newSet) -> {
            if (newSet != null) {
                currentSet = newSet;
                loadDeck(currentSet.getId());
            }
        });

        resetCardDisplay();
    }

    private void refreshSets() {
        setsListView.getItems().clear();
        int userId = UserSession.getInstance().getUserId();
        List<FlashcardSet> sets = dataManager.getSetsForUser(userId);
        setsListView.getItems().addAll(sets);
    }

    @FXML
    private void handleCreateSet() {
        String newSetName = newSetNameField.getText().trim();
        if (!newSetName.isEmpty()) {
            int userId = UserSession.getInstance().getUserId();
            // create a new set with an empty list of cards
            boolean success = dataManager.createSet(userId, newSetName, new ArrayList<>());
            if (success) {
                refreshSets();
                newSetNameField.clear();
            }
        }
    }

    @FXML
    private void handleDeleteSet() {
        FlashcardSet selectedSet = setsListView.getSelectionModel().getSelectedItem();
        if (selectedSet == null) {
            showAlert("No Set Selected", "Please select a set to delete.");
            return;
        }

        // Create Warning Alert
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Delete Set");
        alert.setHeaderText("Delete " + selectedSet.getSetName() + "?");
        alert.setContentText("This will delete the set and all cards inside it.");

        ButtonType result = alert.showAndWait().orElse(ButtonType.CANCEL);
        if (result == ButtonType.OK) {
            if (dataManager.deleteSet(selectedSet.getId())) {
                refreshSets();
                resetCardDisplay();
                currentSet = null;
                currentDeck = null;
            } else {
                showAlert("Error", "Could not delete the set.");
            }
        }
    }

    private void loadDeck(int setId) {
        currentDeck = dataManager.getAllForSet(setId);
        currentIndex = 0;
        showCard();
    }

    private void showCard() {
        if (currentDeck == null || currentDeck.isEmpty()) {
            questionLabel.setText("No cards in this set.");
            answerLabel.setVisible(false);
            codeBox.setVisible(false);
            return;
        }

        // added after IndexOutOfBoundsException errors.
        if (currentIndex < 0)
            currentIndex = 0;
        // if index is out of bounds, set it to the first card
        if (currentIndex >= currentDeck.size())
            currentIndex = currentDeck.size() - 1;

        Flashcard card = currentDeck.get(currentIndex);
        questionLabel.setText(card.getQuestion());
        answerLabel.setText(card.getAnswer());
        answerLabel.setVisible(false); // hide answer initially

        String codeSnippet = card.getCodeSnippet();
        if (codeSnippet != null && !codeSnippet.trim().isEmpty()) {
            codeBox.setVisible(true);
            codeLabel.setText(codeSnippet);
            // if code is present, show it
        } else {
            codeBox.setVisible(false);
        }
    }

    @FXML
    private void handleAddCard() {
        if (currentSet == null) {
            showAlert("No Set Selected", "Please select a set first!");
            return;
        }

        // .trim() removes whitespace from both ends of a string
        String question = newQuestionField.getText().trim();
        String answer = newAnswerField.getText().trim();
        String code = newCodeField.getText().trim();

        if (question.isEmpty() || answer.isEmpty()) {
            showAlert("Missing Info", "Question and Answer are required.");
            return;
        }

        if (question.length() >= 200 || answer.length() >= 200) {
            showAlert("Too Long", "Text must be under 200 characters.");
            return;
        }
        // validation

        Flashcard newCard = new Flashcard();
        newCard.setQuestion(question);
        newCard.setAnswer(answer);
        newCard.setCodeSnippet(CodeFormatter.formatJavaCode(code));

        // once created
        if (dataManager.createFlashcard(newCard)) {
            dataManager.addCardToSet(currentSet.getId(), newCard.getId());

            // clear inputs
            newQuestionField.clear();
            newAnswerField.clear();
            newCodeField.clear();

            // reload and show new card
            loadDeck(currentSet.getId());
            currentIndex = currentDeck.size() - 1;
            showCard();
        }
    }

    // button handling
    @FXML
    private void handleDeleteCard() {
        if (currentDeck == null || currentDeck.isEmpty())
            return;

        Flashcard cardToDelete = currentDeck.get(currentIndex);
        if (dataManager.deleteFlashcard(cardToDelete.getId())) {
            loadDeck(currentSet.getId());
            if (currentIndex >= currentDeck.size()) { // if we deleted the last card, move index back
                currentIndex = Math.max(0, currentDeck.size() - 1);
                // Math.max() returns the larger of the two values (0 or the new size - 1)
            }
            showCard();
        }
    }

    @FXML
    private void handleSaveEdits() {
        if (currentDeck == null || currentDeck.isEmpty())
            return;

        Flashcard card = currentDeck.get(currentIndex);
        String question = newQuestionField.getText().trim();
        String answer = newAnswerField.getText().trim();
        String code = newCodeField.getText().trim();

        if (question.isEmpty() || answer.isEmpty()) {
            showAlert("Missing Info", "Question and Answer cannot be empty.");
            return;
        }

        card.setQuestion(question);
        card.setAnswer(answer);
        card.setCodeSnippet(CodeFormatter.formatJavaCode(code)); // format

        if (dataManager.updateFlashcard(card)) {
            showAlert("Success", "Card updated.");
            showCard();

            // Clear inputs
            newQuestionField.clear();
            newAnswerField.clear();
            newCodeField.clear();
        } else {
            showAlert("Error", "Failed to update card.");
        }
    }

    @FXML
    private void handleLoadForEdit() { // uses the getters to load it.
        if (currentDeck != null && !currentDeck.isEmpty()) {
            Flashcard card = currentDeck.get(currentIndex);
            newQuestionField.setText(card.getQuestion());
            newAnswerField.setText(card.getAnswer());
            newCodeField.setText(card.getCodeSnippet());
        }
    }

    @FXML
    private void handleNextCard() {
        if (currentDeck != null && currentIndex < currentDeck.size() - 1) {
            currentIndex++;
            showCard();
        }
    }

    @FXML
    private void handlePrevCard() {
        if (currentDeck != null && currentIndex > 0) {
            currentIndex--;
            showCard();
        }
    }

    @FXML
    private void handleFlipCard() {
        if (currentDeck != null && !currentDeck.isEmpty()) {
            answerLabel.setVisible(!answerLabel.isVisible());
        }
    }

    @FXML
    private void handleBackToDashboard(ActionEvent event) {
        SceneNavigator.loadScene(event, "student_dash.fxml");
    }

    // I/O
    @FXML
    private void handleExportSet() {
        if (currentSet == null) {
            showAlert("No Selection", "Please select a set to export.");
            return;
        }

        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Export Flashcard Set");
        fileChooser.setInitialFileName(currentSet.getSetName().replaceAll(" ", "_"));
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Flashcard Files", "*.fcard"));

        File file = fileChooser.showSaveDialog(setsListView.getScene().getWindow());
        if (file != null) {
            if (dataManager.exportSet(currentSet.getId(), file)) {
                showAlert("Success", "Set exported successfully!");
            } else {
                showAlert("Error", "Failed to export set.");
            }
        }
    }

    @FXML
    private void handleImportSet() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Import Flashcard Set");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Flashcard Files", "*.fcard"));

        File file = fileChooser.showOpenDialog(setsListView.getScene().getWindow());
        if (file != null) {
            int userId = UserSession.getInstance().getUserId();
            if (dataManager.importSet(file, userId)) {
                showAlert("Success", "Set imported successfully!");
                refreshSets();
            } else {
                showAlert("Error", "Failed to import set.");
            }
        }
    }

    // Helper Methods
    private void resetCardDisplay() {
        questionLabel.setText("Select a set to start");
        answerLabel.setVisible(false);
        codeBox.setVisible(false);
        // simply reset the display to a blank state
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
