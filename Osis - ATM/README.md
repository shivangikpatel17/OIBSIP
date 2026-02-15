# ATM Console Application (Pure Java)

This is a simple **console-based ATM application** written in **pure Java**.  
When the program starts, the user is prompted for a **User ID** and **PIN**.  
After successful login, the following operations are available:

- **1. Transaction History**
- **2. Withdraw**
- **3. Deposit**
- **4. Transfer**
- **5. Quit**

The project is intentionally small and easy to understand for learning purposes.

## Project Structure

- **`pom.xml`**: Maven configuration (builds a runnable JAR, no external dependencies).
- **`src/main/java/com/atm/Main.java`**: Application entry point.
- **`src/main/java/com/atm/ATM.java`**: Handles login, menu, and user interaction.
- **`src/main/java/com/atm/User.java`**: Represents a user with ID and PIN.
- **`src/main/java/com/atm/Account.java`**: Represents a bank account with balance and transaction history.
- **`src/main/java/com/atm/Transaction.java`**: Represents a single transaction record.

## Requirements

- **Java JDK 8+** (any newer version is fine)
- **Maven 3+** (for building via `pom.xml`)

## How to Build

From the project root (`e:\Projects\Osis - ATM`), run:

```bash
mvn clean package
```

This will produce a JAR file in the `target` directory, for example:

```text
target/atm-console-app-1.0.0.jar
```

## How to Run

From the project root after building:

```bash
java -jar target/atm-console-app-1.0.0.jar
```

You will see prompts similar to:

```text
===== Welcome to the ATM =====
Enter user ID: 
Enter PIN: 
```

### Demo Credentials

For the demo implementation, a **single user** is pre-configured:

- **User ID**: `user1`
- **PIN**: `1234`

Initial account balance is set in `Account.java` (default: 1000.00 units).

## Notes

- This is a **console-only** application (no GUI, no database).
- All data is **in-memory only** and is reset each time you run the program.
- You can extend this project with additional features (multiple users, file/database storage, etc.) as exercises.

