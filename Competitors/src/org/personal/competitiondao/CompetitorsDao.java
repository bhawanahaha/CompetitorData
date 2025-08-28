package org.personal.competitiondao;

import java.util.List;
import org.personal.competition.model.Competitor;

/**
 * Interface for handling competitor-related database operations.
 */
public interface CompetitorsDao {

    /**
     * Adds a new competitor to the database.
     *
     * @param competitor The competitor object to be added.
     */
    void addCompetitor(Competitor competitor);

    /**
     * Retrieves a list of all competitors.
     *
     * @return A list of all competitors.
     */
    List<Competitor> getAllCompetitors();

    /**
     * Retrieves a competitor by their unique ID.
     *
     * @param competitorId The ID of the competitor.
     * @return The competitor object if found, otherwise null.
     */
    Competitor getCompetitorById(int competitorId);

    /**
     * Updates the details and scores of an existing competitor.
     *
     * @param competitorId The ID of the competitor to update.
     * @param firstName The updated first name of the competitor.
     * @param lastName The updated last name of the competitor.
     * @param level The updated level of the competitor.
     * @param s1 Score for the first round.
     * @param s2 Score for the second round.
     * @param s3 Score for the third round.
     * @param s4 Score for the fourth round.
     * @param s5 Score for the fifth round.
     * @param averageScore The updated average score of the competitor.
     */
    void updateCompetitorScore(int competitorId, String firstName, String lastName, String level, int s1, int s2, int s3, int s4, int s5, double averageScore);

    /**
     * Retrieves the top 5 competitors based on their average scores.
     *
     * @return A list of the top 5 competitors.
     */
    //List<Competitor> getHighScores();
}
