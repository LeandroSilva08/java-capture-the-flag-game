package Estruturas.Interfaces;

import java.util.Iterator;

/**
 * The GraphADT interface represents the basic operations that can be
 * performed on a graph.
 */
public interface GraphADT<T> {
    /**
     * Adds a vertex to this graph, associating the object with the vertex.
     *
     * @param vertex the vertex to be added to the graph.
     */
    public void addVertex(T vertex);

    /**
     * Removes a single vertex with the given value from this graph.
     *
     * @param vertex the vertex to be removed from the graph.
     */
    public void removeVertex(T vertex);

    /**
     * Inserts an edge between two vertices of this graph.
     *
     * @param vertex1 the first vertex.
     * @param vertex2 the second vertex.
     */
    public void addEdge(T vertex1, T vertex2);

    /**
     * Removes an edge between two vertices of this graph.
     *
     * @param vertex1 the first vertex.
     * @param vertex2 the second vertex.
     */
    public void removeEdge(T vertex1, T vertex2);

    /**
     * Returns a breadth-first iterator starting with the given vertex.
     *
     * @param startVertex the vertex to start the breadth-first traversal.
     * @return an iterator for breadth-first traversal.
     */
    public Iterator<T> iteratorBFS(T startVertex);

    /**
     * Returns a depth-first iterator starting with the given vertex.
     *
     * @param startVertex the vertex to start the depth-first traversal.
     * @return an iterator for depth-first traversal.
     */
    public Iterator<T> iteratorDFS(T startVertex);

    /**
     * Returns an iterator that contains the shortest path between
     * the two vertices.
     *
     * @param startVertex the starting vertex of the path.
     * @param targetVertex the target vertex of the path.
     * @return an iterator for the shortest path between the vertices.
     */
    public Iterator<T> iteratorShortestPath(T startVertex, T targetVertex);

    /**
     * Returns true if this graph is empty, false otherwise.
     *
     * @return true if the graph is empty, false otherwise.
     */
    public boolean isEmpty();

    /**
     * Returns true if this graph is connected, false otherwise.
     *
     * @return true if the graph is connected, false otherwise.
     */
    public boolean isConnected();

    /**
     * Returns the number of vertices in this graph.
     *
     * @return the number of vertices in the graph.
     */
    public int size();

    /**
     * Returns a string representation of the adjacency matrix.
     *
     * @return a string representation of the adjacency matrix.
     */
    public String toString();
}
