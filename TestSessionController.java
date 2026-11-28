import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

//Controls the actual test-taking data part and UI.
// Manages the flow of questions, tracking the score  
// and generating the final report.

public class TestSessionController {

    // progress bar
    @FXML
    private Label progressLabel;
    @FXML
    private ProgressBar progressBar;

    // flashcard
    @FXML
    private VBox cardBox;
    @FXML
    private Label questionLabel;

    // code snippet related
    @FXML
    private VBox codeBox;
    @FXML
    private Label codeLabel;

    @FXML
    private Label answerLabel;
    @FXML
    private Button btnFlip;

    // Pass/Fail
    @FXML
    private HBox judgementBox;

    // End Screen
    @FXML
    private VBox completionBox;
    @FXML
    private Label scoreLabel;

    // Session Data
    private List<Flashcard> testDeck;
    private int currentIndex = 0;
    private int score = 0;
    private TestResult resultReport;

    // Initialise the session with a deck of cards.
    // Sets up the TestResult object to track performance.
    public void initSession(List<Flashcard> deck) {
        this.testDeck = deck;

        // Begin the report with student info and timestamp
        String fullName = UserSession.getInstance().getFullName();
        String date = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));

        this.resultReport = new TestResult(fullName, date);
        this.resultReport.setTotalQuestions(deck.size());

        loadCard(); // for the first card

    }

    // Loads the current card onto the UI
    private void loadCard() {
        // check if test is complete
        if (currentIndex >= testDeck.size()) {
            finishTest();
            return;
        }

        Flashcard card = testDeck.get(currentIndex);

        // set Question Content
        questionLabel.setText(card.getQuestion());
        answerLabel.setText(card.getAnswer());
        answerLabel.setVisible(false); // Hide answer

        // handle optional code snippet
        if (card.getCodeSnippet() != null && !card.getCodeSnippet().trim().isEmpty()) {
            codeBox.setVisible(true);
            codeLabel.setText(card.getCodeSnippet());
        } else {
            codeBox.setVisible(false);
        }

        // Reset Button States
        btnFlip.setVisible(true);
        judgementBox.setVisible(false); // Hide Pass/Fail buttons until flipped

        // update Progress UI
        progressLabel.setText("Question " + (currentIndex + 1) + " of " + testDeck.size());
        progressBar.setProgress((double) currentIndex / testDeck.size());
    }

    @FXML
    private void handleFlip() {
        // Reveal the answer and the judgement buttons
        answerLabel.setVisible(true);
        btnFlip.setVisible(false);
        judgementBox.setVisible(true);
    }

    @FXML
    private void handleCorrect() {
        score++;
        recordResult(true);
    }

    @FXML
    private void handleIncorrect() {
        recordResult(false);
    }

    // to record the result of the current card and moves on to the next
    private void recordResult(boolean isCorrect) {
        Flashcard current = testDeck.get(currentIndex);

        // Add detailed result for the report
        resultReport.addResult(current.getId(), current.getQuestion(), isCorrect);

        currentIndex++;
        loadCard();
    }

    // Completion screen
    private void finishTest() {
        cardBox.setVisible(false);
        btnFlip.setVisible(false);
        judgementBox.setVisible(false);
        progressBar.setProgress(1.0); // Full bar

        completionBox.setVisible(true);
        resultReport.setScore(score);
        scoreLabel.setText("You mastered " + score + " out of " + testDeck.size() + " cards.");
    }

    @FXML
    private void handleExport() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Save Test Result");

        // Default filename: "John_Doe_16345..."
        fileChooser.setInitialFileName(UserSession.getInstance().getFullName() + "_" + System.currentTimeMillis());
        // Millis is used to make the filename unique
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Flashcard Result Files", "*.fcard"));

        File file = fileChooser.showSaveDialog(completionBox.getScene().getWindow());

        if (file != null) {
            try (FileWriter writer = new FileWriter(file)) {
                // Use Gson with pretty printing for readable JSON output
                Gson gson = new GsonBuilder().setPrettyPrinting().create();
                gson.toJson(resultReport, writer); // to JSON format, which is what fcard essentially is.

                new Alert(Alert.AlertType.INFORMATION, "Report Saved Successfully!").showAndWait();
            } catch (IOException e) {
                e.printStackTrace();
                new Alert(Alert.AlertType.ERROR, "Error saving file.").showAndWait();
            }
        }
    }

    @FXML
    private void handleQuit(ActionEvent event) {
        // Return to dashboard effectively cancels or ends the test
        SceneNavigator.loadScene(event, "student_dash.fxml");
    }
}