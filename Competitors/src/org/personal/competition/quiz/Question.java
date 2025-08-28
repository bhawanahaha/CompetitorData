package org.personal.competition.quiz;

import java.util.List;

/**
 * The {@code Question} class represents a quiz question with multiple-choice options.
 * It stores the question text, available options, the correct answer, and the difficulty level.
 * <p>
 * Instances of this class are used to structure quiz data in a standardized format.
 * </p>
 * 
 * @author Your Name
 * @version 1.0
 */
public class Question {
    private String questionText;
    private List<String> options;
    private String correctAnswer;
    private String level;

    /**
     * Constructs a new {@code Question} object with the specified details.
     *
     * @param questionText   the text of the question.
     * @param options        a list of multiple-choice options.
     * @param correctAnswer  the correct answer to the question.
     * @param level          the difficulty level of the question.
     */
    public Question(String questionText, List<String> options, String correctAnswer, String level) {
        this.questionText = questionText;
        this.options = options;
        this.correctAnswer = correctAnswer;
        this.level = level;
    }

    /**
     * Retrieves the text of the question.
     *
     * @return the question text.
     */
    public String getQuestionText() {
        return questionText;
    }

    /**
     * Retrieves the list of multiple-choice options.
     *
     * @return a list of options.
     */
    public List<String> getOptions() {
        return options;
    }

    /**
     * Retrieves the correct answer to the question.
     *
     * @return the correct answer.
     */
    public String getCorrectAnswer() {
        return correctAnswer;
    }

    /**
     * Retrieves the difficulty level of the question.
     *
     * @return the difficulty level.
     */
    public String getLevel() {
        return level;
    }
}
