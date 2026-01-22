package exceptions;

/**
 * Exception thrown when media data is invalid or fails validation.
 *
 * This exception is thrown when:
 * - Media ID is null or empty
 * - Title is missing
 * - Author/Publisher is invalid
 * - Publication year is unrealistic
 * - Duration/page count is negative
 * - Required fields are null
 */
public class InvalidMediaDataException extends Exception {

    /**
     * Creates a new InvalidMediaDataException with a detailed message.
     * @param message Description of what data is invalid
     */
    public InvalidMediaDataException(String message) {
        super(message);
    }

    /**
     * Creates a new InvalidMediaDataException with a message and root cause.
     * @param message Description of what data is invalid
     * @param cause The underlying exception that caused this error
     */
    public InvalidMediaDataException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Creates an exception for a null or empty field.
     * @param fieldName The name of the field that is invalid
     * @return A new exception with formatted message
     */
    public static InvalidMediaDataException forNullField(String fieldName) {
        return new InvalidMediaDataException("Field '" + fieldName + "' cannot be null or empty");
    }

    /**
     * Creates an exception for an invalid value.
     * @param fieldName The name of the field with invalid value
     * @param value The invalid value
     * @param reason Why the value is invalid
     * @return A new exception with formatted message
     */
    public static InvalidMediaDataException forInvalidValue(String fieldName, Object value, String reason) {
        return new InvalidMediaDataException(
            String.format("Invalid value for field '%s': %s (%s)", fieldName, value, reason)
        );
    }
}
