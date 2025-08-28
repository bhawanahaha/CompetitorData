package org.personal.competition.ui;

import javax.swing.*;
import java.awt.*;
import javax.swing.border.EmptyBorder;
import org.personal.competition.connection.DatabaseConnection;
import org.personal.competition.quiz.Question;
import org.personal.competition.quiz.QuestionData;
import java.sql.*;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;

/**
 * The PlayerPanel class represents the main UI for the quiz game, where players can play the quiz, 
 * view their scores, and see the leaderboard. The class includes methods for managing the game flow, 
 * displaying questions, and interacting with a database to store and retrieve scores.
 */
public class PlayerPanel extends JFrame {

    private static final long serialVersionUID = 1L;
    private List<Question> allQuestions;
    private List<Question> shuffledQuestions;
    private int currentQuestionIndex = 0;
    private int currentRound = 1;
    private int score = 0;
    private int totalScore = 0;
    private int roundsCompleted = 0;
    private String selectedLevel;

    private JLabel questionLabel;
    private JRadioButton optionA, optionB, optionC, optionD;
    private ButtonGroup optionsGroup;
    private JButton nextButton, startButton, backButton, highScoreButton, exitButton, playerDetailsButton;
    private JLabel scoreLabel, roundLabel;
    private JComboBox<String> levelComboBox;
    private JPanel levelPanel, quizPanel;
    private String firstName, lastName;

    private int s1, s2, s3, s4, s5;

    /**
     * Constructor for the PlayerPanel class. Initializes the UI components and sets up listeners for game events.
     */
    public PlayerPanel() {
        setTitle("Quiz Game");
        setSize(600, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new CardLayout());
        
        // UI components initialization with updated styling
        questionLabel = new JLabel("Question will appear here.");
        questionLabel.setFont(new Font("Arial", Font.BOLD, 18));
        questionLabel.setForeground(Color.DARK_GRAY);
        
        optionA = new JRadioButton();
        optionB = new JRadioButton();
        optionC = new JRadioButton();
        optionD = new JRadioButton();
        
        optionsGroup = new ButtonGroup();
        optionsGroup.add(optionA);
        optionsGroup.add(optionB);
        optionsGroup.add(optionC);
        optionsGroup.add(optionD);
        
        // Style the buttons
        nextButton = new JButton("Next");
        nextButton.setVisible(false);
        nextButton.setFont(new Font("Arial", Font.BOLD, 14));
        nextButton.setBackground(Color.GREEN);
        nextButton.setForeground(Color.WHITE);
        
        backButton = new JButton("Back");
        backButton.setVisible(false);
        backButton.setFont(new Font("Arial", Font.BOLD, 14));
        backButton.setBackground(Color.RED);
        backButton.setForeground(Color.WHITE);
        
        startButton = new JButton("Start");
        startButton.setFont(new Font("Arial", Font.BOLD, 14));
        startButton.setBackground(Color.BLUE);
        startButton.setForeground(Color.WHITE);
        
        highScoreButton = new JButton("High Score");
        highScoreButton.setFont(new Font("Arial", Font.BOLD, 14));
        highScoreButton.setBackground(Color.ORANGE);
        
        exitButton = new JButton("Exit");
        exitButton.setFont(new Font("Arial", Font.BOLD, 14));
        exitButton.setBackground(Color.DARK_GRAY);
        exitButton.setForeground(Color.WHITE);
        
        playerDetailsButton = new JButton("Player Details");
        playerDetailsButton.setFont(new Font("Arial", Font.BOLD, 14));
        playerDetailsButton.setBackground(Color.PINK);
        
        // Adding comboBox to select levels
        String[] levels = {"Beginner", "Intermediate", "Advanced"};
        levelComboBox = new JComboBox<>(levels);
        levelComboBox.setSelectedIndex(0);
        levelComboBox.setFont(new Font("Arial", Font.PLAIN, 14));
        
        levelPanel = new JPanel();
        levelPanel.setLayout(new FlowLayout());
        levelPanel.setBackground(new Color(230, 230, 250));
        levelPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        levelPanel.add(new JLabel("Select Level:"));
        levelPanel.add(levelComboBox);
        levelPanel.add(startButton);
        levelPanel.add(highScoreButton);
        levelPanel.add(playerDetailsButton);
        levelPanel.add(exitButton);
        
        quizPanel = new JPanel(new GridBagLayout());
        quizPanel.setBackground(new Color(245, 245, 245));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        quizPanel.add(questionLabel, gbc);
        gbc.gridy = 1; quizPanel.add(optionA, gbc);
        gbc.gridy = 2; quizPanel.add(optionB, gbc);
        gbc.gridy = 3; quizPanel.add(optionC, gbc);
        gbc.gridy = 4; quizPanel.add(optionD, gbc);
        gbc.gridy = 5; quizPanel.add(nextButton, gbc);
        gbc.gridy = 6; quizPanel.add(scoreLabel, gbc);
        gbc.gridy = 7; quizPanel.add(roundLabel, gbc);
        gbc.gridy = 8; quizPanel.add(backButton, gbc);
        
        // Adjust the UI to use level panel and quiz panel
        add(levelPanel, "LevelPanel");
        add(quizPanel, "QuizPanel");
        
        allQuestions = QuestionData.getAllQuestions();
        
        // Action Listeners
        startButton.addActionListener(e -> {
            firstName = JOptionPane.showInputDialog(this, "Enter your First Name:");
            lastName = JOptionPane.showInputDialog(this, "Enter your Last Name:");
            if (firstName == null || firstName.trim().isEmpty() || lastName == null || lastName.trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter both first and last name.");
                return;
            }
            selectedLevel = (String) levelComboBox.getSelectedItem();
            shuffledQuestions = shuffleQuestions();
            ((CardLayout) getContentPane().getLayout()).show(getContentPane(), "QuizPanel");
            showNextQuestion();
            nextButton.setVisible(true);
        });

        nextButton.addActionListener(e -> {
            if (checkAnswer()) score++;
            if (currentQuestionIndex < 4) {
                showNextQuestion();
            } else {
                updateRoundScores();
                if (roundsCompleted < 4 ) {
                    totalScore += score;
                    roundsCompleted++;
                    currentRound++;
                    score = 0;
                    shuffledQuestions = shuffleQuestions();
                    showNextRound();
                } else {
                    displayFinalScore();
                }
            }
        });
        
        backButton.addActionListener(e -> {
            ((CardLayout) getContentPane().getLayout()).show(getContentPane(), "LevelPanel");
            resetGame();
        });
        
        exitButton.addActionListener(e -> {
            HomePage home = new HomePage();
            home.setVisible(true); // Close the login dialog
            dispose();
        });
        
        highScoreButton.addActionListener(e -> {
            try (Connection conn = DatabaseConnection.getConnection();
                 Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery("SELECT MAX(averageScore) FROM competitors")) {
                if (rs.next()) {
                    double highScore = rs.getDouble(1);
                    JOptionPane.showMessageDialog(this, "Highest Average Score: " + highScore);
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        });
        
        playerDetailsButton.addActionListener(e -> {
            try (Connection conn = DatabaseConnection.getConnection();
                 Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery("SELECT firstName, lastName, averageScore FROM competitors ORDER BY averageScore DESC")) {
                StringBuilder details = new StringBuilder("Player Rankings:\n");
                while (rs.next()) {
                    details.append(rs.getString("firstName")).append(" ")
                           .append(rs.getString("lastName")).append(" - Avg Score: ")
                           .append(rs.getDouble("averageScore")).append("\n");
                }
                JOptionPane.showMessageDialog(this, details.toString());
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        });
    }

    private List<Question> shuffleQuestions() {
        List<Question> shuffledList = new ArrayList<>(allQuestions);
        Collections.shuffle(shuffledList);
        return shuffledList;
    }

    private void showNextQuestion() {
        Question currentQuestion = shuffledQuestions.get(currentQuestionIndex);
        questionLabel.setText(currentQuestion.getQuestionText());
        List<String> options = currentQuestion.getOptions();
        optionA.setText(options.get(0));
        optionB.setText(options.get(1));
        optionC.setText(options.get(2));
        optionD.setText(options.get(3));
        optionsGroup.clearSelection();
        scoreLabel.setText("Score: " + score);
        roundLabel.setText("Round " + currentRound);
        currentQuestionIndex++;
    }

    private boolean checkAnswer() {
        Question currentQuestion = shuffledQuestions.get(currentQuestionIndex - 1);
        String selectedAnswer = null;
        if (optionA.isSelected()) selectedAnswer = optionA.getText();
        else if (optionB.isSelected()) selectedAnswer = optionB.getText();
        else if (optionC.isSelected()) selectedAnswer = optionC.getText();
        else if (optionD.isSelected()) selectedAnswer = optionD.getText();

        return currentQuestion.getCorrectAnswer().equals(selectedAnswer);
    }

    private void updateRoundScores() {
        switch (currentRound) {
            case 1: s1 = score; break;
            case 2: s2 = score; break;
            case 3: s3 = score; break;
            case 4: s4 = score; break;
            case 5: s5 = score; break;
        }
    }

    private void showNextRound() {
        scoreLabel.setText("Score: " + score);
        currentQuestionIndex = 0;
        showNextQuestion();
    }

    private void displayFinalScore() {
        double averageScore = (s1 + s2 + s3 + s4 + s5) / 5.0;
        JOptionPane.showMessageDialog(this, "Game Over! Your average score: " + averageScore);
        updateCompetitorScore();
    }

    private void resetGame() {
        currentQuestionIndex = 0;
        currentRound = 1;
        score = 0;
        totalScore = 0;
        roundsCompleted = 0;
    }

    private void updateCompetitorScore() {
        try (Connection conn = DatabaseConnection.getConnection()) {
            // Check if player already exists
            String query = "SELECT * FROM competitors WHERE firstName = ? AND lastName = ?";
            try (PreparedStatement stmt = conn.prepareStatement(query)) {
                stmt.setString(1, firstName);
                stmt.setString(2, lastName);
                ResultSet rs = stmt.executeQuery();
                
                if (rs.next()) {
                    // Update existing player's score
                    String updateQuery = "UPDATE competitors SET level = ?, s1 = ?, s2 = ?, s3 = ?, s4 = ?, s5 = ?, averageScore = ? WHERE firstName = ? AND lastName = ?";
                    try (PreparedStatement updateStmt = conn.prepareStatement(updateQuery)) {
                        updateStmt.setString(1, selectedLevel);
                        updateStmt.setInt(2, s1);
                        updateStmt.setInt(3, s2);
                        updateStmt.setInt(4, s3);
                        updateStmt.setInt(5, s4);
                        updateStmt.setInt(6, s5);
                        updateStmt.setDouble(7, (s1 + s2 + s3 + s4 + s5) / 5.0);
                        updateStmt.setString(8, firstName);
                        updateStmt.setString(9, lastName);
                        updateStmt.executeUpdate();
                    }
                } else {
                    // Insert new player
                    String insertQuery = "INSERT INTO competitors (firstName, lastName, level, s1, s2, s3, s4, s5, averageScore) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
                    try (PreparedStatement insertStmt = conn.prepareStatement(insertQuery)) {
                        insertStmt.setString(1, firstName);
                        insertStmt.setString(2, lastName);
                        insertStmt.setString(3, selectedLevel);
                        insertStmt.setInt(4, s1);
                        insertStmt.setInt(5, s2);
                        insertStmt.setInt(6, s3);
                        insertStmt.setInt(7, s4);
                        insertStmt.setInt(8, s5);
                        insertStmt.setDouble(9, (s1 + s2 + s3 + s4 + s5) / 5.0);
                        insertStmt.executeUpdate();
                    }
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            PlayerPanel frame = new PlayerPanel();
            frame.setVisible(true);
        });
    }
}
