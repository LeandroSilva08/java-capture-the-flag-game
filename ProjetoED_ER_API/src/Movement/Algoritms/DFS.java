package Movement.Algoritms;

import java.util.Iterator;

import Entidades.Location;
import Estruturas.Exceptions.ElementNotFoundException;
import Estruturas.Exceptions.EmptyCollectionException;
import Estruturas.Grafo.ArrayUnorderedList;
import Estruturas.Grafo.LinkedStack;
import Estruturas.Grafo.Network;
import Movement.BotAlgorithm;

/**
 * The {@code DFS} class implements {@link BotAlgorithm}.
 *        Represents an implementation of the Depth-First Search (DFS) algorithm
 *        for
 *        pathfinding in a network.
 */
public class DFS implements BotAlgorithm {

    /**
     * Executes the Depth-First Search (DFS) algorithm on the given network
     *        to find
     *        a path from the start vertex to the target vertex.
     *
     * @param map          the network representing the map or graph.
     * @param startVertex  the starting vertex.
     * @param targetVertex the target vertex.
     * @return an iterator over the locations representing the path.
     * @throws RuntimeException if an exception occurs during the execution of the
     *                          algorithm.
     */
    @Override
    public Iterator<Location> execute(Network<Location> map, Location startVertex, Location targetVertex) {
        try {
            return iteratorDFS(map, startVertex, targetVertex);
        } catch (EmptyCollectionException e) {
            throw new RuntimeException(e);
        } catch (ElementNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Performs the Depth-First Search (DFS) algorithm to find a path from
     *        the start vertex to the target vertex.
     *
     * @param map         the network representing the map or graph.
     * @param startIndex  the index of the starting vertex.
     * @param targetIndex the index of the target vertex.
     * @return an iterator over the locations representing the path.
     */
    private Iterator<Location> iteratorDFS2(Network<Location> map, int startIndex, int targetIndex) {
        LinkedStack<Integer> traversalStack = new LinkedStack<Integer>();
        ArrayUnorderedList<Location> resultList = new ArrayUnorderedList<Location>();
        boolean[] visited = new boolean[map.getVertices().length];
        int[] predecessor = new int[map.getVertices().length];

        for (int i = 0; i < map.getVertices().length; i++) {
            visited[i] = false;
            predecessor[i] = -1;
        }

        if (!map.indexIsValid(startIndex) || !map.indexIsValid(targetIndex))
            return resultList.iterator();

        // Inicializa a pilha com o índice do ponto de partida
        traversalStack.push(startIndex);
        visited[startIndex] = true;

        while (!traversalStack.isEmpty()) {
            int currentVertex = traversalStack.pop();
            resultList.addToRear((Location) map.getVertices()[currentVertex]);

            if (currentVertex == targetIndex) {
                break;
            }

            for (int i = 0; i < map.getVertices().length; i++) {
                if (map.getAdjMatrix()[currentVertex][i] < Double.POSITIVE_INFINITY && !visited[i]) {
                    traversalStack.push(i);
                    visited[i] = true;
                    predecessor[i] = currentVertex;
                }
            }
        }

        ArrayUnorderedList<Location> path = buildPath(map, resultList, predecessor, startIndex, targetIndex);
        return path.iterator();
    }

    /**
     * Builds the path based on the predecessor array.
     *
     * @param map         the network representing the map or graph.
     * @param path        the list to store the path.
     * @param predecessor the array containing predecessor information.
     * @param startVertex the index of the starting vertex.
     * @param endVertex   the index of the target vertex.
     * @return the list representing the path.
     */
    private ArrayUnorderedList<Location> buildPath(Network<Location> map, ArrayUnorderedList<Location> path,
            int[] predecessor, int startVertex, int endVertex) {
        int currentVertex = endVertex;
        while (currentVertex != startVertex) {
            path.addToFront((Location) map.getVertices()[currentVertex]);
            currentVertex = predecessor[currentVertex];
        }
        // Adiciona o vértice inicial ao caminho
        path.addToFront((Location) map.getVertices()[startVertex]);
        return path;
    }

    /**
     * Returns an iterator that performs a Depth-First Search (DFS) starting
     *        from the given startVertex to the targetVertex.
     *
     * @param map          the network representing the map or graph.
     * @param startVertex  the starting vertex.
     * @param targetVertex the target vertex.
     * @return an iterator over the locations representing the path.
     */

    private Iterator<Location> iteratorDFS(Network<Location> map, Location startVertex, Location targetVertex) {
        return iteratorDFS2(map, map.getIndex(startVertex), map.getIndex(targetVertex));
    }

}
