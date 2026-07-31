package Estruturas.LinkedList;
import java.util.Iterator;
import java.util.NoSuchElementException;

import Estruturas.Grafo.LinearNode;

/**
 * The {@code LinkedIterator} class implements Iterator. 
 * The LinkedIterator class implements an iterator for a linked collection.
 * It provides methods to iterate over the elements in the collection.
 * @param <T> the type of data stored in the node.
 */
public class LinkedIterator<T> implements Iterator<T> {
    private int count; // the number of elements in the collection
    private LinearNode<T> current; // the current position

    /**
     * Constructs a LinkedIterator with the specified collection and size.
     *
     * @param collection the initial node of the collection.
     * @param size       the number of elements in the collection.
     */
    public LinkedIterator(LinearNode<T> collection, int size) {
        current = collection;
        count = size;
    }

    /**
     * Returns true if this iterator has at least one more element to deliver in the iteration.
     *
     * @return true if there is another element, false otherwise.
     */
    @Override
    public boolean hasNext() {
        return (current != null);
    }

    /**
     * Returns the next element in the iteration. If there are no more elements, a NoSuchElementException is thrown.
     *
     * @return the next element in the iteration.
     * @throws NoSuchElementException if there are no more elements.
     */
    @Override
    public T next() {
        if (!hasNext())
            throw new NoSuchElementException();

        T result = current.getElement();
        current = current.getNext();
        return result;
    }

    /**
     * Removes the last element returned by the iterator (optional operation).
     *
     * @throws UnsupportedOperationException if the remove operation is not supported.
     */
    @Override
    public void remove() throws UnsupportedOperationException {
        throw new UnsupportedOperationException();
    }
}
