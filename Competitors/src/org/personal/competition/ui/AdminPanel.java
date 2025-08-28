package org.personal.competition.ui;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.*;
import org.personal.competition.connection.DatabaseConnection;
import java.sql.*;

/**
 * Represents the admin panel UI of the competition management system.
 * This panel allows the admin to perform operations like adding, deleting,
 * and updating questions, as well as viewing competitor reports.
 * It includes various buttons for different actions and a table to display reports.
 * The admin panel is displayed as a JFrame.
 */
public class AdminPanel extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTable table;
    private JButton btnAddQuestion, btnDeleteQuestion, btnUpdateQuestion, btnViewReports, btnExit;

    /**
     * Constructs the admin panel window with the given username.
     * Initializes the UI components, sets button actions, and configures the layout.
     * 
     * @param username The username of the admin who is logged in.
     */
    public AdminPanel(String username) {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 800, 600);
        contentPane = new JPanel();
        contentPane.setLayout(new GridBagLayout());
        contentPane.setBackground(new Color(245, 245, 245)); // Light gray background
        setContentPane(contentPane);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10); // Padding for components

        JLabel lblTitle = new JLabel("Admin Panel - Competition Management");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitle.setForeground(new Color(0, 51, 102)); // Dark Blue Color
        gbc.gridwidth = 2;
        gbc.gridx = 0;
        gbc.gridy = 0;
        contentPane.add(lblTitle, gbc);

        // Buttons with modern look and padding
        btnAddQuestion = createButton("Add Question");
        btnAddQuestion.addActionListener(e -> openAddQuestionDialog());
        gbc.gridx = 0;
        gbc.gridy = 1;
        contentPane.add(btnAddQuestion, gbc);

        btnDeleteQuestion = createButton("Delete Question");
        btnDeleteQuestion.addActionListener(e -> openDeleteQuestionDialog());
        gbc.gridx = 0;
        gbc.gridy = 2;
        contentPane.add(btnDeleteQuestion, gbc);

        btnUpdateQuestion = createButton("Update Question");
        btnUpdateQuestion.addActionListener(e -> openUpdateQuestionDialog());
        gbc.gridx = 0;
        gbc.gridy = 3;
        contentPane.add(btnUpdateQuestion, gbc);

        btnViewReports = createButton("View Reports");
        btnViewReports.addActionListener(e -> viewReports());
        gbc.gridx = 0;
        gbc.gridy = 4;
        contentPane.add(btnViewReports, gbc);

        // Table for viewing user reports or other information
        table = new JTable();
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(550, 350));
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.gridheight = 4;
        contentPane.add(scrollPane, gbc);

        // Exit button with modern style
        btnExit = createButton("Exit");
        btnExit.addActionListener(e -> {
            setVisible(false);
            HomePage homePage = new HomePage();
            homePage.setVisible(true);
        });
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridheight = 1;
        contentPane.add(btnExit, gbc);
    }

    /**
     * Helper method to create a button with modern design.
     */
    private JButton createButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.PLAIN, 14));
        button.setBackground(new Color(0, 123, 255)); // Blue color
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(150, 40));
        return button;
    }

    /**
     * Opens a dialog to add a new question to the database.
     * Prompts the admin for question details and saves the information in the database.
     */
    private void openAddQuestionDialog() {
        String question = JOptionPane.showInputDialog(this, "Enter the question:");
        String optionA = JOptionPane.showInputDialog(this, "Enter option A:");
        String optionB = JOptionPane.showInputDialog(this, "Enter option B:");
        String optionC = JOptionPane.showInputDialog(this, "Enter option C:");
        String optionD = JOptionPane.showInputDialog(this, "Enter option D:");
        String correctAnswer = JOptionPane.showInputDialog(this, "Enter correct answer:");
        String level = JOptionPane.showInputDialog(this, "Enter the level:");

        if (question != null && optionA != null && optionB != null && optionC != null && optionD != null && correctAnswer != null) {
            String sql = "INSERT INTO Questions (question, optionA, optionB, optionC, optionD, correctAnswer, level) VALUES (?, ?, ?, ?, ?, ?, ?)";

            try (Connection connection = DatabaseConnection.getConnection();
                 PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

                preparedStatement.setString(1, question);
                preparedStatement.setString(2, optionA);
                preparedStatement.setString(3, optionB);
                preparedStatement.setString(4, optionC);
                preparedStatement.setString(5, optionD);
                preparedStatement.setString(6, correctAnswer);
                preparedStatement.setString(7, level);

                int result = preparedStatement.executeUpdate();
                if (result > 0) {
                    JOptionPane.showMessageDialog(this, "Question Added Successfully!");
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error adding question: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Opens a dialog to delete a question by its ID from the database.
     * Prompts the admin for the question ID to delete and removes the question if it exists.
     */
    private void openDeleteQuestionDialog() {
        String questionId = JOptionPane.showInputDialog(this, "Enter the Question ID to delete:");

        if (questionId != null) {
            String sql = "DELETE FROM Questions WHERE id = ?";

            try (Connection connection = DatabaseConnection.getConnection();
                 PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

                // Check if the question ID exists in the database
                String checkSql = "SELECT id FROM Questions WHERE id = ?";
                try (PreparedStatement checkStmt = connection.prepareStatement(checkSql)) {
                    checkStmt.setInt(1, Integer.parseInt(questionId));

                    try (ResultSet resultSet = checkStmt.executeQuery()) {
                        if (resultSet.next()) {
                            // Proceed to delete
                            preparedStatement.setInt(1, Integer.parseInt(questionId));
                            int result = preparedStatement.executeUpdate();
                            if (result > 0) {
                                JOptionPane.showMessageDialog(this, "Question Deleted Successfully!");
                            }
                        } else {
                            JOptionPane.showMessageDialog(this, "Question ID not found!", "Error", JOptionPane.ERROR_MESSAGE);
                        }
                    }
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error deleting question: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Opens a dialog to update a question in the database by its ID.
     * Prompts the admin to modify question details and saves the changes in the database.
     */
    private void openUpdateQuestionDialog() {
        String questionId = JOptionPane.showInputDialog(this, "Enter the Question ID to update:");

        if (questionId != null) {
            String sql = "SELECT * FROM Questions WHERE id = ?";

            try (Connection connection = DatabaseConnection.getConnection();
                 PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

                preparedStatement.setInt(1, Integer.parseInt(questionId));

                try (ResultSet resultSet = preparedStatement.executeQuery()) {
                    if (resultSet.next()) {
                        String question = resultSet.getString("question");
                        String optionA = resultSet.getString("optionA");
                        String optionB = resultSet.getString("optionB");
                        String optionC = resultSet.getString("optionC");
                        String optionD = resultSet.getString("optionD");
                        String correctAnswer = resultSet.getString("correctAnswer");
                        String level = resultSet.getString("level");

                        question = JOptionPane.showInputDialog(this, "Edit question:", question);
                        optionA = JOptionPane.showInputDialog(this, "Edit option A:", optionA);
                        optionB = JOptionPane.showInputDialog(this, "Edit option B:", optionB);
                        optionC = JOptionPane.showInputDialog(this, "Edit option C:", optionC);
                        optionD = JOptionPane.showInputDialog(this, "Edit option D:", optionD);
                        correctAnswer = JOptionPane.showInputDialog(this, "Edit correct answer:", correctAnswer);
                        level = JOptionPane.showInputDialog(this, "Edit the level:", level);

                        String updateSql = "UPDATE Questions SET question = ?, optionA = ?, optionB = ?, optionC = ?, optionD = ?, correctAnswer = ? WHERE id = ?";

                        try (PreparedStatement updateStmt = connection.prepareStatement(updateSql)) {
                            updateStmt.setString(1, question);
                            updateStmt.setString(2, optionA);
                            updateStmt.setString(3, optionB);
                            updateStmt.setString(4, optionC);
                            updateStmt.setString(5, optionD);
                            updateStmt.setString(6, correctAnswer);
                            updateStmt.setInt(7, Integer.parseInt(questionId));

                            int result = updateStmt.executeUpdate();
                            if (result > 0) {
                                JOptionPane.showMessageDialog(this, "Question Updated Successfully!");
                            }
                        }
                    } else {
                        JOptionPane.showMessageDialog(this, "Question ID not found!", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error fetching question: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Retrieves and displays reports from the competitors table in a JTable.
     * Dynamically fetches all columns and rows from the database and updates the table view.
     */
    private void viewReports() {
        String sql = "SELECT * FROM Competitors";

        try (Connection connection = DatabaseConnection.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            DefaultTableModel tableModel = new DefaultTableModel();
            table.setModel(tableModel);

            ResultSetMetaData metaData = resultSet.getMetaData();
            int columnCount = metaData.getColumnCount();
            for (int i = 1; i <= columnCount; i++) {
                tableModel.addColumn(metaData.getColumnName(i));
            }

            while (resultSet.next()) {
                Object[] rowData = new Object[columnCount];
                for (int i = 1; i <= columnCount; i++) {
                    rowData[i - 1] = resultSet.getObject(i);
                }
                tableModel.addRow(rowData);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error fetching reports: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
