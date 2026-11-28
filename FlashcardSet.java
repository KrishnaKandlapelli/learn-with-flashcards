public class FlashcardSet {
    // private attributes
    private int id;
    private int userId;
    private String setName;

    public FlashcardSet() {
    }

    public FlashcardSet(int id, int userId, String setName) {
        this.id = id;
        this.userId = userId;
        this.setName = setName;
    }

    public FlashcardSet(int userId, String setName) {
        this.userId = userId;
        this.setName = setName;
    }

    // accessor and mutator methods...
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getSetName() {
        return setName;
    }

    public void setSetName(String setName) {
        this.setName = setName;
    }

    @Override
    public String toString() {
        return setName;
    }
}