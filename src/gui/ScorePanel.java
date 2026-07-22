package gui;

import game.Difficulty;
import game.GameEngine;
import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class ScorePanel extends JPanel {
    private final GameWindow window;
    private final JLabel statusLabel;
    private final JLabel detailsLabel;
    private final DefaultListModel<String> summariesListModel;

    public ScorePanel(GameWindow window) {
        this.window = window;
        setBackground(UIStyle.COLOR_BG);
        setLayout(new BorderLayout(20, 20));
        setBorder(new EmptyBorder(40, 40, 40, 40));

        // Result Status Panel
        JPanel statusPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        statusPanel.setOpaque(false);

        statusLabel = new JLabel("VICTORY!", JLabel.CENTER);
        statusLabel.setFont(new Font("Segoe UI", Font.BOLD, 36));
        statusLabel.setForeground(UIStyle.COLOR_TEAL);

        detailsLabel = new JLabel("You guessed the number in 5 attempts.", JLabel.CENTER);
        detailsLabel.setFont(UIStyle.FONT_BODY);
        detailsLabel.setForeground(UIStyle.COLOR_TEXT_MID);

        statusPanel.add(statusLabel);
        statusPanel.add(detailsLabel);
        add(statusPanel, BorderLayout.NORTH);

        // Center Panel: Summary list across multiple rounds
        UIStyle.RoundedPanel summaryContainer = new UIStyle.RoundedPanel(20, UIStyle.COLOR_CARD);
        summaryContainer.setLayout(new BorderLayout());
        summaryContainer.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel historyTitle = new JLabel("ROUND HISTORY & SCOREBOARD", JLabel.CENTER);
        historyTitle.setFont(new Font("Segoe UI", Font.BOLD, 12));
        historyTitle.setForeground(UIStyle.COLOR_TEXT_LOW);
        historyTitle.setBorder(new EmptyBorder(0, 0, 15, 0));
        summaryContainer.add(historyTitle, BorderLayout.NORTH);

        summariesListModel = new DefaultListModel<>();
        JList<String> summariesList = new JList<>(summariesListModel);
        summariesList.setBackground(UIStyle.COLOR_CARD);
        summariesList.setForeground(UIStyle.COLOR_TEXT_MID);
        summariesList.setFont(UIStyle.FONT_BODY);
        summariesList.setSelectionBackground(UIStyle.COLOR_CARD);
        summariesList.setSelectionForeground(UIStyle.COLOR_TEXT_HIGH);

        JScrollPane scrollPane = new JScrollPane(summariesList);
        scrollPane.setBorder(null);
        scrollPane.getViewport().setBackground(UIStyle.COLOR_CARD);
        summaryContainer.add(scrollPane, BorderLayout.CENTER);

        add(summaryContainer, BorderLayout.CENTER);

        // Bottom Controls
        JPanel btnPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        btnPanel.setOpaque(false);
        btnPanel.setPreferredSize(new Dimension(0, 48));

        UIStyle.StyledButton menuBtn = new UIStyle.StyledButton("MAIN MENU", UIStyle.COLOR_CARD);
        menuBtn.setForeground(UIStyle.COLOR_TEXT_MID);
        menuBtn.addActionListener(e -> {
            window.getEngine().resetAllStats();
            window.showMenu();
        });

        UIStyle.StyledButton playAgainBtn = new UIStyle.StyledButton("PLAY AGAIN", UIStyle.COLOR_ACCENT);
        playAgainBtn.addActionListener(e -> {
            GameEngine engine = window.getEngine();
            Difficulty currentDiff = engine.getDifficulty();
            engine.nextRound();
            window.startGame(currentDiff);
        });

        btnPanel.add(menuBtn);
        btnPanel.add(playAgainBtn);
        add(btnPanel, BorderLayout.SOUTH);
    }

    public void displayResults(boolean won, String message) {
        GameEngine engine = window.getEngine();
        
        if (won) {
            statusLabel.setText("VICTORY!");
            statusLabel.setForeground(UIStyle.COLOR_TEAL);
        } else {
            statusLabel.setText("GAME OVER");
            statusLabel.setForeground(UIStyle.COLOR_CORAL);
        }

        detailsLabel.setText(message);

        // Update list model
        summariesListModel.clear();
        for (String summary : engine.getRoundSummaries()) {
            summariesListModel.addElement(summary);
        }
    }
}
