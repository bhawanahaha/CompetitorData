package org.personal.competition.model;

/**
 * Represents a competitor in the competition.
 * The Competitor class holds information about the competitor's ID, name, level, and scores.
 * It provides methods to access the competitor's details and calculate their overall score.
 */
public class Competitor {
    
    private int competitorId;
    private Name name;
    private String level;
    private int[] scores;

    /**
     * Constructs a Competitor object with the specified competitor ID, name, level, and scores.
     * 
     * @param competitorId The unique ID of the competitor.
     * @param name The name of the competitor (an instance of the Name class).
     * @param level The level of the competitor (e.g., beginner, intermediate, advanced).
     * @param scores An array of scores representing the competitor's performance in each round.
     */
    public Competitor(int competitorId, Name name, String level, int[] scores) {
        this.competitorId = competitorId;
        this.name = name;
        this.level = level;
        this.scores = scores;
    }

    /**
     * Constructs a Competitor object with the specified competitor ID, name, level, and scores.
     * This constructor is a placeholder and should be properly implemented.
     * 
     * @param competitorId2 The competitor ID (unused in this constructor).
     * @param name2 The name of the competitor (unused in this constructor).
     * @param level2 The level of the competitor (unused in this constructor).
     * @param scores2 The scores of the competitor (unused in this constructor).
     */
    public Competitor(int competitorId2, String name2, String level2, int[] scores2) {
        // TODO Auto-generated constructor stub
    }

    /**
     * Gets the unique competitor ID.
     * 
     * @return The competitor ID.
     */
    public int getCompetitorId() {
        return competitorId;
    }

    /**
     * Gets the name of the competitor.
     * 
     * @return The Name object representing the competitor's name.
     */
    public Name getName() {
        return name;
    }

    /**
     * Gets the level of the competitor.
     * 
     * @return The level of the competitor (e.g., beginner, intermediate, advanced).
     */
    public String getLevel() {
        return level;
    }

    /**
     * Gets the scores of the competitor in the competition.
     * 
     * @return An array of scores representing the competitor's performance in each round.
     */
    public int[] getScores() {
        return scores;
    }

    /**
     * Calculates and returns the overall score of the competitor by averaging their scores.
     * 
     * @return The overall score of the competitor.
     */
   
    public double getOverallScore() {
        int total = 0;
        for (int score : scores) {
            total += score;
        }
        return (double) total / scores.length;
    }

    /**
     * Returns a string with the full details of the competitor, including the competitor ID,
     * name, level, and overall score.
     * 
     * @return A string representing the full details of the competitor.
     */
    public String getFullDetails() {
        return "Competitor ID: " + competitorId + ", Name: " + name.getFullName() + ", Level: " + level  + ", Overall Score: " + getOverallScore();
    }

    /**
     * Returns a string with the short details of the competitor, including the competitor ID,
     * the first letter of the competitor's name, and the overall score.
     * 
     * @return A string representing the short details of the competitor.
     */
    public String getShortDetails() {
        return "CN " + competitorId + " (" + name.getFullName().charAt(0) + ") has an overall score of " + getOverallScore();
    }
}
