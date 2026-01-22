package exceptions;

/**
 * Exception thrown when user authentication fails.
 *
 * This exception is thrown when:
 * - Username is not found in the system
 * - Password does not match stored credentials
 * - Account is locked or disabled
 * - Authentication service is unavailable
 */
public class AuthenticationException extends Exception {

    /**
     * Creates a new AuthenticationException with a detailed message.
     * @param message Description of why authentication failed
     */
    public AuthenticationException(String message) {
        super(message);
    }

    /**
     * Creates a new AuthenticationException with a message and root cause.
     * @param message Description of why authentication failed
     * @param cause The underlying exception that caused this error
     */
    public AuthenticationException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Creates an exception for invalid credentials.
     * @param username The username that failed authentication
     * @return A new exception with formatted message (doesn't reveal if user exists)
     */
    public static AuthenticationException invalidCredentials(String username) {
        // Don't reveal whether username exists for security
        return new AuthenticationException("Invalid username or password");
    }

    /**
     * Creates an exception for user not found.
     * @param username The username that was not found
     * @return A new exception with formatted message
     */
    public static AuthenticationException userNotFound(String username) {
        return new AuthenticationException("User '" + username + "' not found in system");
    }
}
