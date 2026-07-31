package Estruturas.Grafo;

import Estruturas.Exceptions.EmptyStackException;
import Estruturas.Interfaces.StackADT;

/**
 * The {@code LinkedStack} class implements {@link StackADT}. 
 * Represents a linked stack.
 * @param <T> the type of elements stored in the stack.
 */
public class LinkedStack<T> implements StackADT<T> {
    
    private int count;
    private LinearNode<T> top;

    /**
     * Creates an empty stack.
     */
    public LinkedStack() {
        count = 0;
        top = null;
    }

    /**
     * Adds the specified element to the top of this stack.
     *
     * @param element the element to be added to the stack.
     */
    @Override
    public void push(T element) {
        LinearNode<T> temp = new LinearNode<T>(element);

        temp.setNext(top);
        top = temp;
        count++;
    }

    /**
     * Removes the element at the top of this stack and returns a
     * reference to it. Throws an EmptyStackException if the stack
     * is empty.
     *
     * @return the element at the top of the stack.
     * @throws EmptyStackException if the stack is empty.
     */
    @Override
    public T pop() throws EmptyStackException {
        if (isEmpty())
            throw new EmptyStackException();

        T result = top.getElement();
        top = top.getNext();
        count--;

        return result;
    }

    /**
     * Returns a reference to the element at the top of this stack.
     * The element is not removed from the stack. Throws an
     * EmptyStackException if the stack is empty.
     *
     * @return the element at the top of the stack.
     * @throws EmptyStackException if the stack is empty.
     */
    @Override
    public T peek() throws EmptyStackException {
        if (isEmpty())
            throw new EmptyStackException();

        return top.getElement();
    }

    /**
     * Returns true if this stack is empty and false otherwise.
     *
     * @return true if the stack is empty, false otherwise.
     */
    @Override
    public boolean isEmpty() {
        return (count == 0);
    }

    /**
     * Returns the number of elements in the stack.
     *
     * @return the number of elements in the stack.
     */
    @Override
    public int size() {
        return count;
    }

    /**
     * Returns a string representation of this stack.
     *
     * @return a string representation of the stack.
     */
    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();
        LinearNode<T> current = top;

        while (current != null) {
            result.append(current.getElement().toString()).append("\n");
            current = current.getNext();
        }

        return result.toString();
    }
}