package gui;

import game.Difficulty;
import game.GameEngine;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class GamePlayPanel extends JPanel {
    private final GameWindow window;
    private final JTextField guessField;
    private final JLabel roundLabel;
    private final JLabel rangeLabel;
    private final JLabel feedbackLabel;
    private final JPanel feedbackPanel;
    private final JPanel attemptsIndicatorPanel;
    private final DefaultListModel<String> historyListModel;
    private final JList<String> historyList;

    public GamePlayPanel(GameWindow window) {
        this.window = window;
        setBackground(UIStyle.COLOR_BG);
        setLayout(new BorderLayout(20, 20));
        setBorder(new EmptyBorder(25, 25, 25, 25));

        // Top Navigation & Stats Bar
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);

        UIStyle.StyledButton backBtn = new UIStyle.StyledButton("← BACK", UIStyle.COLOR_CARD);
        backBtn.setPreferredSize(new Dimension(90, 32));
        backBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        backBtn.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(
                window,
                "Quit current game and return to main menu?",
                "Quit Game",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
            );
            if (choice == JOptionPane.YES_OPTION) {
                window.showMenu();
            }
        });

        roundLabel = new JLabel("Round 1", JLabel.CENTER);
        roundLabel.setFont(UIStyle.FONT_SUBTITLE);
        roundLabel.setForeground(UIStyle.COLOR_TEXT_HIGH);

        rangeLabel = new JLabel("Range: 1 - 100", JLabel.RIGHT);
        rangeLabel.setFont(UIStyle.FONT_BODY);
        rangeLabel.setForeground(UIStyle.COLOR_TEXT_MID);
        rangeLabel.setPreferredSize(new Dimension(120, 30));

        topPanel.add(backBtn, BorderLayout.WEST);
        topPanel.add(roundLabel, BorderLayout.CENTER);
        topPanel.add(rangeLabel, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);

        // Main Content Area
        JPanel mainArea = new JPanel(new BorderLayout(15, 0));
        mainArea.setOpaque(false);

        // Left Panel: Playing Actions
        JPanel playArea = new JPanel(new BorderLayout(0, 15));
        playArea.setOpaque(false);

        // Feedback Display Panel
        feedbackPanel = new UIStyle.RoundedPanel(16, UIStyle.COLOR_CARD);
        feedbackPanel.setLayout(new GridBagLayout());
        feedbackPanel.setPreferredSize(new Dimension(300, 120));
        
        feedbackLabel = new JLabel("Enter your first guess!");
        feedbackLabel.setFont(UIStyle.FONT_SUBTITLE);
        feedbackLabel.setForeground(UIStyle.COLOR_TEXT_MID);
        feedbackPanel.add(feedbackLabel);
        playArea.add(feedbackPanel, BorderLayout.NORTH);

        // Center section: Input and Attempts indicator
        JPanel centerPlayPanel = new JPanel(new GridLayout(2, 1, 0, 15));
        centerPlayPanel.setOpaque(false);

        // Attempts indicators
        JPanel attemptsContainer = new JPanel(new BorderLayout());
        attemptsContainer.setOpaque(false);
        JLabel attemptsTitle = new JLabel("Attempts Remaining", JLabel.CENTER);
        attemptsTitle.setFont(UIStyle.FONT_BODY);
        attemptsTitle.setForeground(UIStyle.COLOR_TEXT_MID);
        attemptsTitle.setBorder(new EmptyBorder(0, 0, 5, 0));
        
        attemptsIndicatorPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 6, 0));
        attemptsIndicatorPanel.setOpaque(false);
        
        attemptsContainer.add(attemptsTitle, BorderLayout.NORTH);
        attemptsContainer.add(attemptsIndicatorPanel, BorderLayout.CENTER);
        centerPlayPanel.add(attemptsContainer);

        // Input Box
        JPanel inputWrapper = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        inputWrapper.setOpaque(false);
        
        UIStyle.RoundedPanel inputContainer = new UIStyle.RoundedPanel(12, UIStyle.COLOR_CARD);
        inputContainer.setLayout(new BorderLayout());
        inputContainer.setPreferredSize(new Dimension(160, 48));
        inputContainer.setBorder(new EmptyBorder(5, 15, 5, 15));
        
        guessField = new JTextField();
        guessField.setOpaque(false);
        guessField.setBorder(null);
        guessField.setForeground(UIStyle.COLOR_TEXT_HIGH);
        guessField.setFont(new Font("Segoe UI", Font.BOLD, 22));
        guessField.setCaretColor(Color.WHITE);
        guessField.setHorizontalAlignment(JTextField.CENTER);
        guessField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    processGuess();
                }
            }
        });
        inputContainer.add(guessField, BorderLayout.CENTER);
        inputWrapper.add(inputContainer);
        
        centerPlayPanel.add(inputWrapper);
        playArea.add(centerPlayPanel, BorderLayout.CENTER);

        // Bottom section: GUESS action button
        UIStyle.StyledButton guessBtn = new UIStyle.StyledButton("GUESS", UIStyle.COLOR_ACCENT);
        guessBtn.setPreferredSize(new Dimension(0, 50));
        guessBtn.addActionListener(e -> processGuess());
        playArea.add(guessBtn, BorderLayout.SOUTH);

        mainArea.add(playArea, BorderLayout.CENTER);

        // Right Panel: History Log
        UIStyle.RoundedPanel historyPanel = new UIStyle.RoundedPanel(20, UIStyle.COLOR_CARD);
        historyPanel.setLayout(new BorderLayout());
        historyPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        historyPanel.setPreferredSize(new Dimension(160, 0));

        JLabel historyTitle = new JLabel("GUESS LOG", JLabel.CENTER);
        historyTitle.setFont(new Font("Segoe UI", Font.BOLD, 12));
        historyTitle.setForeground(UIStyle.COLOR_TEXT_LOW);
        historyTitle.setBorder(new EmptyBorder(0, 0, 10, 0));
        historyPanel.add(historyTitle, BorderLayout.NORTH);

        historyListModel = new DefaultListModel<>();
        historyList = new JList<>(historyListModel);
        historyList.setBackground(UIStyle.COLOR_CARD);
        historyList.setForeground(UIStyle.COLOR_TEXT_MID);
        historyList.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        historyList.setSelectionBackground(UIStyle.COLOR_CARD);
        historyList.setSelectionForeground(UIStyle.COLOR_TEXT_HIGH);

        JScrollPane scrollPane = new JScrollPane(historyList);
        scrollPane.setBorder(null);
        scrollPane.getViewport().setBackground(UIStyle.COLOR_CARD);
        historyPanel.add(scrollPane, BorderLayout.CENTER);

        mainArea.add(historyPanel, BorderLayout.EAST);

        add(mainArea, BorderLayout.CENTER);
    }

    public void startNewGame() {
        GameEngine engine = window.getEngine();
        roundLabel.setText("Round " + engine.getCurrentRoundNumber());
        rangeLabel.setText("Range: " + engine.getDifficulty().getMin() + " - " + engine.getDifficulty().getMax());
        guessField.setText("");
        historyListModel.clear();
        
        // Reset feedback
        feedbackPanel.setBackground(UIStyle.COLOR_CARD);
        feedbackLabel.setText("Enter your first guess!");
        feedbackLabel.setForeground(UIStyle.COLOR_TEXT_MID);
        
        updateAttemptsIndicators();
        guessField.requestFocus();
    }

    private void updateAttemptsIndicators() {
        attemptsIndicatorPanel.removeAll();
        GameEngine engine = window.getEngine();
        int remaining = engine.getAttemptsRemaining();
        int total = engine.getDifficulty().getMaxAttempts();

        for (int i = 0; i < total; i++) {
            JPanel dot = new JPanel() {
                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    Graphics2D g2 = (Graphics2D) g;
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.fillOval(0, 0, getWidth() - 1, getHeight() - 1);
                }
            };
            dot.setPreferredSize(new Dimension(14, 14));
            dot.setOpaque(false);
            
            if (i < remaining) {
                // Active indicators
                if (remaining <= 2) {
                    dot.setForeground(UIStyle.COLOR_CORAL); // Warning color
                } else {
                    dot.setForeground(UIStyle.COLOR_TEAL); // Normal color
                }
            } else {
                // Expired indicators
                dot.setForeground(UIStyle.COLOR_BG);
            }
            attemptsIndicatorPanel.add(dot);
        }
        attemptsIndicatorPanel.revalidate();
        attemptsIndicatorPanel.repaint();
    }

    private void processGuess() {
        String inputText = guessField.getText().trim();
        if (inputText.isEmpty()) {
            showValidationWarning("Input cannot be empty!");
            return;
        }

        int guess;
        try {
            guess = Integer.parseInt(inputText);
        } catch (NumberFormatException ex) {
            showValidationWarning("Please enter a valid number!");
            return;
        }

        GameEngine engine = window.getEngine();
        Difficulty diff = engine.getDifficulty();
        if (guess < diff.getMin() || guess > diff.getMax()) {
            showValidationWarning("Number must be between " + diff.getMin() + " and " + diff.getMax() + "!");
            return;
        }

        // Process the guess
        GameEngine.GuessResult result = engine.makeGuess(guess);
        updateAttemptsIndicators();
        guessField.setText("");
        guessField.requestFocus();

        // Add to history
        String historyEntry = String.format("#%d:  %d  →  %s", 
            engine.getAttemptsTaken(), guess, result.getMessage());
        historyListModel.addElement(historyEntry);

        // Scroll to the bottom of history
        int lastIndex = historyListModel.getSize() - 1;
        if (lastIndex >= 0) {
            historyList.ensureIndexIsVisible(lastIndex);
        }

        // Update feedback message with colors
        if (result.isCorrect()) {
            feedbackPanel.setBackground(UIStyle.COLOR_TEAL);
            feedbackLabel.setText("Correct!");
            feedbackLabel.setForeground(UIStyle.COLOR_BG);
            
            // Delay slightly to allow the user to see the "Correct!" screen before score panel
            Timer timer = new Timer(1000, new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    window.showScores(true, "You successfully guessed the target " + engine.getTargetNumber() + "!");
                }
            });
            timer.setRepeats(false);
            timer.start();
        } else if (engine.isGameOver()) {
            feedbackPanel.setBackground(UIStyle.COLOR_CORAL);
            feedbackLabel.setText("You Lost!");
            feedbackLabel.setForeground(UIStyle.COLOR_TEXT_HIGH);

            Timer timer = new Timer(1000, new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    window.showScores(false, "Out of attempts! The target number was " + engine.getTargetNumber() + ".");
                }
            });
            timer.setRepeats(false);
            timer.start();
        } else {
            // Keep playing, update color depending on higher/lower
            if (result.getMessage().equals("Too High!")) {
                feedbackPanel.setBackground(new Color(0x3D, 0x1D, 0x1D)); // Dark red
                feedbackLabel.setText("Too High!");
                feedbackLabel.setForeground(UIStyle.COLOR_CORAL);
            } else {
                feedbackPanel.setBackground(new Color(0x1B, 0x2E, 0x3D)); // Dark blue
                feedbackLabel.setText("Too Low!");
                feedbackLabel.setForeground(new Color(0x82, 0xB1, 0xFF));
            }
        }
    }

    private void showValidationWarning(String warning) {
        feedbackPanel.setBackground(new Color(0x3E, 0x27, 0x23)); // Dark brown warning tint
        feedbackLabel.setText(warning);
        feedbackLabel.setForeground(new Color(0xFF, 0xAB, 0x91));
    }
}
