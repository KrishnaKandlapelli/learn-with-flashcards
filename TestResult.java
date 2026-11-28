import java.util.ArrayList;
import java.util.List;

// This is to represent the results of a single test session for a student.
// Using a dedicated result object allows us to easily pass this data around
// (example: to the Teacher Viewer or for file storage) without exposing the
// underlying logic of how the test was conducted.

public class TestResult {

    // Stores who took the test and when. Set once upon creation
    private String studentName;
    private String date;

    // The raw score
    private int score;
    // The total number of questions
    private int totalQuestions;

    // A list containing the specific outcome of each question.
    // We use ArrayList here for efficient addition of results as the test
    // progresses.
    private List<QuestionResult> details = new ArrayList<>();

    public TestResult(String studentName, String date) {
        this.studentName = studentName;
        this.date = date;
    }

    public void addResult(int id, String questionText, boolean correct) {
        details.add(new QuestionResult(id, questionText, correct ? "Mastered" : "Needs Practice"));
    }

    // accessor and mutator methods...
    public void setScore(int score) {
        this.score = score;
    }

    public void setTotalQuestions(int total) {
        this.totalQuestions = total;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getDate() {
        return date;
    }

    public int getScore() {
        return score;
    }

    public int getTotalQuestions() {
        return totalQuestions;
    }

    public List<QuestionResult> getDetails() {
        return details;
    }

    // data structure to hold the details of a single question's result.
    // Made it a static inner class as it's quite related to TestResult (and it only
    // exists within the context of a test result)
    // also does not need access to the outer TestResult instance's state.

    public static class QuestionResult {
        // fields are package-private or accessible via getters for simplicity
        int id;
        String question;
        String status; // "Mastered" or "Needs Practice"

        public QuestionResult(int id, String q, String s) {
            this.id = id;
            this.question = q;
            this.status = s;
        }

        public String getQuestion() {
            return question;
        }

        public String getStatus() {
            return status;
        }
    }
} // class TestResult