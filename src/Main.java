import game.Difficulty;
import game.GameEngine;
import gui.GameWindow;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        GameEngine engine = new GameEngine();
        
        // Check for --console flag
        boolean isConsole = false;
        for (String arg : args) {
            if (arg.equalsIgnoreCase("--console")) {
                isConsole = true;
                break;
            }
        }
        
        if (isConsole) {
            runConsoleGame(engine);
        } else {
            // Launch beautiful Swing GUI
            javax.swing.SwingUtilities.invokeLater(() -> {
                GameWindow window = new GameWindow(engine);
                window.setVisible(true);
            });
        }
    }

    private static void runConsoleGame(GameEngine engine) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=========================================");
        System.out.println("      NUMBER GUESSING GAME (CONSOLE)     ");
        System.out.println("=========================================");
        
        boolean running = true;
        while (running) {
            System.out.println("\nSelect Difficulty Level:");
            System.out.println("1. Easy (Range: 1-50, 10 attempts)");
            System.out.println("2. Medium (Range: 1-100, 7 attempts)");
            System.out.println("3. Hard (Range: 1-200, 5 attempts)");
            System.out.print("Enter choice (1-3): ");
            
            Difficulty difficulty = Difficulty.MEDIUM;
            String choice = scanner.nextLine().trim();
            if (choice.equals("1")) {
                difficulty = Difficulty.EASY;
            } else if (choice.equals("2")) {
                difficulty = Difficulty.MEDIUM;
            } else if (choice.equals("3")) {
                difficulty = Difficulty.HARD;
            } else {
                System.out.println("Invalid choice. Defaulting to Medium.");
            }

            engine.resetGame(difficulty);
            System.out.println("\n--- Round " + engine.getCurrentRoundNumber() + " Started! ---");
            System.out.println("I've chosen a number between " + difficulty.getMin() + " and " + difficulty.getMax() + ".");
            System.out.println("You have " + difficulty.getMaxAttempts() + " attempts to guess it.");

            while (!engine.isGameOver()) {
                System.out.print("\nAttempts remaining: " + engine.getAttemptsRemaining() + ". Enter your guess: ");
                String guessInput = scanner.nextLine().trim();
                int guess;
                try {
                    guess = Integer.parseInt(guessInput);
                } catch (NumberFormatException e) {
                    System.out.println("Please enter a valid integer!");
                    continue;
                }

                if (guess < difficulty.getMin() || guess > difficulty.getMax()) {
                    System.out.println("Please guess within bounds: " + difficulty.getMin() + " to " + difficulty.getMax() + ".");
                    continue;
                }

                GameEngine.GuessResult result = engine.makeGuess(guess);
                System.out.println("Result: " + result.getMessage());
            }

            if (engine.isWon()) {
                System.out.println("\nCongratulations! You won!");
            } else {
                System.out.println("\nGame Over! The target number was: " + engine.getTargetNumber());
            }

            // Print scoreboard
            System.out.println("\n====== CURRENT SCOREBOARD ======");
            for (String summary : engine.getRoundSummaries()) {
                System.out.println("- " + summary);
            }
            System.out.println("=================================");

            System.out.print("\nDo you want to play again? (y/n): ");
            String playAgain = scanner.nextLine().trim().toLowerCase();
            if (playAgain.startsWith("y")) {
                engine.nextRound();
            } else {
                running = false;
            }
        }

        System.out.println("\nThanks for playing! Final Scoreboard:");
        for (String summary : engine.getRoundSummaries()) {
            System.out.println("- " + summary);
        }
        System.out.println("Goodbye!");
        scanner.close();
    }
}
