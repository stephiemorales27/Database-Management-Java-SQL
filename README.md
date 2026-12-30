
# Database Management with Java and SQL

**The problem:** Most real applications are only as useful as the data behind them. A Java program that cannot talk to a database safely, keep its structure organized, and show the data to a person is not much use.

**What this repository shows:** Seven small applications, each solving one concrete data problem with Java and MySQL: connecting through JDBC, building and changing a schema, saving data without opening security holes, keeping database code organized, and showing live data in a desktop window.

> **Note on attribution.** These are structured course exercises built from instructor templates and lab instructions. My contribution is implementing the JDBC connectivity, SQL logic and Java classes, testing the behavior, and documenting the code. This repository is a record of applied learning, not production software.

## The problems, and how each project solves one

### 1. "How do I show database data to a non-technical user?"
**`FullyFunctioning`** (JavaFX): a customer manager with a table and a form.
- Users add, view, edit and delete customers without writing any SQL (full CRUD).
- Every change goes through `PreparedStatement`, so what the user types can never alter the SQL itself.
- Skills: JavaFX `TableView`, forms and event handlers connected to a live MySQL database.

**`Library404-Explorer`** (JavaFX): a library viewer.
- One button loads the books from MySQL into a table.
- Data model (`Book`), data access (`DatabaseHandler`) and interface (`LibraryApp`) are separate classes, so each can change without breaking the others.

### 2. "How do I save user input safely?"
**`clicknbuy-user-registration`**: user registration for an online shop.
- Writing user input straight into a SQL string allows SQL injection. This project uses parameterized `INSERT` queries with `PreparedStatement` instead.
- Database code lives in its own `UserDAO` class (the DAO pattern), apart from the program logic and the `User` model.
- Includes the SQL schema and JUnit tests.

**`clicknbuy-user-registration execute queries database`**: the same project in its final form.
- Same classes and the same parameterized `INSERT`, reorganized into the standard Maven layout (`src/main`, `src/test`, `src/resources`) so it compiles with `mvn compile`.
- Connection settings (`DB_URL`, `DB_USER`, `DB_PASSWORD`) are read from environment variables instead of being written in `UserDAO`.

| | `clicknbuy-user-registration` | `clicknbuy-user-registration execute queries database` |
|---|---|---|
| Role | First version, as completed in the lab | Final version, cleaned up |
| Folder layout | `main/`, `test/`, `resources/` | Standard Maven `src/` layout |
| Database credentials | Defined in `UserDAO` | Read from environment variables |

### 3. "How do I get data out of a database and into usable objects?"
**`coffee-order-database`**: a coffee order lookup.
- A dedicated `ConnectionHelper` class handles the JDBC connection (`MysqlDataSource`).
- `SELECT` results are read from the `ResultSet` and mapped into a `Customer` model.
- Customers are displayed through an interactive console menu.

### 4. "How do I create and manage a database from code?"
**`Banking Database`**: customer accounts for a bank.
- The program creates the database and tables itself, then creates, updates, deletes and lists customer accounts.

**`Car Rental Database Management`**: cars and customers for a rental business.
- Creates the schema, adds cars and customers, updates records, and lists each car with its rental status.

### 5. "What happens when requirements change?"
**`BookStore Database Manager`**: schema management for a bookstore.
- Creates and then modifies the structure with DDL (`CREATE DATABASE`, `CREATE TABLE`, `ALTER TABLE`): adding, modifying and dropping columns as needs change.
- Practices `LEFT JOIN` queries on the Chinook sample database.
- Handles `SQLException` so connection problems produce clear errors instead of crashes.

## Skills demonstrated

| Area | Details |
|---|---|
| Database connectivity | JDBC, `DriverManager`, `MysqlDataSource`, `ResultSet` |
| SQL | DDL (`CREATE`, `ALTER`), DML (`INSERT`, `UPDATE`, `DELETE`, `SELECT`), `LEFT JOIN` |
| Secure data handling | Parameterized queries with `PreparedStatement` |
| Code organization | DAO pattern, model / data access / interface separation |
| Desktop interfaces | JavaFX: `TableView`, forms, buttons, event handlers |
| Quality | JUnit tests, exception handling, Maven |

## Technologies

Java · JDBC · MySQL · SQL · JavaFX · Maven · JUnit

## How to run

**Requirements:** JDK 11+ (17+ recommended for JavaFX), Maven 3.8+, MySQL 8.

1. Create the database by running the project's `.sql` script in MySQL.
2. Set your credentials as environment variables so nothing private is written in the code:

   ```bash
   # Linux / macOS
   export DB_USER=root
   export DB_PASSWORD=your_password

   # Windows (PowerShell)
   $env:DB_USER = "root"
   $env:DB_PASSWORD = "your_password"
   ```

3. From the project folder:

   ```bash
   mvn clean compile
   mvn test                  # projects with tests
   mvn clean javafx:run      # JavaFX projects
   ```

## Security notes
- All data changes use `PreparedStatement` with placeholders.
- `.gitignore` excludes build output, IDE settings, `*.session.sql` files and `.env` files.

## Author

Stephanie Morales Villalobos · [LinkedIn](https://www.linkedin.com/in/smoralesvillalobos) · [GitHub](https://github.com/stephiemorales27)
