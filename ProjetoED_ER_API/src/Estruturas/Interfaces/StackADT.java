package Estruturas.Interfaces;

/**
 * The StackADT interface represents the basic operations that can be
 * performed on a stack data structure.
 */
public interface StackADT<T> {
    /**
     * Adds one element to the top of this stack.
     *
     * @param element the element to be pushed onto the stack.
     */
    public void push(T element);

    /**
     * Removes and returns the top element from this stack.
     *
     * @return the element at the top of the stack.
     */
    public T pop();

    /**
     * Returns the top element of this stack without removing it.
     *
     * @return the element at the top of the stack.
     */
    public T peek();

    /**
     * Returns true if this stack contains no elements.
     *
     * @return true if the stack is empty, false otherwise.
     */
    public boolean isEmpty();

    /**
     * Returns the number of elements in this stack.
     *
     * @return the number of elements in the stack.
     */
    public int size();

    /**
     * Returns a string representation of this stack.
     *
     * @return a string representation of the stack.
     */
    public String toString();
}
