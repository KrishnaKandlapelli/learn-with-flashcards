public class Flashcard {
    // private attributes
    private int id;
    private String question;
    private String answer;
    private String codeSnippet;

    // constructor without parameters
    public Flashcard() {
    }

    // This constructor initialises the main object state
    public Flashcard(int id, String question, String answer, String codeSnippet) {
        this.id = id;
        this.question = question;
        this.answer = answer;
        this.codeSnippet = codeSnippet;
    }

    // accessor allows reading of data
    public int getId() {
        return id;
    }

    // mutator allows modification of data
    public void setId(int id) {
        this.id = id;
    }

    // further accessor and mutator methods...
    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public String getCodeSnippet() {
        return codeSnippet;
    }

    public void setCodeSnippet(String codeSnippet) {
        this.codeSnippet = codeSnippet;
    }

    @Override
    public String toString() {
        return "Flashcard{" + "id=" + id + ", question='" + question + '\'' + '}';
    }
} // class Flashcard