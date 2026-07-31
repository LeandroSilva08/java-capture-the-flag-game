package Entidades;

/**
 * The {@code Flag} class represents a flag in the game.
 * It is characterized by its location on the map.
 */
public class Flag {
    /**
     * The location of the flag on the map.
     */
    private Location location;

    /**
     * Constructs a new Flag with the specified location.
     *
     * @param location the location of the flag on the map.
     */
    public Flag(Location location) {
        this.location = location;
    }

    /**
     * Gets the location of the flag.
     *
     * @return the location of the flag.
     */
    public Location getLocation() {
        return location;
    }

    /**
     * Sets the location of the flag.
     *
     * @param location the new location of the flag.
     */
    public void setLocation(Location location) {
        this.location = location;
    }

    /**
     * Returns a string representation of the flag.
     *
     * @return a string representation of the flag.
     */
    @Override
    public String toString() {
        return "Flag at " + location.toString();
    }
}
