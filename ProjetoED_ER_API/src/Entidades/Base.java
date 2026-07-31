package Entidades;
/**
 * The {@code Base} class represents a base in the game.
 * It is characterized by its location on the map.
 */
public class Base {
    /**
     * The location of the base on the map.
     */
    private Location location;

    /**
     * Constructs a new Base with the specified location.
     *
     * @param location the location of the base on the map.
     */
    public Base(Location location) {
        this.location = location;
    }

    /**
     * Gets the location of the base.
     *
     * @return the location of the base.
     */
    public Location getLocation() {
        return location;
    }

    /**
     * Sets the location of the base.
     *
     * @param location the new location of the base.
     */
    public void setLocation(Location location) {
        this.location = location;
    }

    /**
     * Returns a string representation of the base.
     *
     * @return a string representation of the base.
     */
    @Override
    public String toString() {
        return "Base at " + location.toString();
    }
}
