package Estruturas.Grafo;

import Estruturas.Exceptions.ElementNotFoundException;
import Estruturas.Interfaces.UnorderedListADT;

/**
 * The {@code ArrayUnorderedList} class extends {@link ArrayList} and implements {@link UnorderedListADT}.
 * It represents an unordered list using an array.
 * @param <T> the type of data stored in the node.
 */
public class ArrayUnorderedList<T> extends ArrayList<T> implements UnorderedListADT<T> {

    /**
     * Creates an empty list using the default capacity.
     */
    public ArrayUnorderedList() {
        super();
    }

    /**
     * Creates an empty list using the specified capacity.
     *
     * @param initialCapacity the initial capacity of the list.
     */
    public ArrayUnorderedList(int initialCapacity) {
        super(initialCapacity);
    }

    /**
     * Adds the specified element to the front of the list.
     *
     * @param element the element to be added to the front.
     */
    @Override
    public void addToFront(T element) {
        if (size() == list.length)
            expandCapacity();

        /** shift elements to make room */
        for (int scan = rear; scan > 0; scan--)
            list[scan] = list[scan - 1];

        list[0] = element;
        rear++;
    }

    /**
     * Adds the specified element to the rear of the list.
     *
     * @param element the element to be added to the rear.
     */
    @Override
    public void addToRear(T element) {
        if (size() == list.length)
            expandCapacity();

        list[rear] = element;
        rear++;
    }

    /**
     * Adds the specified element after the specified target element.
     *
     * @param element the element to be added.
     * @param target  the target element after which the new element will be added.
     * @throws ElementNotFoundException if the target element is not found in the list.
     */
    @Override
    public void addAfter(T element, T target) {
        if (size() == list.length)
            expandCapacity();

        int scan = 0;
        while (scan < rear && !target.equals(list[scan]))
            scan++;

        if (scan == rear)
            throw new ElementNotFoundException("list");

        scan++;
        for (int scan2 = rear; scan2 > scan; scan2--)
            list[scan2] = list[scan2 - 1];

        list[scan] = element;
        rear++;
    }
}
