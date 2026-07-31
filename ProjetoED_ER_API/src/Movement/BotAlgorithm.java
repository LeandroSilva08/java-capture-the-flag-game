package Movement;

import java.util.Iterator;
import Entidades.Location;
import Estruturas.Grafo.Network;

/**
 * The BotAlgorithm interface represents an algorithm for pathfinding or movement in a network.
 */
public interface BotAlgorithm {

    /**
     * Executes the algorithm to find a path between the start and target locations in the given network.
     *
     * @param map           the network representing the map or graph.
     * @param startVertex   the starting location or vertex.
     * @param targetVertex  the target location or vertex.
     * @return an iterator over the locations representing the path from start to target.
     */
    public Iterator<Location> execute(Network<Location> map, Location startVertex, Location targetVertex);
}
