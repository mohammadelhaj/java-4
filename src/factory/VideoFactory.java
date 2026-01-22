package factory;

import models.VideoSession;
import models.Media;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Concrete factory for creating VideoSession objects.
 *
 * This factory implements the MediaFactory interface and is responsible
 * for creating VideoSession instances with the appropriate attributes.
 *
 * Required specific attributes:
 * - "durationMinutes": The duration of the video in minutes
 */
public class VideoFactory implements MediaFactory {

    @Override
    public Media createMedia(String title, String author, int year, String description,
                           Map<String, String> specificAttributes) {

        // Validate required specific attributes
        if (specificAttributes == null || !specificAttributes.containsKey("durationMinutes")) {
            throw new IllegalArgumentException(
                "VideoFactory requires 'durationMinutes' in specificAttributes");
        }

        // Parse and validate durationMinutes
        int durationMinutes;
        try {
            durationMinutes = Integer.parseInt(specificAttributes.get("durationMinutes"));
            if (durationMinutes <= 0) {
                throw new IllegalArgumentException("durationMinutes must be positive");
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                "Invalid durationMinutes value: " + specificAttributes.get("durationMinutes"));
        }

        // Generate unique ID for the video
        String id = "VID_" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        // Create and return the video session
        return new VideoSession(id, title, author, year, description, durationMinutes);
    }

    @Override
    public Media createMedia(String title, String author, int year, String description,
                           Map<String, String> specificAttributes, List<String> subjectCodes) {

        // Validate required specific attributes
        if (specificAttributes == null || !specificAttributes.containsKey("durationMinutes")) {
            throw new IllegalArgumentException(
                "VideoFactory requires 'durationMinutes' in specificAttributes");
        }

        // Parse and validate durationMinutes
        int durationMinutes;
        try {
            durationMinutes = Integer.parseInt(specificAttributes.get("durationMinutes"));
            if (durationMinutes <= 0) {
                throw new IllegalArgumentException("durationMinutes must be positive");
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                "Invalid durationMinutes value: " + specificAttributes.get("durationMinutes"));
        }

        // Generate unique ID for the video
        String id = "VID_" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        // Create and return the video session with subject codes
        return new VideoSession(id, title, author, year, description, durationMinutes, subjectCodes);
    }
}