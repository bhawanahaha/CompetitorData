package org.personal.competition.main;

import org.personal.competition.ui.HomePage;

/**
 * Main class to launch the application.
 * This class contains the main method which serves as the entry point for the application.
 * It initializes and displays the HomePage window.
 */
public class Main {
    
    /**
     * The main method which is the entry point of the application.
     * It creates an instance of the HomePage class and makes it visible.
     * a
     * @param args Command line arguments (not used in this application).
     */
    public static void main(String[] args) {
        // Launch HomePage as the main starting point
        HomePage homePage = new HomePage();
        homePage.setVisible(true);  // HomePage window
    } 
}
