import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class SplashController {

    @FXML
    private Label modeLabel;

    @FXML
    // uses scene navigator to load the appropriate scene for each button
    private void handleStudentMode(ActionEvent event) {
        if (UserSession.getInstance().isLoggedIn()) {
            SceneNavigator.loadScene(event, "student_dash.fxml"); // dashboard if user logged in.
        } else {
            SceneNavigator.loadScene(event, "student_login.fxml"); // else login page.
        }
    }

    @FXML
    private void handleTeacherMode(ActionEvent event) {
        SceneNavigator.loadScene(event, "teacher_viewer.fxml");
    }
}