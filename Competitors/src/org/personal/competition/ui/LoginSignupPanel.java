package org.personal.competition.ui;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

/**
 * This class represents the Login and Signup panel for user authentication.
 * It provides functionality for both the login and signup forms.
 * The application connects to a MySQL database to validate user credentials.
 */
public class LoginSignupPanel extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField usernameField;
    private JPasswordField passwordField;

    private static final String ADMIN_USERNAME = "admin"; 
    private static final String ADMIN_PASSWORD = "admin"; 

    /**
     * The main method to launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                LoginSignupPanel frame = new LoginSignupPanel();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    /**
     * Constructor initializes the frame, sets layout, and adds the main buttons.
     */
    public LoginSignupPanel() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 400);
        contentPane = new JPanel();
        contentPane.setBackground(new Color(240, 248, 255));  // Light blue background
        contentPane.setLayout(null); // Using null layout for simplicity
        setContentPane(contentPane);

        // Title Label
        JLabel lblTitle = new JLabel("Welcome!");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 24));
        lblTitle.setBounds(170, 30, 150, 30);
        lblTitle.setForeground(new Color(0, 102, 204));  // Blue color for title
        contentPane.add(lblTitle);

        // Login Button
        JButton btnLogin = new JButton("Login");
        btnLogin.setBackground(new Color(0, 102, 204));
        btnLogin.setFont(new Font("Arial", Font.BOLD, 16));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setBounds(150, 100, 120, 40);
        btnLogin.setBorderPainted(false);
        btnLogin.setFocusPainted(false);
        btnLogin.setOpaque(true);
        btnLogin.addActionListener(e -> showLoginPanel());
        contentPane.add(btnLogin);

        // Sign Up Button
        JButton btnSignup = new JButton("Sign Up");
        btnSignup.setBackground(new Color(0, 102, 204));
        btnSignup.setFont(new Font("Arial", Font.BOLD, 16));
        btnSignup.setForeground(Color.WHITE);
        btnSignup.setBounds(150, 160, 120, 40);
        btnSignup.setBorderPainted(false);
        btnSignup.setFocusPainted(false);
        btnSignup.setOpaque(true);
        btnSignup.addActionListener(e -> showSignupPanel());
        contentPane.add(btnSignup);
    }

    /**
     * Displays the login panel where users can input their credentials.
     */
    private void showLoginPanel() {
        // Remove any previous components before adding login form
        contentPane.removeAll();

        JLabel lblTitle = new JLabel("LOGIN");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));
        lblTitle.setBounds(180, 20, 100, 30);
        lblTitle.setForeground(new Color(0, 102, 204));
        contentPane.add(lblTitle);

        JLabel lblUsername = new JLabel("Username");
        lblUsername.setFont(new Font("Arial", Font.BOLD, 14));
        lblUsername.setBounds(50, 80, 80, 25);
        contentPane.add(lblUsername);

        JLabel lblPassword = new JLabel("Password");
        lblPassword.setFont(new Font("Arial", Font.BOLD, 14));
        lblPassword.setBounds(50, 130, 80, 25);
        contentPane.add(lblPassword);

        usernameField = new JTextField();
        usernameField.setBackground(new Color(230, 230, 230)); // Light gray field
        usernameField.setBounds(150, 80, 200, 30);
        contentPane.add(usernameField);

        passwordField = new JPasswordField();
        passwordField.setBackground(new Color(230, 230, 230)); // Light gray field
        passwordField.setBounds(150, 130, 200, 30);
        contentPane.add(passwordField);

        JButton btnSubmit = new JButton("SUBMIT");
        btnSubmit.setBackground(new Color(0, 102, 204));
        btnSubmit.setFont(new Font("Arial", Font.BOLD, 16));
        btnSubmit.setForeground(Color.WHITE);
        btnSubmit.setBounds(150, 180, 120, 40);
        btnSubmit.setBorderPainted(false);
        btnSubmit.setFocusPainted(false);
        btnSubmit.setOpaque(true);
        btnSubmit.addActionListener(e -> handleLogin());
        contentPane.add(btnSubmit);

        JButton btnBack = new JButton("Back");
        btnBack.setBackground(new Color(220, 220, 220));
        btnBack.setFont(new Font("Arial", Font.BOLD, 14));
        btnBack.setBounds(150, 230, 120, 40);
        btnBack.setBorderPainted(false);
        btnBack.setFocusPainted(false);
        btnBack.setOpaque(true);
        btnBack.addActionListener(e -> {
            contentPane.removeAll();
            createMainButtons(); // Re-add main buttons (Login/Signup)
            contentPane.revalidate();
            contentPane.repaint();
        });
        contentPane.add(btnBack);

        contentPane.revalidate();
        contentPane.repaint();
    }

    /**
     * Displays the signup panel where users can create a new account.
     */
    private void showSignupPanel() {
        contentPane.removeAll();

        JLabel lblTitle = new JLabel("SIGN UP");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));
        lblTitle.setBounds(180, 20, 100, 30);
        lblTitle.setForeground(new Color(0, 102, 204));
        contentPane.add(lblTitle);

        JLabel lblUsername = new JLabel("Username");
        lblUsername.setFont(new Font("Arial", Font.BOLD, 14));
        lblUsername.setBounds(50, 80, 80, 25);
        contentPane.add(lblUsername);

        JLabel lblPassword = new JLabel("Password");
        lblPassword.setFont(new Font("Arial", Font.BOLD, 14));
        lblPassword.setBounds(50, 130, 80, 25);
        contentPane.add(lblPassword);

        JTextField usernameField = new JTextField();
        usernameField.setBackground(new Color(230, 230, 230)); // Light gray field
        usernameField.setBounds(150, 80, 200, 30);
        contentPane.add(usernameField);

        JPasswordField passwordField = new JPasswordField();
        passwordField.setBackground(new Color(230, 230, 230)); // Light gray field
        passwordField.setBounds(150, 130, 200, 30);
        contentPane.add(passwordField);

        JButton btnSignup = new JButton("SIGN UP");
        btnSignup.setBackground(new Color(0, 102, 204));
        btnSignup.setFont(new Font("Arial", Font.BOLD, 16));
        btnSignup.setForeground(Color.WHITE);
        btnSignup.setBounds(150, 180, 120, 40);
        btnSignup.setBorderPainted(false);
        btnSignup.setFocusPainted(false);
        btnSignup.setOpaque(true);
        btnSignup.addActionListener(e -> handleSignup(usernameField, passwordField));
        contentPane.add(btnSignup);

        JButton btnBack = new JButton("Back");
        btnBack.setBackground(new Color(220, 220, 220));
        btnBack.setFont(new Font("Arial", Font.BOLD, 14));
        btnBack.setBounds(150, 230, 120, 40);
        btnBack.setBorderPainted(false);
        btnBack.setFocusPainted(false);
        btnBack.setOpaque(true);
        btnBack.addActionListener(e -> {
            contentPane.removeAll();
            createMainButtons(); 
            contentPane.revalidate();
            contentPane.repaint();
        });
        contentPane.add(btnBack);

        contentPane.revalidate();
        contentPane.repaint();
    }

    /**
     * Recreates the main panel with the login and signup buttons.
     */
    private void createMainButtons() {
        JLabel lblTitle = new JLabel("Welcome!");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 24));
        lblTitle.setBounds(170, 30, 150, 30);
        lblTitle.setForeground(new Color(0, 102, 204));  // Blue color for title
        contentPane.add(lblTitle);

        JButton btnLogin = new JButton("Login");
        btnLogin.setBackground(new Color(0, 102, 204));
        btnLogin.setFont(new Font("Arial", Font.BOLD, 16));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setBounds(150, 100, 120, 40);
        btnLogin.setBorderPainted(false);
        btnLogin.setFocusPainted(false);
        btnLogin.setOpaque(true);
        btnLogin.addActionListener(e -> showLoginPanel());
        contentPane.add(btnLogin);

        JButton btnSignup = new JButton("Sign Up");
        btnSignup.setBackground(new Color(0, 102, 204));
        btnSignup.setFont(new Font("Arial", Font.BOLD, 16));
        btnSignup.setForeground(Color.WHITE);
        btnSignup.setBounds(150, 160, 120, 40);
        btnSignup.setBorderPainted(false);
        btnSignup.setFocusPainted(false);
        btnSignup.setOpaque(true);
        btnSignup.addActionListener(e -> showSignupPanel());
        contentPane.add(btnSignup);
    }

    /**
     * Handles the signup process by validating the form and inserting the new user into the database.
     * 
     * @param usernameField the text field containing the username
     * @param passwordField the password field containing the password
     */
    private void handleSignup(JTextField usernameField, JPasswordField passwordField) {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/CompetitionDB", "root", "")) {
            String checkQuery = "SELECT * FROM Users WHERE username = ?";
            PreparedStatement checkStmt = connection.prepareStatement(checkQuery);
            checkStmt.setString(1, username);
            ResultSet resultSet = checkStmt.executeQuery();

            if (resultSet.next()) {
                JOptionPane.showMessageDialog(this, "Username already exists!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Insert new user
            String insertQuery = "INSERT INTO Users (username, password) VALUES (?, ?)";
            PreparedStatement insertStmt = connection.prepareStatement(insertQuery);
            insertStmt.setString(1, username);
            insertStmt.setString(2, password);
            int rowsInserted = insertStmt.executeUpdate();

            if (rowsInserted > 0) {
                JOptionPane.showMessageDialog(this, "Sign up successful!");
                contentPane.removeAll();
                createMainButtons();
                contentPane.revalidate();
                contentPane.repaint();
            } else {
                JOptionPane.showMessageDialog(this, "Sign up failed, please try again!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database error occurred!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Handles the login process by verifying the user credentials.
     */
    private void handleLogin() {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        if (username.equals(ADMIN_USERNAME) && password.equals(ADMIN_PASSWORD)) {
            JOptionPane.showMessageDialog(this, "Login successful!");
        } else {
            JOptionPane.showMessageDialog(this, "Invalid credentials, please try again.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
