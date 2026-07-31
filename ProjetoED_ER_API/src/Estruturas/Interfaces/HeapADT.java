package Estruturas.Interfaces;

/**
 * The {@code HeapADT} interface extends {@link BinaryTreeADT}.
 * The HeapADT interface represents the basic operations that can be
 * performed on a heap, which is a specialized binary tree.
 */
public interface HeapADT<T> extends BinaryTreeADT<T> {
    /**
     * Adds the specified object to this heap.
     *
     * @param obj the object to be added to the heap.
     */
    public void addElement(T obj);

    /**
     * Removes and returns a reference to the element with the
     * lowest value in this heap.
     *
     * @return the element with the lowest value in the heap.
     */
    public T removeMin();

    /**
     * Returns a reference to the element with the lowest value
     * in this heap without removing it.
     *
     * @return the element with the lowest value in the heap.
     */
    public T findMin();
}
