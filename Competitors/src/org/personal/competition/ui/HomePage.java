package org.personal.competition.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * HomePage class represents the main screen of the application where the user can
 * access the Player Panel, Admin Panel, or Exit the application.
 */
public class HomePage extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;

    /**
     * Constructor that sets up the HomePage UI components.
     */
    public HomePage() {
        // Set the default close operation and window size
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 500, 350);

        // Create the content panel and set its layout and background color
        contentPane = new JPanel();
        contentPane.setBackground(Color.WHITE);
        contentPane.setLayout(null);
        setContentPane(contentPane);

        // Welcome label
        JLabel lblWelcome = new JLabel("Welcome!");
        lblWelcome.setFont(new Font("Arial", Font.BOLD, 25));
        lblWelcome.setBounds(180, 20, 200, 30);
        contentPane.add(lblWelcome);

        // Play Quiz button
        JButton btnPlayQuiz = new JButton("Player Panel");
        btnPlayQuiz.setBounds(180, 80, 120, 30);
        btnPlayQuiz.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Opens the Login/Signup panel and closes the HomePage
                LoginSignupPanel loginSignupPage = new LoginSignupPanel();
                loginSignupPage.setVisible(true);
                dispose(); // Close HomePage
            }
        });
        contentPane.add(btnPlayQuiz);

        // Admin Panel Button (Triggers Admin Login Dialog)
        JButton btnAdminPanel = new JButton("Admin Panel");
        btnAdminPanel.setBounds(180, 130, 120, 30);
        btnAdminPanel.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Show Admin Login dialog before opening AdminPanel
                showAdminLoginDialog();
            }
        });
        contentPane.add(btnAdminPanel);

        // Exit button (Closes the application)
        JButton btnExit = new JButton("Exit");
        btnExit.setBounds(180, 180, 120, 30);
        btnExit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Close the application
                System.exit(0); // This terminates the entire application
            }
        });
        contentPane.add(btnExit);
    }

    /**
     * Displays the Admin Login dialog, allowing the admin to log in with a username and password.
     * If the credentials are correct, the Admin Panel is displayed.
     */
    private void showAdminLoginDialog() {
        // Create a dialog for Admin login
        JDialog adminLoginDialog = new JDialog(this, "Admin Login", true);
        adminLoginDialog.setBounds(200, 200, 300, 200);
        adminLoginDialog.setLayout(new GridLayout(3, 2));

        // Add Username and Password fields
        JLabel lblUsername = new JLabel("Username:");
        JTextField txtUsername = new JTextField();
        JLabel lblPassword = new JLabel("Password:");
        JPasswordField passwordField = new JPasswordField();
        JButton btnLogin = new JButton("Login");
        JButton btnCancel = new JButton("Cancel");

        adminLoginDialog.add(lblUsername);
        adminLoginDialog.add(txtUsername);
        adminLoginDialog.add(lblPassword);
        adminLoginDialog.add(passwordField);
        adminLoginDialog.add(btnLogin);
        adminLoginDialog.add(btnCancel);

        // Action for Login button
        btnLogin.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Retrieve entered username and password
                String enteredUsername = txtUsername.getText();
                String enteredPassword = new String(passwordField.getPassword());

                // Validate the admin credentials
                if (enteredUsername.equals("admin") && enteredPassword.equals("123")) {
                    // If valid, open the Admin Panel and close the login dialog
                    AdminPanel adminPanel = new AdminPanel(enteredUsername);
                    adminPanel.setVisible(true);
                    adminLoginDialog.dispose(); // Close the login dialog
                    dispose(); // Close HomePage
                } else {
                    // If invalid, show an error message
                    JOptionPane.showMessageDialog(adminLoginDialog, "Invalid username or password", 
                        "Login Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Action for Cancel button
        btnCancel.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                adminLoginDialog.dispose(); // Close the dialog
            }
        });

        // Display the login dialog
        adminLoginDialog.setVisible(true);
    }

    /**
     * Main method to run the HomePage application.
     * It initializes and displays the HomePage.
     * @param args Command-line arguments
     */
    public static void main(String[] args) {
        // Launch the HomePage UI in the Event Dispatch Thread
        EventQueue.invokeLater(() -> {
            try {
                HomePage homePage = new HomePage();
                homePage.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}
