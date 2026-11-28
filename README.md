# JavaFlash

JavaFlash is a JavaFX desktop application for creating, practicing, and assessing Java flashcards. It provides a student workspace for managing sets and taking tests, plus a teacher-style report viewer that opens exported student results.

<p align="center">
  <img src="JavaLogo.png" alt="JavaFlash logo" width="120">
</p>

## Table of Contents

- [Features](#features)
- [Application Flow](#application-flow)
- [Technology Stack](#technology-stack)
- [Project Structure](#project-structure)
- [Requirements](#requirements)
- [Database Setup](#database-setup)
- [Environment Configuration](#environment-configuration)
- [Running the Application](#running-the-application)
- [Using JavaFlash](#using-javaflash)
- [.fcard File Format](#fcard-file-format)
- [Data Model](#data-model)
- [Architecture](#architecture)
- [Configuration Notes](#configuration-notes)
- [Troubleshooting](#troubleshooting)
- [Development](#development)
- [Current Limitations](#current-limitations)
- [License](#license)

## Features

### Flashcard study sets

- Create and delete named study sets
- Add Java questions, answers, and optional code snippets
- Review cards in the set with previous, next, and flip controls
- Load an existing card into the editor and save changes
- Delete individual flashcards
- View set and card totals on the student dashboard
- Export sets and import them on another installation

### Test modes

- Start a quick test with up to 10 random cards
- Combine multiple sets and shuffle the questions
- Limit a custom test to a selected number of questions
- Reveal the answer before marking a card as mastered or needing practice
- Track live test progress
- Export a timestamped test report for a teacher

### Code formatting

- Format Java code snippets using Google Java Format
- Preserve the original snippet when formatting is not possible
- Display snippets in a separate code panel

### Teacher report viewer

- Open a student report from a `.fcard` file
- Display the student name, date, final score, and question breakdown
- Highlight mastered questions in green and questions needing practice in red

## Application Flow

```text
Splash screen
├── Student
│   ├── Login (name entry)
│   └── Student dashboard
│       ├── Flashcard studio
│       │   ├── Create/delete sets
│       │   ├── Add/edit/delete cards
│       │   ├── Practice cards
│       │   └── Import/export sets
│       ├── Test setup
│       │   └── Test session
│       └── Quick start
│           └── Random test session
└── Teacher
    └── Load and review a student report
```

The window title is **JavaFlash**. The application starts at `splash_menu.fxml` and uses the same window and minimum dimensions (900 x 600) while navigating between scenes.

## Technology Stack

| Component       | Technology                              |
| --------------- | --------------------------------------- |
| Language        | Java                                    |
| Desktop UI      | JavaFX / FXML                           |
| Styling         | CSS                                     |
| Database        | MySQL                                   |
| JDBC            | MySQL Connector/J                       |
| JSON            | Google Gson                             |
| Java formatting | Google Java Format                      |
| IDE             | Visual Studio Code with Java extensions |

## Project Structure

```text
.
├── Main.java                       # JavaFX application entry point
├── SceneNavigator.java             # Shared FXML scene navigation
├── UserSession.java                # In-memory logged-in student state
├── DataManager.java                # MySQL CRUD and JSON import/export
├── Flashcard.java                  # Flashcard data model
├── FlashcardSet.java               # Study-set data model
├── TestResult.java                 # Test report data model
├── CodeFormatter.java              # Google Java Format integration
├── StudentLoginController.java     # Student name entry and validation
├── StudentDashboardController.java # Dashboard, quick start, navigation
├── FlashcardEditorController.java  # Set and flashcard management
├── TestSetupController.java        # Set selection and test configuration
├── TestSessionController.java      # Test-taking and report export
├── TeacherViewerController.java    # Report loading and display
├── SplashController.java           # Student/teacher mode selection
├── *.fxml                          # JavaFX user-interface layouts
├── app.css                         # Shared application styles
├── JavaLogo.png                    # Application logo
├── .env                            # Local database credentials (not committed)
└── .vscode/
    ├── launch.json                 # VS Code Java launch configuration
    └── settings.json               # Java project library configuration
```

## Requirements

- JDK 21 or newer
- JavaFX SDK matching the JDK and local platform
- MySQL 8.0 or compatible
- MySQL Connector/J JDBC driver
- Google Gson
- Google Java Format
- Visual Studio Code with:
  - Extension Pack for Java
  - JavaFX support or a compatible Java launch/debug setup

The repository is configured for JavaFX 27.0.1.1 in `.vscode/settings.json`. JavaFX and supporting libraries are currently referenced from external directories outside the source tree. Update the VS Code library and launch settings to match your local installation.

## Database Setup

JavaFlash expects the following relational tables. This can be imported using the following SQL script:
flashcards_setup.sql

### `tblFlashcard`

| Column         | Type                  | Purpose              |
| -------------- | --------------------- | -------------------- |
| `id`           | Integer / primary key | Flashcard identifier |
| `question`     | Text / varchar        | Question text        |
| `answer`       | Text / varchar        | Answer text          |
| `code_snippet` | Text / varchar        | Optional Java source |

### `tblStudySets`

| Column     | Type                  | Purpose              |
| ---------- | --------------------- | -------------------- |
| `id`       | Integer / primary key | Study-set identifier |
| `user_id`  | Integer               | Owner identifier     |
| `set_name` | Varchar               | Display name         |

### `tblSetContents`

| Column         | Type    | Purpose               |
| -------------- | ------- | --------------------- |
| `set_id`       | Integer | Study-set foreign key |
| `flashcard_id` | Integer | Flashcard foreign key |

For example, a minimal schema can be created as:

```sql
CREATE TABLE tblFlashcard (
    id INT AUTO_INCREMENT PRIMARY KEY,
    question VARCHAR(255) NOT NULL,
    answer VARCHAR(255) NOT NULL,
    code_snippet TEXT
);

CREATE TABLE tblStudySets (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    set_name VARCHAR(255) NOT NULL
);

CREATE TABLE tblSetContents (
    set_id INT NOT NULL,
    flashcard_id INT NOT NULL,
    PRIMARY KEY (set_id, flashcard_id)
);
```

The sample statement should be adjusted for your MySQL version and foreign-key strategy. Existing database objects must provide the exact column names used by `DataManager.java`.

## Environment Configuration

Create a `.env` file in the application working directory:

```dotenv
DB_URL=jdbc:mysql://localhost:3306/javaflash
DB_USER=your_mysql_user
DB_PASSWORD=your_mysql_password
```

`DataManager` loads this file once in a static initializer and reads:

- `DB_URL`: JDBC MySQL connection URL
- `DB_USER`: database username
- `DB_PASSWORD`: database password

Do not commit `.env`. The repository `.gitignore` excludes `.env` and `.env.*` while permitting a future `.env.example`.

The application reads `.env` relative to the process working directory, not necessarily relative to `Main.java`. Run the application from the project directory or ensure the working directory contains `.env`.

## Running the Application

There is no Maven or Gradle build file in the repository. JavaFlash can currently be run from VS Code or directly with Java after compiling it and supplying all required JARs.

### Recommended: VS Code

1. Install JDK 21 or newer and the Java extension pack.
2. Install JavaFX SDK 27.0.1.1 or update the launch configuration to the SDK you installed.
3. Place the JavaFX, MySQL, Gson, and Google Java Format JAR files somewhere accessible.
4. Update `.vscode/settings.json` and `.vscode/launch.json` for your local library paths.
5. Create `.env` and configure MySQL.
6. Open the project folder in VS Code.
7. Run the **Launch Main** configuration.

The launch configuration includes the JavaFX controls and FXML modules and may need to be adjusted for a different JavaFX SDK or operating system.

### Command-line compilation

From the project directory, use a command similar to:

```bash
javac \
  --module-path /path/to/javafx/lib \
  --add-modules javafx.controls,javafx.fxml \
  -cp "/path/to/gson.jar:/path/to/mysql-connector.jar:/path/to/google-java-format.jar" \
  *.java
```

Then run:

```bash
java \
  --module-path /path/to/javafx/lib \
  --add-modules javafx.controls,javafx.fxml \
  -cp ".:/path/to/gson.jar:/path/to/mysql-connector.jar:/path/to/google-java-format.jar" \
  Main
```

On Windows, separate classpath entries with `;` instead of `:`. JavaFX native libraries must match the operating system and architecture of the JDK.

## Using JavaFlash

### Student login

Enter a first name and last name. Names may contain letters, spaces, hyphens, and apostrophes. The login does not currently verify credentials against MySQL; it initializes an in-memory student session.

### Dashboard

The dashboard shows:

- Welcome name
- Number of study sets for the current student
- Total cards across those sets
- Quick Start
- Practice / flashcard studio
- Custom test setup
- Logout

### Study sets and cards

1. Enter a set name and use `+` to create it.
2. Select the set from the left-hand list.
3. Enter a question and answer.
4. Optionally enter a Java code snippet.
5. Use **Add Card** to save it.
6. Use **Load Current** to edit the displayed card, then **Save Edit**.
7. Use previous and next controls to navigate the set.
8. Use **Flip Card** to reveal or hide the answer.

Deleting a set removes the set, its set-card links, and the cards it contains. Deleting a card removes it from set links and from the flashcard table.

### Tests

- **Quick Start** retrieves 10 random cards.
- **Configure Test** retrieves cards from each selected set, combines them, and shuffles them.
- Enter a positive question limit to use only part of the shuffled deck; leave it empty to use all cards.
- Flip a card to reveal the answer.
- Choose **I Knew It** or **Needs Practice** to record the result.
- At completion, save the report as a `.fcard` JSON file or return to the dashboard.

### Teacher report viewer

Select **Teacher** on the splash screen, then load a student `.fcard` report. The report view shows summary information and a table of each question with either `Mastered` or `Needs Practice`.

## .fcard File Format

JavaFlash uses `.fcard` for two JSON document types:

1. Exported flashcard sets
2. Exported test reports

An exported set has this shape:

```json
{
  "name": "Java Basics",
  "cards": [
    {
      "id": 0,
      "question": "What is a Java variable?",
      "answer": "A named memory location that stores a value.",
      "codeSnippet": ""
    }
  ]
}
```

When imported, card IDs are reset and new database records are created. The set name is changed to `<original name> (Imported)`.

A test report has this shape:

```json
{
  "studentName": "Ada Lovelace",
  "date": "2026-11-28 15:47",
  "score": 8,
  "totalQuestions": 10,
  "details": [
    {
      "id": 42,
      "question": "What is a Java variable?",
      "status": "Mastered"
    }
  ]
}
```

These files are ordinary JSON and can be inspected or shared, but are not encrypted. The `.fcard` extension is an application convention rather than a binary file format.

## Data Model

```text
UserSession
└── current in-memory student (ID, first name, last name)

FlashcardSet
└── id, userId, setName

Flashcard
└── id, question, answer, codeSnippet

TestResult
├── studentName, date, score, totalQuestions
└── details[]
    └── QuestionResult
        └── id, question, status
```

JDBC operations use prepared statements and transactions for multi-table set and flashcard deletion and set creation. JSON import and export is handled by Google Gson.

## Architecture

- `Main.java` initializes JavaFX and loads the splash screen.
- FXML files declare UI structure and bind controls to controller methods.
- `SceneNavigator` swaps the active FXML root without replacing the stage.
- Controllers handle UI events and coordinate application behavior.
- `DataManager` encapsulates database and file operations.
- `UserSession` is a singleton that preserves the current student across scene changes.
- `TestResult` and `QuestionResult` describe exported test outcomes.

This is a small MVC-style desktop application: FXML provides the view, Java controllers act as application coordinators, and model classes plus `DataManager` represent and persist application data.

## Configuration Notes

Before launching:

- Copy and configure `.env`.
- Create or verify the three MySQL tables.
- Verify the JDBC URL database name.
- Configure JavaFX and Java library paths in `.vscode/settings.json`.
- Update `vmArgs` in `.vscode/launch.json` if JavaFX is installed elsewhere.
- Run from a working directory that contains `.env`.

Prepared statements are used for SQL parameters. Database and file I/O errors are logged to the console or displayed as alerts where the UI has a corresponding handler.

## Troubleshooting

### Database connection fails

- Confirm MySQL is running.
- Verify `DB_URL`, `DB_USER`, and `DB_PASSWORD`.
- Confirm the database and tables exist.
- Confirm MySQL Connector/J is on the classpath.
- Run the application with the project directory as the working directory so `.env` is found.

### `.env` values are not loaded

Check that `.env` contains no extra export prefix and is located in the launch working directory:

```text
DB_URL=...
DB_USER=...
DB_PASSWORD=...
```

### JavaFX classes cannot be resolved or launch

- Add `javafx.controls` and `javafx.fxml` to modules.
- Set `--module-path` to the JavaFX `lib` directory.
- Confirm JavaFX SDK architecture matches the JDK and operating system.
- Update the absolute JAR paths in `.vscode/settings.json`.

### Gson or Google Java Format is missing

Add both JARs to the VS Code referenced libraries or to the command-line classpath:

- Gson
- Google Java Format and its dependencies
- MySQL Connector/J

### An exported report cannot be opened

Confirm the file was produced by JavaFlash test export and contains valid JSON. The teacher viewer expects `studentName`, `date`, `score`, `totalQuestions`, and `details` fields.

## Development

When adding a screen:

1. Create or update the FXML layout.
2. Create or update the matching controller.
3. Set `fx:controller` in the FXML.
4. Use `SceneNavigator.loadScene(...)` or FXMLLoader for flows that pass session data.
5. Add reusable database operations to `DataManager`.
6. Keep FXML resource names consistent with Java class-resource loading.

When changing database columns:

1. Update the SQL in `DataManager`.
2. Update the matching Java model and result mapping.
3. Update this README and any database migration instructions.

## Current Limitations

- Student login uses name entry and a fixed user ID (`1`); it is not a credential-based authentication system.
- There is no migration or schema creation script in the repository.
- There is no Maven or Gradle build descriptor.
- The VS Code configuration contains machine-specific absolute library paths.
- Database usernames, passwords, and schema names must be configured manually.
- Set and report `.fcard` files share the same extension but use different JSON structures.
- Card question and answer fields are limited to fewer than 200 characters in the editor, with the database schema also requiring compatible column lengths.
- Test reports remain local JSON files; they are not stored in MySQL.
- Deleting a set deletes its cards. Cards are treated as belonging to the set rather than as reusable independent library cards.

## License

No license is currently specified for this project. All rights remain with the repository owner unless a license is added.
