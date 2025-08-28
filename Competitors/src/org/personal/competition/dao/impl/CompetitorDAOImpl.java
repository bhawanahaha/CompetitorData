package org.personal.competition.dao.impl;

import org.personal.competition.connection.DatabaseConnection;

import org.personal.competitiondao.CompetitorsDao;
import org.personal.competition.model.Competitor;
import org.personal.competition.model.Name;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * The CompetitorDAOImpl class implements the CompetitorsDao interface and provides the 
 * functionality to interact with the competitors data in the database.
 */

public class CompetitorDAOImpl implements CompetitorsDao {
	
	/**
     * Adds a new competitor to the database.
     * @param competitor The competitor object containing the competitor's details.
     */
    
    @Override
    public void addCompetitor(Competitor competitor) {
        String sql = "INSERT INTO Competitors (competitorId, firstName, lastName, level) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, competitor.getCompetitorId());
            stmt.setString(2, competitor.getName().getFirstName());
            stmt.setString(3, competitor.getName().getLastName());
            stmt.setString(4, competitor.getLevel());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    
    
    /**
     * Retrieves all competitors from the database.
     * @return A list of Competitor objects representing all competitors in the database.
     */
    @Override
    public List<Competitor> getAllCompetitors() {
        List<Competitor> competitors = new ArrayList<>();
        String sql = "SELECT * FROM competitors";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                int id = rs.getInt("competitorId");
                String firstName = rs.getString("firstName");
                String lastName = rs.getString("lastName");
                String level = rs.getString("level");
                Name name = new Name(firstName, lastName);
                Competitor competitor = new Competitor(id, name, level, new int[5]);  // Assuming 5 rounds
                competitors.add(competitor);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return competitors;
    }

    
    
    /**
     * Updates the score and other details of an existing competitor in the database.
     * @param competitorId The ID of the competitor whose details are being updated.
     * @param firstName The first name of the competitor.
     * @param lastName The last name of the competitor.
     * @param level The competition level of the competitor.
     * @param s1 The score for round 1.
     * @param s2 The score for round 2.
     * @param s3 The score for round 3.
     * @param s4 The score for round 4.
     * @param s5 The score for round 5.
     * @param averageScore The average score of the competitor.
     */
    @Override
    public void updateCompetitorScore(int competitorId, String firstName, String lastName, String level, int s1, int s2, int s3, int s4, int s5, double averageScore) {
        String sql = "UPDATE competitors SET firstName = ?, lastName = ?, level = ?, s1 = ?, s2 = ?, s3 = ?, s4 = ?, s5 = ?, averageScore = ? WHERE competitorId = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, firstName);
            stmt.setString(2, lastName);
            stmt.setString(3, level);
            stmt.setInt(4, s1);
            stmt.setInt(5, s2);
            stmt.setInt(6, s3);
            stmt.setInt(7, s4);
            stmt.setInt(8, s5);
            stmt.setDouble(9, averageScore);
            stmt.setInt(10, competitorId);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    
    
    /**
     * Retrieves a competitor from the database by their competitor ID.
     * @param competitorId The ID of the competitor to be retrieved.
     * @return The Competitor object corresponding to the given ID, or null if not found.
     */
    @Override
    public Competitor getCompetitorById(int competitorId) {
        String sql = "SELECT * FROM competitors WHERE competitorId = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, competitorId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                String firstName = rs.getString("firstName");
                String lastName = rs.getString("lastName");
                String level = rs.getString("level");
                Name name = new Name(firstName, lastName);
                return new Competitor(competitorId, name, level, new int[]{});
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;  // Return null if competitor not found
    }
}
  







































    
//    @Override
//    public List<Competitor> getHighScores() {
//        List<Competitor> topCompetitors = new ArrayList<>();
//        String sql = "SELECT * FROM competitors ORDER BY averageScore DESC LIMIT 5"; // Get top 5 average scores
//        try (Connection conn = DatabaseConnection.getConnection();
//             PreparedStatement stmt = conn.prepareStatement(sql);
//             ResultSet rs = stmt.executeQuery()) {
//            while (rs.next()) {
//                int id = rs.getInt("competitorId");
//                String firstName = rs.getString("firstName");
//                String lastName = rs.getString("lastName");
//                String level = rs.getString("level");
////                double averageScore = rs.getDouble("averageScore");
//                Name name = new Name(firstName, lastName);
//                Competitor competitor = new Competitor(id, name, level, new int[]{});
//                topCompetitors.add(competitor);
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return topCompetitors;
//    }
//}







