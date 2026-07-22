# Number Guessing Game (Java Swing & Console)

A beautifully-designed, modular Java application implementing a **Number Guessing Game** as part of the Oasis Infobyte Java Development Internship (Task 2). 

The application offers two modes: a modern, premium **Swing GUI** (default) featuring a custom dark-mode theme, and a standard interactive **Console CLI** fallback.

---

## ✨ Features

- **🎮 Dual Modes**: Launches a premium Swing GUI by default, with a terminal console version accessible via a command-line flag.
- **🎨 Premium Dark Theme (GUI)**: Clean dark aesthetic with smooth rounded card panels, custom button hover transitions, and distinct typography.
- **📊 Real-time Game Stats**: Tracks active round numbers and displays a guess history log in a sidebar during play.
- **❤️ Visual Attempt Indicator**: A series of indicator lights that change color and disappear as guesses are made (warning colors appear when only 2 attempts remain).
- **⚙️ Three Difficulty Levels**:
  - **Easy**: Range `1 - 50` | `10` Attempts
  - **Medium**: Range `1 - 100` | `7` Attempts
  - **Hard**: Range `1 - 200` | `5` Attempts
- **🛑 Smart Validation**: Prevents empty input submission, floating point values, text strings, or numbers outside the selected difficulty range.
- **🏆 Multi-round Scoreboard**: Displays a summary logs window containing outcomes of all rounds played in the session (e.g., *Round X (Medium) — guessed in Y attempts*).

---

## 🚀 Running the Project

Ensure you have **Java Development Kit (JDK 8 or higher)** installed on your machine.

Open your terminal or command prompt inside the project folder:

### 1. Run in Swing GUI Mode (Default)
To launch the modern desktop card interface:
```bash
run.bat
```
*(On Linux/macOS, compile and run manually via: `javac -d bin -sourcepath src src/Main.java && java -cp bin Main`)*

### 2. Run in Console Mode (Terminal CLI)
To play the game directly inside your terminal session:
```bash
run.bat --console
```

---

## 📂 Project Structure

```
infosysInfobyteProjectjavatask2/
├── run.bat                 # Utility compilation & execution script
├── README.md               # Project documentation
├── bin/                    # Compiled class files
└── src/
    ├── Main.java           # Application entry point (handles CLI arguments & GUI launch)
    ├── game/
    │   ├── Difficulty.java # Difficulty settings (Easy, Medium, Hard)
    │   └── GameEngine.java # Holds game state, random target, guess logic, scoreboard
    └── gui/
        ├── UIStyle.java    # Color tokens, custom painted panels and buttons
        ├── GameWindow.java # Frame container with CardLayout controller
        ├── MainMenuPanel.java # Start panel for difficulty selection
        ├── GamePlayPanel.java # Game screen with input validation, guess logs, attempts dots
        └── ScorePanel.java # Round outcome screens and historical scoreboard logger
```
.\run.bat