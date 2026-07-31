package Estruturas.Exceptions;

/**
 * The {@code EmptyCollectionException} class represents an exception that is
 * thrown when an operation
 * is performed on an empty collection.
 */
public class EmptyCollectionException extends RuntimeException {

    /**
     * Constructs a new {@code EmptyCollectionException} with a specific message.
     *
     * @param collection the name or type of the collection where the operation was
     *                   attempted.
     */
    public EmptyCollectionException(String collection) {
        super("The " + collection + " is empty.");
    }
}
