package Entidades;

import java.util.Iterator;

import Estruturas.Grafo.Network;
import Movement.BotAlgorithm;

/**
 * The {@code Bot} class represents a bot in a game.
 * It has a name, a current location, and can be associated with a specific
 * algorithm for movement.
 */
public class Bot {
    private String name;
    private Location mybase;
    private Location enemybase;
    private Location atuallocation;
    private BotAlgorithm algorithm;
    private Network<Location> mapa;
    private boolean hasFlag;

    /**
     * Constructs a new Bot with the specified name.
     *
     * @param name the name of the bot.
     */
    public Bot(String name) {
        this.name = name;
        hasFlag = false;
    }

    /**
     * Sets the name of the bot.
     *
     * @param name the new name for the bot.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the name of the bot.
     *
     * @return the name of the bot.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the current location of the bot.
     *
     * @param atuallocation the new location of the bot.
     */
    public void setActualLocation(Location atuallocation) {
        this.atuallocation = atuallocation;
    }

    /**
     * Gets the current location of the bot.
     *
     * @return the current location of the bot.
     */
    public Location getActualLocation() {
        return atuallocation;
    }

    /**
     * Sets the algorithm for the bot's movement.
     *
     * @param algorithm the algorithm for the bot's movement.
     */
    public void setAlgorithm(BotAlgorithm algorithm) {
        this.algorithm = algorithm;
    }

    /**
     * Gets the algorithm for the bot's movement.
     *
     * @return the algorithm for the bot's movement.
     */
    public BotAlgorithm getAlgorithm() {
        return algorithm;
    }

    /**
     * Sets whether the bot has the flag or not.
     *
     * @param hasFlag true if the bot has the flag, false otherwise.
     */
    public void sethasFlag(boolean hasFlag) {
        this.hasFlag = hasFlag;
    }

    /**
     * Checks if the bot has the flag.
     *
     * @return true if the bot has the flag, false otherwise.
     */
    public boolean gethasFlag() {
        return hasFlag;
    }

    /**
     * Sets the home base location for the bot.
     *
     * @param mybase the location of the bot's home base.
     */
    public void setmybase(Location mybase) {
        this.mybase = mybase;
    }

    /**
     * Gets the location of the bot's home base.
     *
     * @return the location of the bot's home base.
     */
    public Location getmybase() {
        return mybase;
    }

    /**
     * Sets the location of the enemy base for the bot.
     *
     * @param enemybase the location of the enemy base.
     */
    public void setenemybase(Location enemybase) {
        this.enemybase = enemybase;
    }

    /**
     * Gets the location of the enemy base.
     *
     * @return the location of the enemy base.
     */
    public Location getenemybase() {
        return enemybase;
    }

    /**
     * Sets the network map for the bot to navigate.
     *
     * @param mapa the network map containing locations.
     */
    public void setMapa(Network<Location> mapa) {
        this.mapa = mapa;
    }

    /**
     * Moves the bot according to its algorithm and current state.
     *
     * @return 0 if no movement is possible, 1 if it reached the enemy base, 2 if it
     *         reached its own base with the flag.
     */
    public int move() {
        Iterator<Location> locationIterator;

        if (algorithm == null) {
            System.out.println("Não tem algoritmo");
            return 0; // Adicionado para indicar que não há movimento possível
        }
        if (hasFlag == true) {
            locationIterator = algorithm.execute(mapa, atuallocation, mybase);
        } else {
            locationIterator = algorithm.execute(mapa, atuallocation, enemybase);
        }
        if (locationIterator == null) {
            System.out.println("Não existe caminho");
            return 0; // Adicionado para indicar que não há movimento possível
        }

        // Verifica se há uma segunda posição no iterador antes de atualizar a
        // localização
        if (locationIterator.hasNext()) {
            locationIterator.next();
            if (locationIterator.hasNext()) {
                // Atualiza a localização atual para a segunda posição
                Location secondPosition = locationIterator.next();
                setActualLocation(secondPosition);
                try {
                    System.out.println("O " + name.toString() + " moveu-se para a " + atuallocation.toString());
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                // Verifica se atingiu a base inimiga
                if (atuallocation.equals(enemybase) && !hasFlag) {
                    return 1;
                }
                if (atuallocation.equals(mybase) && hasFlag == true) {
                    return 2;
                }
            }
        }
        return 0;
    }

    /**
     * Returns a string representation of the bot, including its name, current
     * location, home base location, and enemy base location.
     *
     * @return a string representation of the bot.
     */
    @Override
    public String toString() {
        if (atuallocation != null) {
            return "Bot: " + name + ", Atual Location: " + atuallocation.toString() +
                    ", Base Location: " + mybase.toString() +
                    ", EnemyBase Location: " + enemybase.toString();

        } else {
            return "Bot: " + name + ", Location: Unknown";
        }
    }
}
