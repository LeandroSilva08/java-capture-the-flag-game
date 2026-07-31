package Estruturas.Grafo;
/**
 * Represents a node in a linear data structure.
 * @param <T> the type of data stored in the node.
 */
public class LinearNode<T> {

    private LinearNode<T> next;
    private T element;

    /**
     * Creates an empty node.
     */
    public LinearNode() {
        next = null;
        element = null;
    }

    /**
     * Creates a node storing the specified element.
     *
     * @param elem the data to be stored in the node.
     */
    public LinearNode(T elem) {
        next = null;
        element = elem;
    }

    /**
     * Returns the node that follows this one.
     *
     * @return the next node.
     */
    public LinearNode<T> getNext() {
        return next;
    }

    /**
     * Sets the node that follows this one.
     *
     * @param node the node to be set as the next node.
     */
    public void setNext(LinearNode<T> node) {
        next = node;
    }

    /**
     * Returns the element stored in this node.
     *
     * @return the element stored in the node.
     */
    public T getElement() {
        return element;
    }

    /**
     * Sets the element stored in this node.
     *
     * @param elem the data to be set as the element.
     */
    public void setElement(T elem) {
        element = elem;
    }
}