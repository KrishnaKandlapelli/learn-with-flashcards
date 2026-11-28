import com.google.gson.Gson;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import java.io.File;
import java.io.FileReader;

public class TeacherViewerController {
    @FXML
    private Label studentNameLabel;
    @FXML
    private Label dateLabel;
    @FXML
    private Label scoreLabel;

    @FXML
    private TableView<TestResult.QuestionResult> resultsTable;
    @FXML
    private TableColumn<TestResult.QuestionResult, String> questionCol;
    @FXML
    private TableColumn<TestResult.QuestionResult, String> statusCol;

    @FXML
    private VBox reportContainer;
    @FXML
    private VBox placeholderBox;

    @FXML
    public void initialize() {
        // the table columns to read from TestResult.QuestionResult properties
        questionCol.setCellValueFactory(new PropertyValueFactory<>("question"));
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));

        // Custom Cell Factory to handle the colour change for the status
        // (correct/wrong)
        // (easier for visual interpretation)
        statusCol.setCellFactory(column -> new TableCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                setText(item);

                // if-else statement
                if (item == null || empty) {
                    setStyle(""); // Default empty state
                } else if (item.equals("Mastered")) {
                    // Apply green and bold CSS if mastered.
                    setStyle("-fx-text-fill: green; -fx-font-weight: bold;");
                } else {
                    // Apply red CSS if failed.
                    setStyle("-fx-text-fill: red;");
                }
            }
        });
    }

    @FXML
    private void handleLoadReport() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Open Student Report");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Flashcard Result Files", "*.fcard"));

        File file = fileChooser.showOpenDialog(placeholderBox.getScene().getWindow());
        if (file != null) {
            loadData(file);
        }
    }

    // parse through the JSON file and populate the UI
    private void loadData(File file) {
        try (FileReader reader = new FileReader(file)) {
            Gson gson = new Gson();
            TestResult report = gson.fromJson(reader, TestResult.class);

            if (report != null) { // Update header info
                studentNameLabel.setText(report.getStudentName());
                dateLabel.setText(report.getDate());
                scoreLabel.setText(report.getScore() + "/" + report.getTotalQuestions());

                // Populate table
                resultsTable.getItems().clear();
                resultsTable.getItems().addAll(report.getDetails());

                placeholderBox.setVisible(false); // switch view from placeholder to report
                reportContainer.setVisible(true);
            }
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Could not read file.").showAndWait();
        }
    }

    @FXML
    private void handleBack(ActionEvent event) {
        SceneNavigator.loadScene(event, "splash_menu.fxml");
    }
}