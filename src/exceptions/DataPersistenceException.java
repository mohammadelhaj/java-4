package exceptions;

/**
 * Exception thrown when data persistence operations (save/load) fail.
 *
 * This exception wraps underlying I/O, serialization, or file system errors
 * to provide a consistent exception handling interface for persistence operations.
 *
 * Common scenarios:
 * - File cannot be written due to permissions
 * - Disk space is full
 * - Serialization fails due to non-serializable objects
 * - File is corrupted or in wrong format
 * - Network storage is unavailable
 */
public class DataPersistenceException extends Exception {

    /**
     * Creates a new DataPersistenceException with a detailed message.
     * @param message Description of the persistence failure
     */
    public DataPersistenceException(String message) {
        super(message);
    }

    /**
     * Creates a new DataPersistenceException with a message and root cause.
     * @param message Description of the persistence failure
     * @param cause The underlying exception that caused this error
     */
    public DataPersistenceException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Creates an exception for save operation failures.
     * @param filename The file that could not be saved
     * @param cause The underlying exception
     * @return A new exception with formatted message
     */
    public static DataPersistenceException forSaveFailure(String filename, Throwable cause) {
        return new DataPersistenceException(
            "Failed to save data to file: " + filename,
            cause
        );
    }

    /**
     * Creates an exception for load operation failures.
     * @param filename The file that could not be loaded
     * @param cause The underlying exception
     * @return A new exception with formatted message
     */
    public static DataPersistenceException forLoadFailure(String filename, Throwable cause) {
        return new DataPersistenceException(
            "Failed to load data from file: " + filename,
            cause
        );
    }
}
