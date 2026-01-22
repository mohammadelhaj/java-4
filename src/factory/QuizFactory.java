package factory;

import models.OnlineQuiz;
import models.Media;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Concrete factory for creating OnlineQuiz objects.
 *
 * This factory implements the MediaFactory interface and is responsible
 * for creating OnlineQuiz instances with the appropriate attributes.
 *
 * Required specific attributes:
 * - "estimatedDuration": The estimated duration to complete the quiz in minutes
 * - "difficultyLevel": The difficulty level of the quiz (e.g., "Easy", "Intermediate", "Hard")
 */
public class QuizFactory implements MediaFactory {

    @Override
    public Media createMedia(String title, String author, int year, String description,
                           Map<String, String> specificAttributes) {

        // Validate required specific attributes
        if (specificAttributes == null) {
            throw new IllegalArgumentException(
                "QuizFactory requires specificAttributes with 'estimatedDuration' and 'difficultyLevel'");
        }

        if (!specificAttributes.containsKey("estimatedDuration")) {
            throw new IllegalArgumentException(
                "QuizFactory requires 'estimatedDuration' in specificAttributes");
        }

        if (!specificAttributes.containsKey("difficultyLevel")) {
            throw new IllegalArgumentException(
                "QuizFactory requires 'difficultyLevel' in specificAttributes");
        }

        // Parse and validate estimatedDuration
        int estimatedDuration;
        try {
            estimatedDuration = Integer.parseInt(specificAttributes.get("estimatedDuration"));
            if (estimatedDuration <= 0) {
                throw new IllegalArgumentException("estimatedDuration must be positive");
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                "Invalid estimatedDuration value: " + specificAttributes.get("estimatedDuration"));
        }

        // Validate and get difficultyLevel
        String difficultyLevel = specificAttributes.get("difficultyLevel");
        if (difficultyLevel == null || difficultyLevel.trim().isEmpty()) {
            throw new IllegalArgumentException("difficultyLevel cannot be null or empty");
        }

        // Generate unique ID for the quiz
        String id = "QUIZ_" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        // Create and return the online quiz
        return new OnlineQuiz(id, title, author, year, description, estimatedDuration, difficultyLevel);
    }

    @Override
    public Media createMedia(String title, String author, int year, String description,
                           Map<String, String> specificAttributes, List<String> subjectCodes) {

        // Validate required specific attributes
        if (specificAttributes == null) {
            throw new IllegalArgumentException(
                "QuizFactory requires specificAttributes with 'estimatedDuration' and 'difficultyLevel'");
        }

        if (!specificAttributes.containsKey("estimatedDuration")) {
            throw new IllegalArgumentException(
                "QuizFactory requires 'estimatedDuration' in specificAttributes");
        }

        if (!specificAttributes.containsKey("difficultyLevel")) {
            throw new IllegalArgumentException(
                "QuizFactory requires 'difficultyLevel' in specificAttributes");
        }

        // Parse and validate estimatedDuration
        int estimatedDuration;
        try {
            estimatedDuration = Integer.parseInt(specificAttributes.get("estimatedDuration"));
            if (estimatedDuration <= 0) {
                throw new IllegalArgumentException("estimatedDuration must be positive");
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                "Invalid estimatedDuration value: " + specificAttributes.get("estimatedDuration"));
        }

        // Validate and get difficultyLevel
        String difficultyLevel = specificAttributes.get("difficultyLevel");
        if (difficultyLevel == null || difficultyLevel.trim().isEmpty()) {
            throw new IllegalArgumentException("difficultyLevel cannot be null or empty");
        }

        // Generate unique ID for the quiz
        String id = "QUIZ_" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        // Create and return the online quiz with subject codes
        return new OnlineQuiz(id, title, author, year, description, estimatedDuration, difficultyLevel, subjectCodes);
    }
}