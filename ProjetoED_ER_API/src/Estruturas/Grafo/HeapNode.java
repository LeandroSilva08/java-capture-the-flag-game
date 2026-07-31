package Estruturas.Grafo;

/**
 * Represents a node in a binary heap, extending BinaryTreeNode.
 * @param <T> the type of data stored in the node.
 */
public class HeapNode<T> extends BinaryTreeNode<T> {
    protected HeapNode<T> parent;

    /**
     * Creates a new heap node with the specified data.
     *
     * @param obj the data to be stored in the node.
     */
    HeapNode(T obj) {
        super(obj);
        parent = null;
    }
}
