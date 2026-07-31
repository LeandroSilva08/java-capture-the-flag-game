package Estruturas.Grafo;

import java.util.Iterator;

import Estruturas.Exceptions.ElementNotFoundException;
import Estruturas.Interfaces.BinaryTreeADT;

/**
 * The {@code ArrayBinaryTree} class represents a binary tree implemented using
 * an array structure.
 * @param <T> the type of data stored in the node.
 */
public class ArrayBinaryTree<T> implements BinaryTreeADT<T> {
    protected int count;
    protected T[] tree;
    private final int capacity = 50;

    /**
     * Creates an empty binary tree.
     */
    @SuppressWarnings("unchecked")
    public ArrayBinaryTree() {
        count = 0;
        tree = (T[]) new Object[capacity];
    }

    /**
     * Creates a binary tree with the specified element as its root.
     *
     * @param element the element to be set as the root.
     */
    @SuppressWarnings("unchecked")
    public ArrayBinaryTree(T element) {
        count = 1;
        tree = (T[]) new Object[capacity];
        tree[0] = element;
    }

    /**
     * Private method to expand capacity if full.
     */
    @SuppressWarnings("unchecked")
    protected void expandCapacity() {
        T[] temp = (T[]) new Object[tree.length * 2];

        for (int ct = 0; ct < tree.length; ct++)
            temp[ct] = tree[ct];

        tree = temp;
    }

    /**
     * Removes the left subtree of this binary tree.
     */
    @Override
    public void removeLeftSubtree() {
    }

    /**
     * Removes the right subtree of this binary tree.
     */
    @Override
    public void removeRightSubtree() {
    }

    /**
     * Deletes all nodes from this binary tree.
     */
    @Override
    public void removeAllElements() {
        count = 0;

        for (int ct = 0; ct < tree.length; ct++)
            tree[ct] = null;
    }

    /**
     * Returns true if this binary tree is empty and false otherwise.
     *
     * @return true if the binary tree is empty, false otherwise.
     */
    @Override
    public boolean isEmpty() {
        return (count == 0);
    }

    /**
     * Returns the number of elements in this binary tree.
     *
     * @return the number of elements in the binary tree.
     */
    @Override
    public int size() {
        return count;
    }

    /**
     * Returns true if this tree contains an element that matches the specified
     * target element, and false otherwise.
     *
     * @param targetElement the element to search for in the binary tree.
     * @return true if the target element is found, false otherwise.
     */
    @Override
    public boolean contains(T targetElement) {
        boolean found = false;

        for (int ct = 0; ct < count && !found; ct++)
            if (targetElement.equals(tree[ct]))
                found = true;

        return found;
    }

    /**
     * Returns a reference to the specified target element if it is found in this
     * binary tree.
     * @param targetElement the element to search for in the binary tree.
     * @return the reference to the target element if found.
     * @throws ElementNotFoundException if the target element is not found.
     */
    @Override
    public T find(T targetElement) throws ElementNotFoundException {
        T temp = null;
        boolean found = false;

        for (int ct = 0; ct < count && !found; ct++)
            if (targetElement.equals(tree[ct])) {
                found = true;
                temp = tree[ct];
            }

        if (!found)
            throw new ElementNotFoundException("binary tree");

        return temp;
    }

    /**
     * Returns a string representation of this binary tree.
     *
     * @return a string representation of the binary tree.
     */
    @Override
    public String toString() {
        ArrayUnorderedList<T> templist = new ArrayUnorderedList<T>();
        inorder(0, templist);

        return templist.toString();
    }

    /**
     * Performs an inorder traversal on this binary tree.
     *
     * @return an iterator over the elements in inorder traversal.
     */
    @Override
    public Iterator<T> iteratorInOrder() {
        ArrayUnorderedList<T> templist = new ArrayUnorderedList<T>();
        inorder(0, templist);

        return templist.iterator();
    }

    /**
     * Performs a recursive inorder traversal.
     *
     * @param node     the current node in the traversal.
     * @param templist the list to store elements during traversal.
     */
    protected void inorder(int node, ArrayUnorderedList<T> templist) {
        if (node < tree.length)
            if (tree[node] != null) {
                inorder(node * 2 + 1, templist);
                templist.addToRear(tree[node]);
                inorder((node + 1) * 2, templist);
            }
    }

    /**
     * Performs a preorder traversal on this binary tree.
     *
     * @return an iterator over the elements in preorder traversal.
     */
    @Override
    public Iterator<T> iteratorPreOrder() {
        ArrayUnorderedList<T> templist = new ArrayUnorderedList<T>();
        preorder(0, templist);

        return templist.iterator();
    }

    /**
     * Performs a recursive preorder traversal.
     *
     * @param node     the current node in the traversal.
     * @param templist the list to store elements during traversal.
     */
    protected void preorder(int node, ArrayUnorderedList<T> templist) {
        if (node < tree.length)
            if (tree[node] != null) {
                templist.addToRear(tree[node]);
                inorder(node * 2 + 1, templist);
                inorder((node + 1) * 2, templist);
            }
    }

    /**
     * Performs an postorder traversal on this binary tree.
     *
     * @return an iterator over the elements in postorder traversal.
     */
    @Override
    public Iterator<T> iteratorPostOrder() {
        ArrayUnorderedList<T> templist = new ArrayUnorderedList<T>();
        postorder(0, templist);

        return templist.iterator();
    }

    /**
     * Performs a recursive postorder traversal.
     *
     * @param node     the current node in the traversal.
     * @param templist the list to store elements during traversal.
     */
    protected void postorder(int node, ArrayUnorderedList<T> templist) {
        if (node < tree.length)
            if (tree[node] != null) {
                inorder(node * 2 + 1, templist);
                inorder((node + 1) * 2, templist);
                templist.addToRear(tree[node]);
            }
    }

    /**
     * Performs a levelorder traversal on this binary tree, using a tempList.
     *
     * @return an iterator over the elements in levelorder traversal.
     */
    @Override
    public Iterator<T> iteratorLevelOrder() {
        ArrayUnorderedList<T> tempList = new ArrayUnorderedList<T>();
        int ct = 0; // current number of elements added to list
        int i = 0; // current position in array

        while (ct < count) {
            if (tree[i] != null) {
                tempList.addToRear(tree[i]);
                ct++;
            }
            i++;
        }

        return tempList.iterator();
    }
}