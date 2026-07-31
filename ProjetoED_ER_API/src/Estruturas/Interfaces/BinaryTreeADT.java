package Estruturas.Interfaces;

import java.util.Iterator;

/**
 * The BinaryTreeADT interface represents the basic operations
 * that can be performed on a binary tree.
 */
public interface BinaryTreeADT<T> {
    /**
     * Removes the left subtree of the root of this binary tree.
     */
    public void removeLeftSubtree();

    /**
     * Removes the right subtree of the root of this binary tree.
     */
    public void removeRightSubtree();

    /**
     * Removes all elements from this binary tree.
     */
    public void removeAllElements();

    /**
     * Returns true if this binary tree is empty and false otherwise.
     *
     * @return true if the binary tree is empty, false otherwise.
     */
    public boolean isEmpty();

    /**
     * Returns the number of elements in this binary tree.
     *
     * @return the number of elements in the binary tree.
     */
    public int size();

    /**
     * Returns true if the binary tree contains an element that matches
     * the specified element and false otherwise.
     *
     * @param targetElement the element to search for in the binary tree.
     * @return true if the binary tree contains the specified element, false otherwise.
     */
    public boolean contains(T targetElement);

    /**
     * Returns a reference to the specified element if it is found in
     * this binary tree. Throws an exception if the specified element
     * is not found.
     *
     * @param targetElement the element to find in the binary tree.
     * @return a reference to the specified element.
     * @throws java.util.NoSuchElementException if the element is not found.
     */
    public T find(T targetElement);

    /**
     * Returns the string representation of the binary tree.
     *
     * @return a string representation of the binary tree.
     */
    public String toString();

    /**
     * Performs an inorder traversal on this binary tree by calling an
     * overloaded, recursive inorder method that starts with the root.
     *
     * @return an iterator for inorder traversal of the binary tree.
     */
    public Iterator<T> iteratorInOrder();

    /**
     * Performs a preorder traversal on this binary tree by calling an
     * overloaded, recursive preorder method that starts with the root.
     *
     * @return an iterator for preorder traversal of the binary tree.
     */
    public Iterator<T> iteratorPreOrder();

    /**
     * Performs a postorder traversal on this binary tree by calling an
     * overloaded, recursive postorder method that starts with the root.
     *
     * @return an iterator for postorder traversal of the binary tree.
     */
    public Iterator<T> iteratorPostOrder();

    /**
     * Performs a levelorder traversal on the binary tree, using a queue.
     *
     * @return an iterator for levelorder traversal of the binary tree.
     */
    public Iterator<T> iteratorLevelOrder();
}
