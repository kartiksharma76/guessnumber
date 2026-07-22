package game;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GameEngine {
    private Difficulty difficulty;
    private int targetNumber;
    private int attemptsRemaining;
    private int attemptsTaken;
    private boolean isGameOver;
    private boolean isWon;
    private List<Integer> guessHistory;
    
    // Stats across multiple rounds
    private int currentRoundNumber = 1;
    private final List<String> roundSummaries = new ArrayList<>();

    public GameEngine() {
        resetGame(Difficulty.MEDIUM);
    }

    public void resetGame(Difficulty difficulty) {
        this.difficulty = difficulty;
        this.attemptsRemaining = difficulty.getMaxAttempts();
        this.attemptsTaken = 0;
        this.isGameOver = false;
        this.isWon = false;
        this.guessHistory = new ArrayList<>();
        
        Random rand = new Random();
        this.targetNumber = rand.nextInt(difficulty.getMax() - difficulty.getMin() + 1) + difficulty.getMin();
    }

    public void nextRound() {
        currentRoundNumber++;
    }
    
    public void resetAllStats() {
        currentRoundNumber = 1;
        roundSummaries.clear();
    }

    public GuessResult makeGuess(int guess) {
        if (isGameOver) {
            return new GuessResult("Game is already over!", false);
        }

        guessHistory.add(guess);
        attemptsTaken++;
        attemptsRemaining--;

        if (guess == targetNumber) {
            isWon = true;
            isGameOver = true;
            String summary = "Round " + currentRoundNumber + " (" + difficulty.getName() + ") — guessed in " + attemptsTaken + " attempt" + (attemptsTaken > 1 ? "s" : "");
            roundSummaries.add(summary);
            return new GuessResult("Correct!", true);
        }

        if (attemptsRemaining <= 0) {
            isGameOver = true;
            String summary = "Round " + currentRoundNumber + " (" + difficulty.getName() + ") — failed (target was " + targetNumber + ")";
            roundSummaries.add(summary);
            return new GuessResult("You Lost!", false);
        }

        if (guess > targetNumber) {
            return new GuessResult("Too High!", false);
        } else {
            return new GuessResult("Too Low!", false);
        }
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public int getTargetNumber() {
        return targetNumber;
    }

    public int getAttemptsRemaining() {
        return attemptsRemaining;
    }

    public int getAttemptsTaken() {
        return attemptsTaken;
    }

    public boolean isGameOver() {
        return isGameOver;
    }

    public boolean isWon() {
        return isWon;
    }

    public List<Integer> getGuessHistory() {
        return guessHistory;
    }

    public int getCurrentRoundNumber() {
        return currentRoundNumber;
    }

    public List<String> getRoundSummaries() {
        return roundSummaries;
    }

    public static class GuessResult {
        private final String message;
        private final boolean isCorrect;

        public GuessResult(String message, boolean isCorrect) {
            this.message = message;
            this.isCorrect = isCorrect;
        }

        public String getMessage() {
            return message;
        }

        public boolean isCorrect() {
            return isCorrect;
        }
    }
}
