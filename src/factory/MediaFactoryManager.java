package factory;

import models.Media;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * MediaFactoryManager manages all media factories and provides a unified interface
 * for creating different types of media objects.
 *
 * This class implements the Factory Method pattern at a higher level by:
 * - Managing a registry of concrete factories
 * - Delegating creation requests to appropriate factories
 * - Providing a simple interface for clients to create media without knowing concrete types
 *
 * Benefits:
 * - Adding new media types only requires creating a new factory and registering it
 * - Client code doesn't need to know about specific factory classes
 * - Centralized factory management
 * - Easy to extend without modifying existing code (Open/Closed Principle)
 */
public class MediaFactoryManager {

    private final Map<String, MediaFactory> factories;

    /**
     * Constructor initializes the factory manager and registers all available factories.
     */
    public MediaFactoryManager() {
        this.factories = new HashMap<>();
        initializeFactories();
    }

    /**
     * Registers all available media factories.
     * To add a new media type, simply add a new factory registration here.
     */
    private void initializeFactories() {
        registerFactory("document", new DocumentFactory());
        registerFactory("video", new VideoFactory());
        registerFactory("quiz", new QuizFactory());
    }

    /**
     * Registers a factory for a specific media type.
     * This method allows for dynamic registration of new factories.
     *
     * @param mediaType The type identifier for the media (e.g., "document", "video")
     * @param factory The factory instance to handle creation for this media type
     */
    public void registerFactory(String mediaType, MediaFactory factory) {
        if (mediaType == null || mediaType.trim().isEmpty()) {
            throw new IllegalArgumentException("Media type cannot be null or empty");
        }
        if (factory == null) {
            throw new IllegalArgumentException("Factory cannot be null");
        }
        factories.put(mediaType.toLowerCase(), factory);
    }

    /**
     * Creates a media object using the appropriate factory.
     *
     * @param mediaType The type of media to create ("document", "video", "quiz")
     * @param title The title of the media
     * @param author The author/creator of the media
     * @param year The year of publication/creation
     * @param description A description of the media content
     * @param specificAttributes Media-type-specific attributes
     * @return A new Media object of the requested type
     * @throws IllegalArgumentException if the media type is not supported
     */
    public Media createMedia(String mediaType, String title, String author, int year,
                           String description, Map<String, String> specificAttributes) {

        if (mediaType == null || mediaType.trim().isEmpty()) {
            throw new IllegalArgumentException("Media type cannot be null or empty");
        }

        String normalizedType = mediaType.toLowerCase().trim();
        MediaFactory factory = factories.get(normalizedType);

        if (factory == null) {
            throw new IllegalArgumentException(
                "Unsupported media type: " + mediaType + ". Supported types: " +
                factories.keySet().toString());
        }

        return factory.createMedia(title, author, year, description, specificAttributes);
    }

    /**
     * Creates a media object using the appropriate factory with subject codes.
     *
     * @param mediaType The type of media to create ("document", "video", "quiz")
     * @param title The title of the media
     * @param author The author/creator of the media
     * @param year The year of publication/creation
     * @param description A description of the media content
     * @param specificAttributes Media-type-specific attributes
     * @param subjectCodes List of subject codes this media belongs to
     * @return A new Media object of the requested type
     * @throws IllegalArgumentException if the media type is not supported
     */
    public Media createMedia(String mediaType, String title, String author, int year,
                           String description, Map<String, String> specificAttributes, List<String> subjectCodes) {

        if (mediaType == null || mediaType.trim().isEmpty()) {
            throw new IllegalArgumentException("Media type cannot be null or empty");
        }

        String normalizedType = mediaType.toLowerCase().trim();
        MediaFactory factory = factories.get(normalizedType);

        if (factory == null) {
            throw new IllegalArgumentException(
                "Unsupported media type: " + mediaType + ". Supported types: " +
                factories.keySet().toString());
        }

        return factory.createMedia(title, author, year, description, specificAttributes, subjectCodes);
    }

    /**
     * Gets all registered media types.
     *
     * @return A set of all supported media type identifiers
     */
    public java.util.Set<String> getSupportedMediaTypes() {
        return new java.util.HashSet<>(factories.keySet());
    }

    /**
     * Checks if a media type is supported.
     *
     * @param mediaType The media type to check
     * @return true if the type is supported, false otherwise
     */
    public boolean isMediaTypeSupported(String mediaType) {
        if (mediaType == null) return false;
        return factories.containsKey(mediaType.toLowerCase().trim());
    }
}