package Movement.Algoritms;

import Entidades.Location;
import Estruturas.Exceptions.ElementNotFoundException;
import Estruturas.Exceptions.EmptyCollectionException;

import Estruturas.Grafo.Network;

import java.util.Iterator;
import Movement.BotAlgorithm;

/**
 * The {@code MinimumSpanningTree} class implements {@link BotAlgorithm}.
 *        Represents an algorithm to find the Minimum Spanning Tree (MST) in a
 *        network.
 */
public class MinimumSpanningTree implements BotAlgorithm {

    /**
     * Executes the Minimum Spanning Tree (MST) algorithm on the given
     *        network to
     *        find a path from the start vertex to the target vertex.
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
            return iteratorShortestPath(map, startVertex, targetVertex);
        } catch (EmptyCollectionException | ElementNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Finds the Minimum Spanning Tree (MST) and returns an iterator over the
     *        locations in the tree.
     *
     * @param map         the network representing the map or graph.
     * @param startIndex  the starting vertex.
     * @param targetIndex the target vertex.
     * @return an iterator over the locations representing the Minimum Spanning Tree
     *         (MST).
     */
    private Iterator<Location> iteratorShortestPath(Network<Location> map, Location startIndex, Location targetIndex) {
        Network<Location> mst = map.mstNetwork();
        DFS dfs = new DFS();
        return dfs.execute(mst, startIndex, targetIndex);
    }

}
