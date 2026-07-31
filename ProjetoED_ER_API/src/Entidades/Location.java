package Entidades;

/**
 * The {@code Location} class represents a location on the map in the game.
 * It is characterized by a unique name.
 */
public class Location {
    /**
     * The name associated with the location.
     */
    private String name;

    /**
     * Constructs a new Location with the specified name.
     *
     * @param name the unique name of the location.
     */
    public Location(String name) {
        this.name = name;
    }

    /**
     * Gets the name of the location.
     *
     * @return the name of the location.
     */
    public String getName() {
        return name;
    }

    /**
     * Returns a string representation of the location.
     *
     * @return the name of the location as a string.
     */
    @Override
    public String toString() {
        return name;
    }
}
