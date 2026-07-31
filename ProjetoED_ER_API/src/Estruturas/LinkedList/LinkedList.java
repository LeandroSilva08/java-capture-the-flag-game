package Estruturas.LinkedList;
import java.util.Iterator;

import Estruturas.Exceptions.ElementNotFoundException;
import Estruturas.Exceptions.EmptyCollectionException;
import Estruturas.Grafo.LinearNode;
import Estruturas.Interfaces.ListADT;

/**
 * The {@code LinkedList} class implements {@link ListADT}. 
 * The LinkedList class implements a basic singly-linked list.
 * @param <T> the type of data stored in the node.
 */
public class LinkedList<T> implements ListADT<T> {

    protected int count;
    protected LinearNode<T> head, tail;

    /**
     * Adds the specified element to the end of the list.
     *
     * @param element the element to be added to the list.
     */
    public void add(T element) {
        LinearNode<T> newNode = new LinearNode<>(element);

        if (isEmpty()) {
            head = tail = newNode;
        } else {
            tail.setNext(newNode);
            tail = newNode;
        }

        count++;
    }

    /**
     * Creates an empty linked list.
     */
    public LinkedList() {
        count = 0;
        head = tail = null;
    }

    /**
     * Removes the first element in the list and returns a reference to it.
     * Throws an EmptyCollectionException if the list is empty.
     *
     * @return the first element in the list.
     * @throws EmptyCollectionException if the list is empty.
     */
    @Override
    public T removeFirst() throws EmptyCollectionException {

        if (isEmpty())
            throw new EmptyCollectionException("List");

        LinearNode<T> result = head;
        head = head.getNext();
        if (head == null)
            tail = null;
        count--;

        return result.getElement();
    }

    /**
     * Removes the last element in the list and returns a reference to it.
     * Throws an EmptyCollectionException if the list is empty.
     *
     * @return the last element in the list.
     * @throws EmptyCollectionException if the list is empty.
     */
    @Override
    public T removeLast() throws EmptyCollectionException {

        if (isEmpty())
            throw new EmptyCollectionException("List");

        LinearNode<T> previous = null;
        LinearNode<T> current = head;

        while (current.getNext() != null) {
            previous = current;
            current = current.getNext();
        }

        LinearNode<T> result = tail;
        tail = previous;
        if (tail == null)
            head = null;
        else
            tail.setNext(null);
        count--;

        return result.getElement();
    }

    /**
     * Removes the first instance of the specified element from the list if it is found.
     * Returns a reference to the removed element.
     * Throws an EmptyCollectionException if the list is empty.
     * Throws an ElementNotFoundException if the specified element is not found in the list.
     *
     * @param targetElement the element to be removed from the list.
     * @return the removed element.
     * @throws EmptyCollectionException  if the list is empty.
     * @throws ElementNotFoundException if the specified element is not found in the list.
     */
    @Override
    public T remove(T targetElement) throws EmptyCollectionException, ElementNotFoundException {

        if (isEmpty())
            throw new EmptyCollectionException("List");

        boolean found = false;

        LinearNode<T> previous = null;
        LinearNode<T> current = head;

        while (current != null && !found)
            if (targetElement.equals(current.getElement()))
                found = true;
            else {
                previous = current;
                current = current.getNext();
            }

        if (!found)
            throw new ElementNotFoundException("List");

        if (size() == 1)
            head = tail = null;
        else if (current.equals(head))
            head = current.getNext();
        else if (current.equals(tail)) {
            tail = previous;
            tail.setNext(null);
        } else
            previous.setNext(current.getNext());

        count--;

        return current.getElement();
    }

    /**
     * Returns true if the list contains the specified target element.
     *
     * @param targetElement the element to be searched in the list.
     * @return true if the list contains the specified element, false otherwise.
     * @throws EmptyCollectionException if the list is empty.
     */
    @Override
    public boolean contains(T targetElement) throws EmptyCollectionException {

        if (isEmpty())
            throw new EmptyCollectionException("List");

        boolean found = false;

        LinearNode<T> current = head;

        while (current != null && !found)
            if (targetElement.equals(current.getElement()))
                found = true;
            else {
                current = current.getNext();
            }

        return found;
    }

    /**
     * Returns true if the list is empty, false otherwise.
     *
     * @return true if the list is empty, false otherwise.
     */
    @Override
    public boolean isEmpty() {
        return (count == 0);
    }

    /**
     * Returns the number of elements in the list.
     *
     * @return the number of elements in the list.
     */
    @Override
    public int size() {
        return count;
    }

    /**
     * Returns a string representation of the list.
     *
     * @return a string representation of the list.
     */
    @Override
    public String toString() {

        LinearNode<T> current = head;
        StringBuilder result = new StringBuilder();

        while (current != null) {
            result.append(current.getElement()).append("\n");
            current = current.getNext();
        }

        return result.toString();
    }

    /**
     * Returns an iterator for the elements in the list.
     *
     * @return an iterator for the elements in the list.
     */
    @Override
    public Iterator<T> iterator() {
        return new LinkedIterator<T>(head, count);
    }

    /**
     * Returns the first element of the list.
     *
     * @return the first element of the list.
     */
    @Override
    public T first() {
        return head.getElement();
    }

    /**
     * Returns the last element of the list.
     *
     * @return the last element of the list.
     */
    @Override
    public T last() {
        return tail.getElement();
    }

    /**
     * Returns a new LinkedList containing all elements of the current list.
     *
     * @return a new LinkedList containing all elements of the current list.
     */
    public LinkedList<T> getAllElements() {
        LinkedList<T> elementsList = new LinkedList<>();
        LinearNode<T> current = head;

        while (current != null) {
            elementsList.add(current.getElement());
            current = current.getNext();
        }

        return elementsList;
    }
} // class LinkedList
