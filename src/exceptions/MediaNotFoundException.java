package exceptions;

/**
 * Exception thrown when a requested media item cannot be found in the library.
 *
 * This exception is typically thrown when:
 * - Searching for media by ID that doesn't exist
 * - Attempting to remove non-existent media
 * - Trying to access media that has been deleted
 */
public class MediaNotFoundException extends Exception {

    /**
     * Creates a new MediaNotFoundException with a detailed message.
     * @param message Description of why the media was not found
     */
    public MediaNotFoundException(String message) {
        super(message);
    }

    /**
     * Creates a new MediaNotFoundException with a message and root cause.
     * @param message Description of why the media was not found
     * @param cause The underlying exception that caused this error
     */
    public MediaNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Creates a MediaNotFoundException for a specific media ID.
     * @param mediaId The ID of the media that was not found
     * @return A new exception with formatted message
     */
    public static MediaNotFoundException forId(String mediaId) {
        return new MediaNotFoundException("Media with ID '" + mediaId + "' not found in library");
    }
}
