package Entidades;

import Estruturas.Grafo.ArrayUnorderedList;

/**
 * The {@code Player} class represents a player in the game.
 * It includes a name, the number of bots controlled, a collection of bots,
 * a base, and a flag associated with the player.
 */
public class Player {
    private String name;
    private int numBots;
    private ArrayUnorderedList<Bot> bots;
    private Base base;
    private Flag flag;

    /**
     * Constructs a new Player with the specified name and base location.
     *
     * @param name the name of the player.
     * @param base the location of the player's base.
     */
    public Player(String name, Location base) {
        this.name = name;
        this.base = new Base(base); // Crie uma instância de Base
        this.flag = new Flag(this.base.getLocation()); // Crie uma instância de Flag usando a localização da Base
        this.bots = new ArrayUnorderedList<>();
    }

    /**
     * Gets the number of bots controlled by the player.
     *
     * @return the number of bots.
     */
    public int getNumBots() {
        return numBots;
    }

    /**
     * Sets the number of bots controlled by the player.
     *
     * @param numBots the new number of bots.
     */
    public void setNumBots(int numBots) {
        this.numBots = numBots;
    }

    /**
     * Gets the name of the player.
     *
     * @return the name of the player.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the player.
     *
     * @param name the new name of the player.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the flag associated with the player.
     *
     * @return the flag associated with the player.
     */
    public Flag getFlag() {
        return flag;
    }

    /**
     * Sets the flag associated with the player.
     *
     * @param flag the new flag associated with the player.
     */
    public void setFlag(Flag flag) {
        this.flag = flag;
    }

    /**
     * Gets the base associated with the player.
     *
     * @return the base associated with the player.
     */
    public Base getBase() {
        return base;
    }

    /**
     * Sets the base associated with the player.
     *
     * @param base the new base associated with the player.
     */
    public void setBase(Base base) {
        this.base = base;
    }

    /**
     * Adds a new bot to the player's collection.
     *
     * @param mybase    the location of the bot's home base.
     * @param enemybase the location of the enemy base.
     * 
     */
    public void addBot(Location mybase, Location enemybase) {
        if (numBots > 0) {
            String botName = "Bot" + (bots.size() + 1);
            Bot newBot = new Bot(botName);
            newBot.setActualLocation(flag.getLocation());
            newBot.setmybase(mybase);
            newBot.setenemybase(enemybase);
            bots.add(newBot);
            System.out.println("Bot added to " + name + "'s collection");
        } else {
            System.out.println("Cannot add more bots. No available slots.");
        }
    }

    /**
     * Adds multiple bots to the player's collection.
     *
     * @param count     the number of bots to add.
     * @param mybase    the location of the bot's home base.
     * @param enemybase the location of the enemy base.
     */
    public void addMultipleBots(int count, Location mybase, Location enemybase) {
        setNumBots(count);
        for (int i = 0; i < count; i++) {
            addBot(mybase, enemybase);
        }
    }

    /**
     * Returns a string representation of the player, including information about
     * the player,
     * the bots in the collection, the base, and the flag.
     *
     * @return a string representation of the player.
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Player: ").append(name).append("\n");
        sb.append("Number of Bots: ").append(numBots).append("\n");

        for (int i = 0; i < numBots; i++) {
            Bot bot = bots.get(i);
            sb.append(bot.toString()).append("\n");
        }
        sb.append("Base ").append(base.getLocation()).append("\n");
        sb.append("Flag ").append(flag.getLocation()).append("\n");
        return sb.toString();
    }

    /**
     * Gets the collection of bots controlled by the player.
     *
     * @return the collection of bots.
     */
    public ArrayUnorderedList<Bot> getBots() {
        return bots;
    }
}
