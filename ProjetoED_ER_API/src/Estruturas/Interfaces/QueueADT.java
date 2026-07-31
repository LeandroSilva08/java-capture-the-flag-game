package Estruturas.Interfaces;

/**
 * The QueueADT interface represents the basic operations that can be
 * performed on a queue data structure.
 */
public interface QueueADT<T> {
    /**
     * Adds one element to the rear of the queue.
     *
     * @param element the element to be enqueued.
     */
    public void enqueue(T element);

    /**
     * Removes and returns the element at the front of the queue.
     *
     * @return the element at the front of the queue.
     */
    public T dequeue();

    /**
     * Returns the element at the front of the queue without removing it.
     *
     * @return the element at the front of the queue.
     */
    public T first();

    /**
     * Returns true if the queue contains no elements.
     *
     * @return true if the queue is empty, false otherwise.
     */
    public boolean isEmpty();

    /**
     * Returns the number of elements in the queue.
     *
     * @return the number of elements in the queue.
     */
    public int size();

    /**
     * Returns a string representation of the queue.
     *
     * @return a string representation of the queue.
     */
    public String toString();
}
