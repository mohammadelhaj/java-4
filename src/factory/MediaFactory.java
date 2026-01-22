package factory;

import models.Media;
import java.util.List;
import java.util.Map;

/**
 * Factory Method pattern interface for creating Media objects.
 *
 * This interface defines the contract for all media factories.
 * Each concrete factory implementation will create a specific type of media.
 *
 * Benefits of this pattern:
 * - Easy to add new media types without modifying existing code
 * - Encapsulates object creation logic
 * - Promotes loose coupling between client code and concrete classes
 * - Follows the Open/Closed principle (open for extension, closed for modification)
 */
public interface MediaFactory {

    /**
     * Creates a media object with the specified attributes.
     *
     * @param title The title of the media
     * @param author The author/creator of the media
     * @param year The year of publication/creation
     * @param description A description of the media content
     * @param specificAttributes A map containing media-type-specific attributes
     *                          (e.g., "numberOfPages" for documents, "durationMinutes" for videos)
     * @return A new Media object of the appropriate type
     * @throws IllegalArgumentException if required specific attributes are missing or invalid
     */
    Media createMedia(String title, String author, int year, String description,
                     Map<String, String> specificAttributes);

    /**
     * Creates a media object with the specified attributes and subject codes.
     *
     * @param title The title of the media
     * @param author The author/creator of the media
     * @param year The year of publication/creation
     * @param description A description of the media content
     * @param specificAttributes A map containing media-type-specific attributes
     * @param subjectCodes List of subject codes this media belongs to
     * @return A new Media object of the appropriate type
     * @throws IllegalArgumentException if required specific attributes are missing or invalid
     */
    Media createMedia(String title, String author, int year, String description,
                     Map<String, String> specificAttributes, List<String> subjectCodes);
}