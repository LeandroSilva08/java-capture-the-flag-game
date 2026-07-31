package Movement.Algoritms;

import java.util.Iterator;

import Entidades.Location;
import Estruturas.Exceptions.ElementNotFoundException;
import Estruturas.Exceptions.EmptyCollectionException;
import Estruturas.Grafo.ArrayUnorderedList;
import Estruturas.Grafo.Network;
import Movement.BotAlgorithm;

/**
 * The {@code D2} class implements {@link BotAlgorithm}.
 * Represents an implementation of the Dijkstra algorithm for pathfinding in a
 * network.
 */
public class D2 implements BotAlgorithm {

    /**
     * Executes the Dijkstra algorithm on the given network to find the shortest
     * path from the start vertex to the target vertex.
     *
     * @param map          the network representing the map or graph.
     * @param startVertex  the starting vertex.
     * @param targetVertex the target vertex.
     * @return an iterator over the locations representing the shortest path.
     * @throws RuntimeException if an exception occurs during the execution of the
     *                          algorithm.
     */
    @Override
    public Iterator<Location> execute(Network<Location> map, Location startVertex, Location targetVertex) {
        try {
            return iteratorDijkstra(map, startVertex, targetVertex);
        } catch (EmptyCollectionException | ElementNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

     /**
     * Performs the Dijkstra algorithm to find the shortest path from the start vertex to the target vertex.
     *
     * @param map           the network representing the map or graph.
     * @param startVertex   the starting vertex.
     * @param targetVertex  the target vertex.
     * @return an iterator over the locations representing the shortest path.
     * @throws ElementNotFoundException if an element is not found in the collection.
     * @throws EmptyCollectionException if the collection is empty.
     */
    private Iterator<Location> iteratorDijkstra(Network<Location> map, Location startVertex, Location targetVertex)
            throws ElementNotFoundException {
        Double[] distance = new Double[map.getVertices().length];
        Boolean[] visited = new Boolean[map.getVertices().length];
        int[] parent = new int[map.getVertices().length];
        ArrayUnorderedList<Location> resultList = new ArrayUnorderedList<>();
        for (int i = 0; i < map.getVertices().length; i++) {
            distance[i] = Double.POSITIVE_INFINITY;
            visited[i] = false;
            parent[i] = -1;
        }
        distance[map.getIndex(startVertex)] = 0.0;

        for (int count = 0; count < map.getVertices().length - 1; count++) {
            int u = minimumDistance(distance, visited);
            visited[u] = true;

            for (int v = 0; v < map.getVertices().length; v++) {
                if (!visited[v] && map.getAdjMatrix()[u][v] != 0 && distance[u] != Double.POSITIVE_INFINITY
                        && distance[u] + map.getAdjMatrix()[u][v] < distance[v]) {
                    distance[v] = distance[u] + map.getAdjMatrix()[u][v];
                    parent[v] = u;
                }
            }
        }

        int targetIndex = map.getIndex(targetVertex);
        while (parent[targetIndex] != -1) {
            resultList.addToFront(map.getVertexAtIndex(targetIndex));
            targetIndex = parent[targetIndex];
        }
        resultList.addToFront(map.getVertexAtIndex(targetIndex));
        return resultList.iterator();
    }

    /**
     * Calculates the minimum distance in the Dijkstra algorithm.
     *
     * @param distance The distance array.
     * @param visited  The array indicating visited vertices.
     * @return The index of the minimum distance.
     */
    private int minimumDistance(Double[] distance, Boolean[] visited) {
        Double min = Double.POSITIVE_INFINITY;
        int minIndex = -1;

        for (int v = 0; v < distance.length; v++) {
            if (!visited[v] && distance[v] <= min) {
                min = distance[v];
                minIndex = v;
            }
        }

        return minIndex;
    }

}