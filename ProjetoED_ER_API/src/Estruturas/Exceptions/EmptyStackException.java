package Estruturas.Exceptions;

/**
 * The {@code EmptyStackException} class represents an exception that is thrown
 * when an operation is performed on an empty stack.
 */
public class EmptyStackException extends RuntimeException {

    /**
     * Constructs a new {@code EmptyStackException} with a default
     * message indicating the stack is empty.
     */
    public EmptyStackException() {
        super("The stack is empty.");
    }

    /**
     * Constructs a new {@code EmptyStackException} with a specific
     * message.
     *
     * @param message the detailed message indicating the cause of the
     * exception.
     */
    public EmptyStackException(String message) {
        super(message);
    }
}
