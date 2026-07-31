package Estruturas.Grafo;
import java.util.Iterator;

import Estruturas.Exceptions.ElementNotFoundException;
import Estruturas.Interfaces.BinaryTreeADT;

/**
 * The {@code LinkedBinaryTree} class implements {@link BinaryTreeADT}.
 * Represents a linked binary tree.
 * @param <T> the type of elements stored in the tree.
 */
public class LinkedBinaryTree<T> implements BinaryTreeADT<T> {

    protected int count;
    protected BinaryTreeNode<T> root;

    /**
     * Creates an empty binary tree.
     */
    public LinkedBinaryTree() {
        count = 0;
        root = null;
    }

    /**
     * Creates a binary tree with the specified element as its root.
     *
     * @param element the element to be set as the root.
     */
    public LinkedBinaryTree(T element) {
        count = 1;
        root = new BinaryTreeNode<T>(element);
    }

    /**
     * Constructs a binary tree from the specified element and two subtrees.
     *
     * @param element       the element to be set as the root.
     * @param leftSubtree   the left subtree.
     * @param rightSubtree  the right subtree.
     */
    public LinkedBinaryTree(T element, LinkedBinaryTree<T> leftSubtree,
            LinkedBinaryTree<T> rightSubtree) {
        root = new BinaryTreeNode<T>(element);
        count = 1;

        if (leftSubtree != null) {
            count += leftSubtree.size();
            root.left = leftSubtree.root;
        } else
            root.left = null;

        if (rightSubtree != null) {
            count += rightSubtree.size();
            root.right = rightSubtree.root;
        } else
            root.right = null;
    }

    /**
     * Removes the left subtree of this binary tree.
     */
    @Override
    public void removeLeftSubtree() {
        if (root.left != null)
            count -= root.left.numChildren() + 1;
        root.left = null;
    }

    /**
     * Removes the right subtree of this binary tree.
     */
    @Override
    public void removeRightSubtree() {
        if (root.right != null)
            count -= root.right.numChildren() + 1;
        root.right = null;
    }

    /**
     * Deletes all nodes from this binary tree.
     */
    @Override
    public void removeAllElements() {
        count = 0;
        root = null;
    }

    /**
     * Returns true if this binary tree is empty and false otherwise.
     *
     * @return true if the tree is empty, false otherwise.
     */
    @Override
    public boolean isEmpty() {
        return (count == 0);
    }

    /**
     * Returns the number of elements in this binary tree.
     *
     * @return the number of elements.
     */
    @Override
    public int size() {
        return count;
    }

    /**
     * Returns true if this tree contains an element that matches the
     * specified target element and false otherwise.
     *
     * @param targetElement the element to search for.
     * @return true if the element is found, false otherwise.
     */
    @Override
    public boolean contains(T targetElement) {
        T temp;
        boolean found = false;

        try {
            temp = find(targetElement);
            found = true;
        } catch (ElementNotFoundException e) {
            found = false;
        }

        return found;
    }

    /**
     * Returns a reference to the specified target element if it is found
     * in this binary tree. Throws an ElementNotFoundException if the
     * specified target element is not found in the binary tree.
     *
     * @param targetElement the element to search for.
     * @return the element if found.
     * @throws ElementNotFoundException if the element is not found.
     */
    @Override
    public T find(T targetElement) throws ElementNotFoundException {
        BinaryTreeNode<T> current = findAgain(targetElement, root);

        if (current == null)
            throw new ElementNotFoundException("binary tree");

        return current.element;
    }

    /**
     * Returns a reference to the specified target element if it is found
     * in this binary tree.
     *
     * @param targetElement the element to search for.
     * @param next the current node being checked.
     * @return the node containing the element if found, null otherwise.
     */
    private BinaryTreeNode<T> findAgain(T targetElement,
            BinaryTreeNode<T> next) {
        if (next == null)
            return null;

        if (next.element.equals(targetElement))
            return next;

        BinaryTreeNode<T> temp = findAgain(targetElement, next.left);

        if (temp == null)
            temp = findAgain(targetElement, next.right);

        return temp;
    }

    /**
     * Returns a string representation of this binary tree.
     *
     * @return a string representation of the tree.
     */
    @Override
    public String toString() {
        ArrayUnorderedList<T> tempList = new ArrayUnorderedList<T>();
        preorder(root, tempList);

        return tempList.toString();
    }

    /**
     * Performs an inorder traversal on this binary tree.
     *
     * @return an iterator over the elements in in-order traversal.
     */
    @Override
    public Iterator<T> iteratorInOrder() {
        ArrayUnorderedList<T> tempList = new ArrayUnorderedList<T>();
        inorder(root, tempList);

        return tempList.iterator();
    }

    /**
     * Performs a recursive inorder traversal.
     *
     * @param node the current node in the traversal.
     * @param tempList the list to store the elements.
     */
    protected void inorder(BinaryTreeNode<T> node,
            ArrayUnorderedList<T> tempList) {
        if (node != null) {
            inorder(node.left, tempList);
            tempList.addToRear(node.element);
            inorder(node.right, tempList);
        }
    }

    /**
     * Performs a preorder traversal on this binary tree.
     *
     * @return an iterator over the elements in pre-order traversal.
     */
    @Override
    public Iterator<T> iteratorPreOrder() {
        ArrayUnorderedList<T> tempList = new ArrayUnorderedList<T>();
        preorder(root, tempList);

        return tempList.iterator();
    }

    /**
     * Performs a recursive preorder traversal.
     *
     * @param node the current node in the traversal.
     * @param tempList the list to store the elements.
     */
    protected void preorder(BinaryTreeNode<T> node,
            ArrayUnorderedList<T> tempList) {
        if (node != null) {
            tempList.addToRear(node.element);
            preorder(node.left, tempList);
            preorder(node.right, tempList);
        }
    }

    /**
     * Performs a postorder traversal on this binary tree.
     *
     * @return an iterator over the elements in post-order traversal.
     */
    @Override
    public Iterator<T> iteratorPostOrder() {
        ArrayUnorderedList<T> tempList = new ArrayUnorderedList<T>();
        postorder(root, tempList);

        return tempList.iterator();
    }

    /**
     * Performs a recursive postorder traversal.
     *
     * @param node the current node in the traversal.
     * @param tempList the list to store the elements.
     */
    protected void postorder(BinaryTreeNode<T> node,
            ArrayUnorderedList<T> tempList) {
        if (node != null) {
            postorder(node.left, tempList);
            postorder(node.right, tempList);
            tempList.addToRear(node.element);
        }
    }

    /**
     * Performs a level-order traversal on this binary tree.
     *
     * @return an iterator over the elements in level-order traversal.
     */
    @Override
    public Iterator<T> iteratorLevelOrder() {
        ArrayUnorderedList<BinaryTreeNode<T>> nodes = new ArrayUnorderedList<BinaryTreeNode<T>>();
        ArrayUnorderedList<T> tempList = new ArrayUnorderedList<T>();
        BinaryTreeNode<T> current;

        nodes.addToRear(root);

        while (!nodes.isEmpty()) {
            current = nodes.removeFirst();

            if (current != null) {
                tempList.addToRear(current.element);
                if (current.left != null)
                    nodes.addToRear(current.left);
                if (current.right != null)
                    nodes.addToRear(current.right);
            } else
                tempList.addToRear(null);
        }

        return tempList.iterator();
    }
}