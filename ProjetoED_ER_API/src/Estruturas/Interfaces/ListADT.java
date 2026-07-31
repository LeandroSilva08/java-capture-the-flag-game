package Estruturas.Interfaces;

import java.util.Iterator;

/**
 * The ListADT interface represents the basic operations that can be
 * performed on a list data structure.
 */
public interface ListADT<T> {
   /**
    * Removes and returns the first element from this list.
    *
    * @return the first element from the list.
    */
   public T removeFirst();

   /**
    * Removes and returns the last element from this list.
    *
    * @return the last element from the list.
    */
   public T removeLast();

   /**
    * Removes and returns the specified element from this list.
    *
    * @param element the element to be removed.
    * @return the removed element.
    */
   public T remove(T element);

   /**
    * Returns a reference to the first element on this list.
    *
    * @return the first element on the list.
    */
   public T first();

   /**
    * Returns a reference to the last element on this list.
    *
    * @return the last element on the list.
    */
   public T last();

   /**
    * Returns true if this list contains the specified target element.
    *
    * @param target the target element.
    * @return true if the list contains the target element, false otherwise.
    */
   public boolean contains(T target);

   /**
    * Returns true if this list contains no elements.
    *
    * @return true if the list is empty, false otherwise.
    */
   public boolean isEmpty();

   /**
    * Returns the number of elements in this list.
    *
    * @return the number of elements in the list.
    */
   public int size();

   /**
    * Returns an iterator for the elements in this list.
    *
    * @return an iterator for the elements in the list.
    */
   public Iterator<T> iterator();

   /**
    * Returns a string representation of this list.
    *
    * @return a string representation of the list.
    */
   public String toString();
}
