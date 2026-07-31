package Estruturas.Exceptions;
/**
 * The {@code ElementNotFoundException} class represents an exception that is thrown when a target element
 * is not found in a collection.
 */
public class ElementNotFoundException extends RuntimeException {

    /**
     * Constructs a new {@code ElementNotFoundException} with a specific message.
     *
     * @param collection the name or type of the collection where the element was not found.
     */
    public ElementNotFoundException(String collection) {
        super("The target element is not in this " + collection);
    }
}
