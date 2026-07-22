package gui;

import game.Difficulty;
import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class MainMenuPanel extends JPanel {
    private final GameWindow window;

    public MainMenuPanel(GameWindow window) {
        this.window = window;
        setBackground(UIStyle.COLOR_BG);
        setLayout(new BorderLayout());
        setBorder(new EmptyBorder(40, 40, 40, 40));

        // Header Panel
        JPanel headerPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        headerPanel.setOpaque(false);

        JLabel titleLabel = new JLabel("GUESS THE NUMBER", JLabel.CENTER);
        titleLabel.setFont(UIStyle.FONT_TITLE);
        titleLabel.setForeground(UIStyle.COLOR_ACCENT);

        JLabel subtitleLabel = new JLabel("Select a difficulty to start the challenge", JLabel.CENTER);
        subtitleLabel.setFont(UIStyle.FONT_BODY);
        subtitleLabel.setForeground(UIStyle.COLOR_TEXT_MID);

        headerPanel.add(titleLabel);
        headerPanel.add(subtitleLabel);
        add(headerPanel, BorderLayout.NORTH);

        // Cards Panel (Holds Easy, Medium, Hard)
        JPanel cardsPanel = new JPanel(new GridLayout(3, 1, 0, 20));
        cardsPanel.setOpaque(false);
        cardsPanel.setBorder(new EmptyBorder(30, 0, 10, 0));

        cardsPanel.add(createDifficultyCard(Difficulty.EASY, UIStyle.COLOR_TEAL, "Perfect for beginners. Relaxed guessing."));
        cardsPanel.add(createDifficultyCard(Difficulty.MEDIUM, UIStyle.COLOR_ACCENT, "The standard challenge. Balanced and fun."));
        cardsPanel.add(createDifficultyCard(Difficulty.HARD, UIStyle.COLOR_CORAL, "For experts. Narrow window of error."));

        add(cardsPanel, BorderLayout.CENTER);
    }

    private JPanel createDifficultyCard(Difficulty difficulty, Color accentColor, String description) {
        UIStyle.RoundedPanel card = new UIStyle.RoundedPanel(20, UIStyle.COLOR_CARD);
        card.setLayout(new BorderLayout());
        card.setBorder(new EmptyBorder(15, 20, 15, 20));

        // Left Panel: Title & Description
        JPanel textPanel = new JPanel(new GridLayout(2, 1, 2, 2));
        textPanel.setOpaque(false);

        JLabel title = new JLabel(difficulty.getName() + " (Range: " + difficulty.getMin() + "-" + difficulty.getMax() + ")");
        title.setFont(UIStyle.FONT_SUBTITLE);
        title.setForeground(accentColor);

        JLabel desc = new JLabel(description);
        desc.setFont(fontWithStyle(UIStyle.FONT_BODY, Font.ITALIC));
        desc.setForeground(UIStyle.COLOR_TEXT_MID);

        textPanel.add(title);
        textPanel.add(desc);

        // Right Panel: Play Button & Info
        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setOpaque(false);

        JLabel attemptsLabel = new JLabel(difficulty.getMaxAttempts() + " Attempts", JLabel.CENTER);
        attemptsLabel.setFont(UIStyle.FONT_BODY);
        attemptsLabel.setForeground(UIStyle.COLOR_TEXT_LOW);
        attemptsLabel.setBorder(new EmptyBorder(0, 0, 0, 15));

        UIStyle.StyledButton startBtn = new UIStyle.StyledButton("PLAY", accentColor);
        startBtn.setPreferredSize(new Dimension(80, 36));
        startBtn.addActionListener(e -> window.startGame(difficulty));

        rightPanel.add(attemptsLabel, BorderLayout.CENTER);
        rightPanel.add(startBtn, BorderLayout.EAST);

        card.add(textPanel, BorderLayout.CENTER);
        card.add(rightPanel, BorderLayout.EAST);

        return card;
    }

    private Font fontWithStyle(Font original, int style) {
        return new Font(original.getName(), style, original.getSize());
    }

    public void refresh() {
        // Nothing special to refresh on main menu right now
    }
}
