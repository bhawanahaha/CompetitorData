package org.personal.competition.quiz;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * The {@code QuestionData} class is responsible for retrieving quiz questions from the database.
 * It establishes a connection with the MySQL database and fetches all questions along with their options,
 * correct answers, and difficulty levels.
 * <p>
 * This class provides a method to fetch all questions as a list of {@code Question} objects.
 * </p>
 * 
 * @author Your Name
 * @version 1.0
 */
public class QuestionData {

    /**
     * Establishes a connection to the MySQL database.
     *
     * @return a {@code Connection} object for database access.
     * @throws SQLException if a database access error occurs.
     */
    private static Connection getConnection() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/CompetitionDB"; 
        String username = "root";
        String password = "";
        return DriverManager.getConnection(url, username, password);
    }

    /**
     * Retrieves all quiz questions from the database.
     * <p>
     * This method executes a SQL query to fetch questions along with their options,
     * correct answers, and difficulty levels. The retrieved data is stored in a list
     * of {@code Question} objects.
     * </p>
     *
     * @return a {@code List<Question>} containing all quiz questions.
     */
    public static List<Question> getAllQuestions() {
        List<Question> allQuestions = new ArrayList<>();
        String query = "SELECT question, optionA, optionB, optionC, optionD, correctAnswer, level FROM Questions";
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {
            ResultSet rs = stmt.executeQuery(query);
            while (rs.next()) {
                String questionText = rs.getString("question");
                String optionA = rs.getString("optionA");
                String optionB = rs.getString("optionB");
                String optionC = rs.getString("optionC");
                String optionD = rs.getString("optionD");
                String correctAnswer = rs.getString("correctAnswer");
                String level = rs.getString("level");

                List<String> options = List.of(optionA, optionB, optionC, optionD);
                allQuestions.add(new Question(questionText, options, correctAnswer, level));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return allQuestions;
    }
}
