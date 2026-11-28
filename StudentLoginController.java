import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StudentLoginController {

    @FXML
    private TextField firstNameField;
    @FXML
    private TextField lastNameField;
    @FXML
    private Label errorLabel;

    @FXML
    private void handleLogin(ActionEvent event) {
        String first = firstNameField.getText().trim();
        String last = lastNameField.getText().trim();

        if (first.isEmpty() || last.isEmpty()) {
            errorLabel.setText("Please enter both first and last name."); // validation
            errorLabel.setVisible(true);
            return;
        }

        // Check for special characters using Regex (Pattern and Matcher)
        // uses the java.util.regex.Pattern and Matcher classes.
        // Sourced from:
        // https://www.geeksforgeeks.org/java/java-program-to-check-whether-the-string-consists-of-special-characters/
        Pattern p = Pattern.compile("[^a-zA-Z\\s\\-']", Pattern.CASE_INSENSITIVE);

        Matcher mFirst = p.matcher(first);
        Matcher mLast = p.matcher(last);

        // find() checks if the pattern matches any part of the string
        if (mFirst.find() || mLast.find()) {
            errorLabel.setText("Names cannot contain special characters or numbers.");
            errorLabel.setVisible(true);
            return;
        }

        // Validation for length check (Max 50 char)
        if (first.length() > 50 || last.length() > 50) {
            errorLabel.setText("Name is too long (Max 50 chars).");
            errorLabel.setVisible(true);
            return;
        }

        UserSession.getInstance().setStudent(1, first, last);
        // setting a default ID (1) for now...
        SceneNavigator.loadScene(event, "student_dash.fxml");
    }

    @FXML
    // handles buttons
    private void handleBack(ActionEvent event) {
        SceneNavigator.loadScene(event, "splash_menu.fxml");
    }
}