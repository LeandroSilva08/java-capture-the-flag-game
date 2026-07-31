package Entidades;

import java.util.Iterator;
import java.util.Scanner;
import java.util.Random;

import org.json.JSONException;

import Estruturas.Grafo.ArrayList;
import Estruturas.Grafo.Network;
import Movement.BotAlgorithm;
import Movement.Algoritms.BFS2;
import Movement.Algoritms.D2;
import Movement.Algoritms.DFS;
import Movement.Algoritms.MinimumSpanningTree;


/**
 * A class representing a game map with players, flags, and locations.
 * Provides methods for choosing map creation options, flag locations, and
 * managing gameplay.
 */
public class GameEngine {
    private ArrayList<Player> players;
    private int numplayers;
    private Network<Location> mapa;
    private Scanner scanner; // Adicione um Scanner como campo da classe

    /**
     * Constructs a new GameEngine with default players, map list, and flags.
     */
    public GameEngine() {
        new MapGenerator();
        this.players = new ArrayList<>();
        this.scanner = new Scanner(System.in); // Inicializa o Scanner no construtor
    }

    /**
     * Allows players to choose between creating a new map or importing a map from
     * the MapList.
     *
     * @param mapList The MapList containing available maps.
     * @throws JSONException if there is an issue with JSON processing.
     */
    public void chooseMapCreation(MapGenerator mapList) throws JSONException {
        int choice;
        do {
            System.out.println("Escolha uma opção:");
            System.out.println("1 - Criar um novo mapa");
            System.out.println("2 - Importar um mapa da MapList");
            while (!scanner.hasNextInt()) {
                System.out.println("Por favor, escolha corretamente.");
                scanner.next(); // Limpar o buffer do scanner
            }
            choice = scanner.nextInt();

        } while (choice != 1 && choice != 2);

        switch (choice) {

            case 1:
                int numLocations;
                do {
                    System.out.println("Insira o número de localizações (entre 10 e 100):");
                    while (!scanner.hasNextInt()) {
                        System.out.println("Por favor, insira um valor numérico válido.");
                        scanner.next(); // Limpar o buffer do scanner
                    }
                    numLocations = scanner.nextInt();

                } while (numLocations < 10 || numLocations > 100);

                double density;
                do {
                    System.out.println("Insira a densidade do grafo (entre 0 e 1):");
                    while (!scanner.hasNextDouble()) {
                        System.out.println("Por favor, insira um valor numérico válido.");
                        scanner.next(); // Limpar o buffer do scanner
                    }
                    density = scanner.nextDouble();

                } while (density < 0 || density > 1);

                int directional;
                do {
                    System.out.println("Escolha uma opção:");
                    System.out.println("1 - Direcional");
                    System.out.println("2 - Bidirecional");
                    while (!scanner.hasNextInt()) {
                        System.out.println("Por favor, escolha corretamente.");
                        scanner.next(); // Limpar o buffer do scanner
                    }
                    directional = scanner.nextInt();

                } while (directional != 1 && directional != 2);
                switch (directional) {
                    case 1:
                        mapa = mapList.generateMapDirectional(numLocations, density);
                        break;
                    case 2:
                        mapa = mapList.generateMapBidirectional(numLocations, density);
                        break;
                }
                mapList.loadMaps("map.json");
                mapList.addMap(mapa);
                mapList.saveMaps("map.json");
                break;

            case 2:
                mapList.loadMaps("map.json");
                mapList.printMaps();
                System.out.println("Escolha o índice do mapa na MapList:");
                int mapIndex;

                do {
                    System.out.print("Índice: ");
                    while (!scanner.hasNextInt()) {
                        System.out.println("Por favor, insira um número inteiro válido.");
                        System.out.print("Índice: ");
                        scanner.next();
                    }
                    mapIndex = scanner.nextInt();

                    if (mapIndex < 0 || mapIndex >= mapList.size()) {
                        System.out.println(
                                "Índice inválido. Por favor, escolha um valor entre 0 e " + (mapList.size() - 1) + ".");
                    }
                } while (mapIndex < 0 || mapIndex >= mapList.size());
                // Imprimir os mapas para poder escolher(num vertices,num de
                // densidade,bidirecional ou nao);
                mapa = mapList.getMap(mapIndex);

                break;

            default:
                System.out.println("Opção inválida.");
        }
    }

    /**
     * Allows players to choose flag locations on the map.
     */
    public void chooseFlagLocations() {
        // Imprime as localizações disponíveis
        System.out.println("Localizações disponíveis:");
        for (int i = 0; i < mapa.getVertices().length; i++) {
            System.out.println((i + 1) + ". " + mapa.getVertices()[i].toString());
        }
        System.out.println("Player 1 - Escolha o número da sua base:");
        int choice1;
        do {
            // Lê a escolha do usuário
            choice1 = scanner.nextInt();

            // Verifica se a escolha está dentro do intervalo válido
            if (choice1 < 1 || choice1 > mapa.getVertices().length) {
                System.out.println(
                        "Escolha inválida. Por favor, escolha um número entre 1 e " + mapa.getVertices().length + ".");
            }

        } while (choice1 < 1 || choice1 > mapa.getVertices().length);
        Location base = mapa.getVertexAtIndex(choice1 - 1);
        Player player1 = new Player("Player 1", base);

        // Solicita ao usuário a localização da bandeira para o Player 2
        System.out.println("Player 2 - Escolha o número da sua base:");
        int choice2;
        do {
            // Lê a escolha do usuário
            choice2 = scanner.nextInt();

            // Verifica se a escolha está dentro do intervalo válido
            if (choice2 < 1 || choice2 > mapa.getVertices().length) {
                System.out.println(
                        "Escolha inválida. Por favor, escolha um número entre 1 e " + mapa.getVertices().length + "e diferente do adversário");
            }else if(choice2==choice1){
                System.out.println(
                    "Escolha inválida. Por favor, escolha um número diferente do adversário");  
            }

        } while (choice2 < 1 || choice2 > mapa.getVertices().length || choice2==choice1);
        Location base2 = mapa.getVertexAtIndex(choice2 - 1);
        Player player2 = new Player("Player 2", base2);

        // Adiciona os jogadores à lista
        players.add(player1);
        numplayers++;
        players.add(player2);
        numplayers++;

        // Lembre-se de fechar o scanner quando não for mais necessário
    }

    /**
     * Allows players to choose the number of bots available for each player.
     */
    public void chooseNumBotsForPlayers() {
        scanner = new Scanner(System.in);

        for (int i = 0; i < numplayers; i++) {
            System.out.println(players.get(i).getName() + ", escolha o número de bots disponíveis para você: ");

            // Adicione uma verificação se há um próximo inteiro
            if (scanner.hasNextInt()) {
                int numBotsPlayer = scanner.nextInt();
                scanner.nextLine(); // Consuma a quebra de linha após o número

                players.get(i).setNumBots(numBotsPlayer);

                int otherPlayerIndex = (i + 1) % numplayers; // Índice do outro jogador
                // Adicione bots ao jogador com base no número escolhido
                players.get(i).addMultipleBots(numBotsPlayer, players.get(i).getBase().getLocation(),
                        players.get(otherPlayerIndex).getBase().getLocation());

                // Configure o mapa para os bots do jogador
                for (int w = 0; w < players.get(i).getNumBots(); w++) {
                    players.get(i).getBots().get(w).setMapa(mapa);
                }
            } else {
                System.out.println("Por favor, insira um valor numérico válido.");

            }
        }
    }

    /**
     * Prints information about each player.
     */
    public void printPlayers() {
        for (int i = 0; i < numplayers; i++) {
            System.out.println(players.get(i).toString());
        }
    }

    /**
     * Allows players to choose algorithms for their bots.
     */
    public void algorithmDeliver() {
        for (int i = 0; i < numplayers; i++) {
            System.out.println("Escolha os algoritmos para os seus bots " + players.get(i).getName());
            assignAlgorithmToPlayerBots(players.get(i));
        }
    }

    
    /**
     * @brief Assigns algorithms to the bots of a specific player.
     *
     * @param player The player whose bots need algorithms assigned.
     */
    private void assignAlgorithmToPlayerBots(Player player) {
        int numBots = player.getNumBots();

        for (int i = 0; i < numBots; i++) {
            System.out.println("Escolha um algoritmo para o seu " + player.getBots().get(i).getName());
            player.getBots().get(i).setAlgorithm(chooseAlgorithmFromUser());
        }
    }

    /**
     * Allows the user to choose an algorithm for a bot.
     *
     * @return The selected bot algorithm.
     */
    private BotAlgorithm chooseAlgorithmFromUser() {
        BotAlgorithm selectedAlgorithm = null;

        do {
            int choice = 0;

            System.out.println("1. Dijkstra");
            System.out.println("2. DFS");
            System.out.println("3. BFS");
            System.out.println("4. Minimum Spanning Tree");

            choice = scanner.nextInt();

            if (choice < 1 || choice > 4) {
                System.out.println("Escolha inválida. Por favor, escolha um número entre 1 e 4.");
            } else {
                switch (choice) {
                    case 1:
                        selectedAlgorithm = new D2();
                        break;
                    case 2:
                        selectedAlgorithm = new DFS();
                        break;
                    case 3:
                        selectedAlgorithm = new BFS2();
                    case 4:
                        selectedAlgorithm = new MinimumSpanningTree();
                        break;
                }
            }
        } while (selectedAlgorithm == null);

        return selectedAlgorithm;
    }

     /**
     * Moves bots on the game map based on player actions.
     */
    public void moveBots() {
        Random random = new Random();
        int currentPlayerIndex = random.nextInt(numplayers);
        int countbot = 0;
        int countchange = 0;
        System.out.println("O primeiro jogador a jogar é: Player " + (currentPlayerIndex + 1));

        boolean gameEnded = false;

        while (!gameEnded) {
            Player currentPlayer = players.get(currentPlayerIndex);
            int currentBotIndex = countchange % currentPlayer.getNumBots();

            System.out.println("----------------------------------------------------\n");
            System.out.println(currentPlayer.getName());

            int moveResult = currentPlayer.getBots().get(currentBotIndex).move();

            int otherPlayerIndex=(currentPlayerIndex+1)%2;
            Player otherPlayer=players.get(otherPlayerIndex);
            for(int i=0;i<otherPlayer.getNumBots();i++){
                if(otherPlayer.getBots().get(i).getActualLocation()==currentPlayer.getBots().get(currentBotIndex).getActualLocation() && otherPlayer.getBots().get(i).gethasFlag()==true && currentPlayer.getBots().get(currentBotIndex).gethasFlag()==true){
                    currentPlayer.getBots().get(currentBotIndex).sethasFlag(false);
                    System.out.println("----------------------------------------------------\n");
                    System.out.println("O " + currentPlayer.getBots().get(currentBotIndex).getName() + " do " + currentPlayer.getName() + " perdeu a bandeira");
                    otherPlayer.getBots().get(i).sethasFlag(false);
                    System.out.println("----------------------------------------------------\n");
                    System.out.println("O " + otherPlayer.getBots().get(i).getName() + " do " + otherPlayer.getName() + " perdeu a bandeira");
                }else if(otherPlayer.getBots().get(i).getActualLocation()==currentPlayer.getBots().get(currentBotIndex).getActualLocation() && otherPlayer.getBots().get(i).gethasFlag()==true){
                    otherPlayer.getBots().get(i).sethasFlag(false);
                    System.out.println("----------------------------------------------------\n");
                    System.out.println("O " + otherPlayer.getBots().get(i).getName() + " do " + otherPlayer.getName() + " perdeu a bandeira");
                }else if(otherPlayer.getBots().get(i).getActualLocation()==currentPlayer.getBots().get(currentBotIndex).getActualLocation() && currentPlayer.getBots().get(currentBotIndex).gethasFlag()==true){
                    currentPlayer.getBots().get(currentBotIndex).sethasFlag(false);
                    System.out.println("----------------------------------------------------\n");
                    System.out.println("O " + currentPlayer.getBots().get(currentBotIndex).getName() + " do " + currentPlayer.getName() + " perdeu a bandeira");
            }
        }
            if (moveResult == 1) {
                System.out.println("----------------------------------------------------");

                // Verificar se algum bot do jogador atual já tem a bandeira
                boolean botWithFlag = false;
                for (int i = 0; i < currentPlayer.getNumBots(); i++) {
                    if (currentPlayer.getBots().get(i).gethasFlag()) {
                        botWithFlag = true;
                        break;
                    }
                }

                if (!botWithFlag) {
                    // Atribuir hasFlag=true apenas se nenhum bot já tiver a bandeira
                    currentPlayer.getBots().get(currentBotIndex).sethasFlag(true);
                    System.out.println("O " + currentPlayer.getName() + " capturou a bandeira com o Bot "
                            + (currentBotIndex + 1));
                } else {
                    System.out.println("Já existe um bot com a bandeira");
                }

            } else if (moveResult == 2) {
                System.out.println("----------------------------------------------------");
                System.out.println("O " + currentPlayer.getName() + " venceu o jogo ");
                gameEnded = true;
            }

            // Alternar para o próximo jogador
            currentPlayerIndex = (currentPlayerIndex + 1) % numplayers;
            countbot++;
            if (countbot % 2 == 0) {
                countchange++;
            }
        }
    }

    /**
     * Gets the game map.
     *
     * @return The game map.
     */
    public Network<Location> getMap() {
        return mapa;
    }

    public void iter2() {
        DFS dfs = new DFS();

        Location loc1 = players.get(0).getFlag().getLocation();
        Location loc2 = players.get(1).getFlag().getLocation();

        Iterator<Location> iterator = dfs.execute(mapa, loc1, loc2);

        System.out.println("Caminho mais curto entre as bandeiras:");
        while (iterator.hasNext()) {
            System.out.println(iterator.next().toString());
        }
    }

    public void iter3() {
        BFS2 bfs = new BFS2();

        Location loc1 = players.get(0).getFlag().getLocation();
        Location loc2 = players.get(1).getFlag().getLocation();

        Iterator<Location> iterator = bfs.execute(mapa, loc1, loc2);

        System.out.println("Caminho mais curto entre as bandeiras:");
        while (iterator.hasNext()) {
            System.out.println(iterator.next().toString());
        }
    }

    public void iter4() {
        MinimumSpanningTree bfs = new MinimumSpanningTree();

        Location loc1 = players.get(0).getFlag().getLocation();
        Location loc2 = players.get(1).getFlag().getLocation();

        Iterator<Location> iterator = bfs.execute(mapa, loc1, loc2);

        System.out.println("Caminho mais curto entre as bandeiras:");
        while (iterator.hasNext()) {
            System.out.println(iterator.next().toString());
        }
    }

    public void iter5() {
        D2 bfs = new D2();

        Location loc1 = players.get(0).getFlag().getLocation();
        Location loc2 = players.get(1).getFlag().getLocation();

        Iterator<Location> iterator = bfs.execute(mapa, loc1, loc2);

        System.out.println("Caminho mais curto entre as bandeiras:");
        while (iterator.hasNext()) {
            System.out.println(iterator.next().toString());
        }
    }
}
