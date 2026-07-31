package Estruturas.Interfaces;

/**
 * The {@code UnorderedListADT} interface extends {@link ListADT}. 
 * The UnorderedListADT interface represents the basic operations that can be
 * performed on an unordered list data structure, which is a type of list where
 * the order of elements is not specified.
 */
public interface UnorderedListADT<T> extends ListADT<T> {
    /**
     * Adds the specified element to the front of this list.
     *
     * @param element the element to be added to the front of the list.
     */
    public void addToFront(T element);

    /**
     * Adds the specified element to the rear of this list.
     *
     * @param element the element to be added to the rear of the list.
     */
    public void addToRear(T element);

    /**
     * Adds the specified element after the specified target in this list.
     *
     * @param element the element to be added.
     * @param target  the element after which to add the new element.
     */
    public void addAfter(T element, T target);
}
