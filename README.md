# Smart Study Planner (Java Full-Stack Project)

A beginner-friendly study task manager built with Java 17, Spring Boot, Spring MVC, Spring Data JPA, Thymeleaf, and H2.

## Features
- Add study tasks with subject and due date
- View pending/completed task counts
- Mark tasks complete or undo completion
- Delete tasks
- Generate a simple study plan using the built-in offline Study Coach
- Persistent local H2 database

## Requirements
- Java 17 or newer
- Maven 3.6+ (or use the Maven wrapper in your IDE if available)
- Internet access on first run so Maven can download dependencies

## Run
1. Extract the ZIP.
2. Open the `SmartStudyPlanner` folder in IntelliJ IDEA or VS Code.
3. Run `mvn spring-boot:run` in the project terminal.
4. Open http://localhost:8080

The H2 database is stored locally in the `data` folder. H2 console: http://localhost:8080/h2-console
- JDBC URL: `jdbc:h2:file:./data/studyplanner`
- User: `sa`
- Password: (leave blank)

## Important
The Study Coach currently uses a deterministic offline template, not a live AI model. This keeps the project runnable without API keys. For a real AI integration, connect a provider API from the backend, store the key in an environment variable, validate input, and handle API failures.

## Suggested learning order
1. Understand `Task.java` (entity and fields).
2. Understand `TaskRepository.java` (database operations).
3. Trace each route in `TaskController.java`.
4. Run the app and test add/complete/delete.
5. Inspect the H2 database and explain how JPA maps Java objects to rows.
6. Improve the UI and add edit/search/filter features.

## Resume note
Only list features you have personally run, understood, and can explain in an interview. Be prepared to explain MVC, REST vs server-rendered routes, JPA, CRUD, validation, and database persistence.
