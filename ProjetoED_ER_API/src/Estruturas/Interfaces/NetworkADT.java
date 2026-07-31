package Estruturas.Interfaces;

/**
 * The {@code NetworkADT} interface extends {@link GraphADT}.
 * The NetworkADT interface represents the basic operations that can be
 * performed on a network (a weighted graph) data structure.
 */
public interface NetworkADT<T> extends GraphADT<T> {
    /**
     * Inserts an edge between two vertices of this network with the specified weight.
     *
     * @param vertex1 the first vertex.
     * @param vertex2 the second vertex.
     * @param weight  the weight of the edge.
     */
    public void addEdge(T vertex1, T vertex2, double weight);

    /**
     * Returns the weight of the shortest path between two vertices in this network.
     *
     * @param vertex1 the starting vertex.
     * @param vertex2 the target vertex.
     * @return the weight of the shortest path between the vertices.
     */
    public double shortestPathWeight(T vertex1, T vertex2);
}
