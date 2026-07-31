package Estruturas.Grafo;
import java.util.Iterator;

import Estruturas.Exceptions.ElementNotFoundException;
import Estruturas.Exceptions.EmptyCollectionException;
import Estruturas.Interfaces.ListADT;

/**
 * The {@code ArrayList} class implements a list using an array.
 * @param <T> the type of data stored in the node.
 */
public class ArrayList<T> implements ListADT<T> {

    protected final int DEFAULT_CAPACITY = 100;
    private final int NOT_FOUND = -1;
    protected int rear;
    protected T[] list;

    /**
     * Creates an empty list using the default capacity.
     */
    @SuppressWarnings("unchecked")
    public ArrayList() {
        rear = 0;
        list = (T[]) (new Object[DEFAULT_CAPACITY]);
    }

    /**
     * Creates an empty list using the specified capacity.
     *
     * @param initialCapacity the initial capacity of the list.
     */
    @SuppressWarnings("unchecked")
    public ArrayList(int initialCapacity) {
        rear = 0;
        list = (T[]) (new Object[initialCapacity]);
    }

    /**
     * Adiciona o elemento especificado ao final da lista.
     *
     * @param element the element to be added to the list.
     */
    public void add(T element) {
        if (rear == list.length) {
            // The list is full, expand the capacity
            expandCapacity();
        }

        list[rear] = element;
        rear++;
    }

    /**
     * Removes and returns the last element in the list.
     *
     * @return the last element in the list.
     * @throws EmptyCollectionException if the list is empty.
     */
    @Override
    public T removeLast() throws EmptyCollectionException {
        T result;

        if (isEmpty())
            throw new EmptyCollectionException("list");

        rear--;
        result = list[rear];
        list[rear] = null;

        return result;
    }

    /**
     * Removes and returns the first element in the list.
     *
     * @return the first element in the list.
     * @throws EmptyCollectionException if the list is empty.
     */
    @Override
    public T removeFirst() throws EmptyCollectionException {
        if (isEmpty())
            throw new EmptyCollectionException("list");

        T result = list[0];
        rear--;
        /** shift the elements */
        for (int scan = 0; scan < rear; scan++)
            list[scan] = list[scan + 1];

        list[rear] = null;

        return result;
    }

    /**
     * Removes and returns the specified element.
     *
     * @param element the element to be removed.
     * @return the removed element.
     * @throws ElementNotFoundException if the specified element is not found in the list.
     */
    @Override
    public T remove(T element) {
        T result;
        int index = find(element);

        if (index == NOT_FOUND)
            throw new ElementNotFoundException("list");

        result = list[index];
        rear--;
        /** shift the appropriate elements */
        for (int scan = index; scan < rear; scan++)
            list[scan] = list[scan + 1];

        list[rear] = null;

        return result;
    }

    /**
     * Returns a reference to the element at the front of the list.
     * The element is not removed from the list.
     *
     * @return the first element in the list.
     * @throws EmptyCollectionException if the list is empty.
     */
    @Override
    public T first() throws EmptyCollectionException {
        if (isEmpty())
            throw new EmptyCollectionException("list");

        return list[0];
    }

    /**
     * Returns a reference to the element at the rear of the list.
     * The element is not removed from the list.
     *
     * @return the last element in the list.
     * @throws EmptyCollectionException if the list is empty.
     */
    @Override
    public T last() throws EmptyCollectionException {
        if (isEmpty())
            throw new EmptyCollectionException("list");

        return list[rear - 1];
    }

    /**
     * Returns true if this list contains the specified element.
     *
     * @param target the element to check for.
     * @return true if the element is found, false otherwise.
     */
    @Override
    public boolean contains(T target) {
        return (find(target) != NOT_FOUND);
    }

    /**
     * Returns the array index of the specified element, or the constant NOT_FOUND if it is not found.
     *
     * @param target the element to find.
     * @return the index of the element if found, NOT_FOUND otherwise.
     */
    private int find(T target) {
        int scan = 0, result = NOT_FOUND;
        boolean found = false;

        if (!isEmpty())
            while (!found && scan < rear)
                if (target.equals(list[scan]))
                    found = true;
                else
                    scan++;

        if (found)
            result = scan;

        return result;
    }

    /**
     * Returns true if this list is empty and false otherwise.
     *
     * @return true if the list is empty, false otherwise.
     */
    @Override
    public boolean isEmpty() {
        return (rear == 0);
    }

    /**
     * Returns the number of elements currently in this list.
     *
     * @return the number of elements in the list.
     */
    @Override
    public int size() {
        return rear;
    }

    /**
     * Returns an iterator for the elements currently in this list.
     *
     * @return an iterator for the elements in the list.
     */
    @Override
    public Iterator<T> iterator() {
        return new ArrayIterator<T>(list, rear);
    }

    /**
     * Returns a string representation of this list.
     *
     * @return a string representation of the list.
     */
    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();

        for (int scan = 0; scan < rear; scan++)
            result.append(list[scan].toString()).append("\n");

        return result.toString();
    }

    /**
     * Creates a new array to store the contents of the list with twice the capacity of the old one.
     */
    @SuppressWarnings("unchecked")
    protected void expandCapacity() {
        T[] larger = (T[]) (new Object[list.length * 2]);

        for (int scan = 0; scan < list.length; scan++)
            larger[scan] = list[scan];

        list = larger;
    }

    /**
     * Gets the element at the specified index in the list.
     *
     * @param index the index of the element to retrieve.
     * @return the element at the specified index.
     */
    public T get(int index) {
        return list[index];
    }
}