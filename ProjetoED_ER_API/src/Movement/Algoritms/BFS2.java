package Movement.Algoritms;

import java.util.Iterator;
import Entidades.Location;
import Estruturas.Exceptions.ElementNotFoundException;
import Estruturas.Exceptions.EmptyCollectionException;
import Estruturas.Grafo.ArrayUnorderedList;
import Estruturas.Grafo.LinkedQueue;
import Estruturas.Grafo.Network;
import Movement.BotAlgorithm;

/**
 * The {@code BFS2} class implements {@link BotAlgorithm}.
 *        The BFS2 class represents a breadth-first search algorithm for
 *        pathfinding in a network.
 *        It implements the BotAlgorithm interface.
 */
public class BFS2 implements BotAlgorithm {

    /**
     * Executes the BFS algorithm to find a path between the current position
     *        and the destination in the given network.
     *
     * @param map             the network representing the map or graph.
     * @param currentPosition the current location or vertex.
     * @param destination     the destination location or vertex.
     * @return an iterator over the locations representing the path from the current
     *         position to the destination.
     * @throws RuntimeException if an EmptyCollectionException or
     *                          ElementNotFoundException occurs during execution.
     */
    @Override
    public Iterator<Location> execute(Network<Location> map, Location currentPosition, Location destination) {
        try {
            return iteratorBFS(map, map.getIndex(currentPosition), map.getIndex(destination));
        } catch (EmptyCollectionException | ElementNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Performs a breadth-first search (BFS) traversal on the given network
     *        starting from the specified vertex.
     *        It aims to find the shortest path to the target vertex.
     *
     * @param map         the network representing the map or graph.
     * @param startIndex  the index of the starting vertex.
     * @param targetIndex the index of the target vertex.
     * @return an iterator over the locations representing the shortest path from
     *         the starting vertex to the target vertex.
     * @throws EmptyCollectionException if the traversal encounters an empty
     *                                  collection (e.g., an empty queue).
     */
    private Iterator<Location> iteratorBFS(Network<Location> map, int startIndex, int targetIndex)
            throws EmptyCollectionException {
        int x;
        LinkedQueue<Integer> traversalQueue = new LinkedQueue<>();
        ArrayUnorderedList<Location> resultList = new ArrayUnorderedList<>();
        boolean[] visited = new boolean[map.getVertices().length];
        int[] parent = new int[map.getVertices().length];

        if (!map.indexIsValid(startIndex) || !map.indexIsValid(targetIndex))
            return resultList.iterator();

        for (int i = 0; i < map.getVertices().length; i++) {
            visited[i] = false;
            parent[i] = -1;
        }

        traversalQueue.enqueue(startIndex);
        visited[startIndex] = true;

        while (!traversalQueue.isEmpty()) {
            x = traversalQueue.dequeue();
            if (x == targetIndex) {
                break;
            }
            for (int i = 0; i < map.getVertices().length; i++) {
                if (map.getAdjMatrix()[x][i] != Double.POSITIVE_INFINITY && !visited[i]) {
                    traversalQueue.enqueue(i);
                    visited[i] = true;
                    parent[i] = x;
                }
            }
        }

        // Reconstruct the path
        ArrayUnorderedList<Location> path = reconstructBfsPath(map, parent, startIndex, targetIndex);
        return path.iterator();
    }

    /**
     * Reconstructs the path from the BFS traversal using the parent array.
     *
     * @param map    the network representing the map or graph.
     * @param parent an array representing the parent of each vertex in the BFS
     *               traversal.
     * @param start  the index of the starting vertex.
     * @param target the index of the target vertex.
     * @return an unordered list of locations representing the reconstructed path.
     */
    private ArrayUnorderedList<Location> reconstructBfsPath(Network<Location> map, int[] parent, int start,
            int target) {
        ArrayUnorderedList<Location> path = new ArrayUnorderedList<>();
        int current = target;

        while (current != -1 && current != start) {
            path.addToFront(map.getVertexAtIndex(current));
            current = parent[current];
        }

        // Adiciona o vértice inicial ao caminho
        path.addToFront(map.getVertexAtIndex(start));

        return path;
    }
}
