package finalescape.model;

/**
 * Our own exception (Chapter 10: Exception Handling).
 * Thrown when the player submits an empty answer.
 */
public class InvalidAnswerException extends Exception {
    public InvalidAnswerException(String message) {
        super(message);
    }
}
