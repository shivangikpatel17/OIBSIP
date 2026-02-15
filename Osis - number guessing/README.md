# Guess the Number (Java)

A fun and easy Java project where the computer generates a random number and you keep guessing until you get it right.

## Features

- Random number generated in a range (default: **1 to 100**)
- User input in a **dialog box** (Swing `JOptionPane`)
  - Automatically falls back to console if running headless
- “Higher / Lower / Correct” feedback
- **Limited attempts** per round (default: **7**)
- **Multiple rounds** (default: **3**)
- **Score system**: more points for fewer attempts

## Project Structure

```
src/
  com/osis/numberguessing/
    Main.java
    GameConfig.java
    GameIO.java
    NumberGuessingGame.java
    ScoreBoard.java
```

## Open in NetBeans

1. In NetBeans: **File → Open Project…**
2. Browse to `e:\Projects\Osis - number guessing` and select the **folder** (the one that contains `build.xml` and `nbproject`).
3. Click **Open Project**. The project should appear in the Projects window.
4. To run: right‑click the project → **Run**, or press **F6**.

## How to Run (Windows PowerShell)

### 0) Install Java (JDK)

You need a **JDK** installed (not just a JRE). After installing, these commands should work:

- `java -version`
- `javac -version`

If they don’t, add your JDK `bin` folder to your Windows **PATH**.

From the project root:

```powershell
mkdir out -ea 0
javac -d out (Get-ChildItem -Recurse -Filter *.java src | ForEach-Object FullName)
java -cp out com.osis.numberguessing.Main
```

## Config (range / rounds / attempts)

Edit defaults in `src/com/osis/numberguessing/GameConfig.java`:

- `minNumber` / `maxNumber`
- `maxAttemptsPerRound`
- `totalRounds`

