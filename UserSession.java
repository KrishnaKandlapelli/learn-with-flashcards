// Manages the currently logged-in user's state across the application.
public class UserSession {

    private static UserSession instance;
    // The single instance of this class that exists in the application.

    // attributes
    private int userId;
    private String firstName;
    private String lastName;

    private UserSession() {
        this.userId = -1; // Default to invalid/logged out state
    }

    // Creates the instance if it doesn't exist (Lazy Initialisation).
    // returns the The single global UserSession instance.
    public static UserSession getInstance() {
        if (instance == null) {
            instance = new UserSession();
        }
        return instance;
    }
    // accessor and mutator methods...

    // Logs a student in by setting the session data.
    public void setStudent(int id, String first, String last) {
        this.userId = id;
        this.firstName = first;
        this.lastName = last;
    }

    public int getUserId() {
        return userId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    // checks if a user is currently logged in.
    public boolean isLoggedIn() {
        return userId != -1 && firstName != null;
    }

    // clears the current session data, effectively logging the user out.
    public void logout() {
        this.userId = -1;
        this.firstName = null;
        this.lastName = null;
    }
}