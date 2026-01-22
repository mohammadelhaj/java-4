package models;

import java.util.List;

/**
 * OnlineQuiz class represents interactive quiz-based media for assessment purposes.
 * Extends the abstract Media class and adds specific attributes for quizzes.
 */
public class OnlineQuiz extends Media {
    private static final long serialVersionUID = 1L;

    private int estimatedDuration;
    private String difficultyLevel;

    public OnlineQuiz(String id, String title, String author, int year, String description,
                      int estimatedDuration, String difficultyLevel) {
        super(id, title, author, year, description);
        this.estimatedDuration = estimatedDuration;
        this.difficultyLevel = difficultyLevel;
    }

    public OnlineQuiz(String id, String title, String author, int year, String description,
                      int estimatedDuration, String difficultyLevel, List<String> subjectCodes) {
        super(id, title, author, year, description, subjectCodes);
        this.estimatedDuration = estimatedDuration;
        this.difficultyLevel = difficultyLevel;
    }

    @Override
    public String getType() {
        return "Online Quiz";
    }

    public int getEstimatedDuration() {
        return estimatedDuration;
    }

    public void setEstimatedDuration(int estimatedDuration) {
        this.estimatedDuration = estimatedDuration;
    }

    public String getDifficultyLevel() {
        return difficultyLevel;
    }

    public void setDifficultyLevel(String difficultyLevel) {
        this.difficultyLevel = difficultyLevel;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" - %d min, %s level",
                                                estimatedDuration, difficultyLevel);
    }
}