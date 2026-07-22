package gui;

import game.Difficulty;
import game.GameEngine;
import java.awt.CardLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class GameWindow extends JFrame {
    private final GameEngine engine;
    private final CardLayout cardLayout;
    private final JPanel containerPanel;

    private MainMenuPanel mainMenuPanel;
    private GamePlayPanel gamePlayPanel;
    private ScorePanel scorePanel;

    public GameWindow(GameEngine engine) {
        this.engine = engine;
        this.cardLayout = new CardLayout();
        this.containerPanel = new JPanel(cardLayout);

        setTitle("Number Guessing Game");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(550, 650);
        setResizable(false);
        setLocationRelativeTo(null);

        initPanels();

        add(containerPanel);
    }

    private void initPanels() {
        mainMenuPanel = new MainMenuPanel(this);
        gamePlayPanel = new GamePlayPanel(this);
        scorePanel = new ScorePanel(this);

        containerPanel.add(mainMenuPanel, "MENU");
        containerPanel.add(gamePlayPanel, "PLAY");
        containerPanel.add(scorePanel, "SCORE");

        cardLayout.show(containerPanel, "MENU");
    }

    public GameEngine getEngine() {
        return engine;
    }

    public void showMenu() {
        mainMenuPanel.refresh();
        cardLayout.show(containerPanel, "MENU");
    }

    public void startGame(Difficulty diff) {
        engine.resetGame(diff);
        gamePlayPanel.startNewGame();
        cardLayout.show(containerPanel, "PLAY");
    }

    public void showScores(boolean won, String message) {
        scorePanel.displayResults(won, message);
        cardLayout.show(containerPanel, "SCORE");
    }
}
