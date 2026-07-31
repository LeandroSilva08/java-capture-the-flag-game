package Entidades;


import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import Estruturas.Grafo.Network;
import Estruturas.LinkedList.LinkedList;

import java.util.Random;

/**
 * A class representing a list of maps.
 * Each map is a graph that contains locations and edges between them.
 * The class provides methods to generate, add, get, print, save, and load maps.
 */
public class MapGenerator extends LinkedList<Network<Location>> {

    private static final int MIN_DISTANCE = 1;
    private static final int MAX_DISTANCE = 15;

    /**
     * Generates a directional map with the specified number of locations, bidirectionality, and density.
     *
     * @param numLocations   The number of locations in the map.
     * @param density        The density of the edges.
     * @return A generated directional map.
     */
    public Network<Location> generateMapDirectional(int numLocations, double density) {
        Network<Location> map = new Network<Location>();
        Random rand = new Random();
    
        // Adiciona as localizações ao mapa
        for (int i = 0; i < numLocations; i++) {
            Location location = new Location("Location " + i);
            map.addVertex(location);
        }
    
        double maxEdges = numLocations * (numLocations - 1)/2; // Máximo de arestas em um grafo completo
        double minEdges = numLocations;

        double numEdges = maxEdges * density;
        if (numEdges < minEdges) {
            numEdges = minEdges;
        }
    
        // Lista de pares únicos de índices de vértices
        boolean[][] pairExists = new boolean[numLocations][numLocations];
        double countEdges = 0;
        
        // Flag para indicar se o grafo está conectado
        boolean isConnected = false;
    
        // Garante que o grafo gerado seja conexo
        while (!isConnected) {
            // Limpa variáveis antes de cada tentativa
            pairExists = new boolean[numLocations][numLocations];
            countEdges = 0;
    
            do {
                int i = rand.nextInt(numLocations);
                int j = rand.nextInt(numLocations);
    
                // Verifica se os índices são diferentes e a aresta ainda não foi adicionada
                if (i != j) {
                        if (pairExists[i][j] == false && pairExists[j][i] == false) {
                            double distance = rand.nextInt(MAX_DISTANCE - MIN_DISTANCE + 1) + MIN_DISTANCE;
                            map.addEdge(i, j, distance);
                            countEdges++; // Incrementa apenas quando a aresta é adicionada
                            pairExists[i][j] = true;
                            pairExists[j][i] = true;
                    }
                }
    
            } while (countEdges < numEdges);
    
            isConnected = map.isConnected();
    
            // Se não for conectado, remove todas as arestas
            if (!isConnected) {
                for (int i = 0; i < numLocations; i++) {
                    for (int j = 0; j < numLocations; j++) {
                        map.removeEdge(i, j);;
                    }
                }
            }
        }
    
        return map;
    }

    /**
     * Generates a bidirectional map with the specified number of locations, bidirectionality, and density.
     *
     * @param numLocations   The number of locations in the map.
     * @param density        The density of the edges.
     * @return A generated bidirectional map.
     */
    public Network<Location> generateMapBidirectional(int numLocations, double density) {
        Network<Location> map = new Network<Location>();
        Random rand = new Random();
    
        // Adiciona as localizações ao mapa
        for (int i = 0; i < numLocations; i++) {
            Location location = new Location("Location " + i);
            map.addVertex(location);
        }
    
        double maxEdges = numLocations * (numLocations - 1); // Máximo de arestas em um grafo completo
        double minEdges = numLocations*2;
        double numEdges = maxEdges * density;
        if (numEdges < minEdges) {
            numEdges = minEdges;
        }
    
        // Lista de pares únicos de índices de vértices
        boolean[][] pairExists = new boolean[numLocations][numLocations];
        double countEdges = 0;
        
        // Flag para indicar se o grafo está conectado
        boolean isConnected = false;
    
        // Garante que o grafo gerado seja conexo
        while (!isConnected) {
            // Limpa variáveis antes de cada tentativa
            pairExists = new boolean[numLocations][numLocations];
            countEdges = 0;
    
            do {
                int i = rand.nextInt(numLocations);
                int j = rand.nextInt(numLocations);
    
                // Verifica se os índices são diferentes e a aresta ainda não foi adicionada
                if (i != j) {
                        if (pairExists[i][j] == false) {
                            double distance = rand.nextInt(MAX_DISTANCE - MIN_DISTANCE + 1) + MIN_DISTANCE;
                            map.addEdge(i, j, distance);
                            map.addEdge(j, i, distance);
                            countEdges++; // Incrementa apenas quando a aresta é adicionada
                            countEdges++;
                            pairExists[i][j] = true;
                            pairExists[j][i] = true;
                        }
                    }
            } while (countEdges < numEdges);
    
            isConnected = map.isConnected();
    
            // Se não for conectado, remove todas as arestas
            if (!isConnected) {
                for (int i = 0; i < numLocations; i++) {
                    for (int j = 0; j < numLocations; j++) {
                        map.removeEdge(i, j);
                    }
                }
            }
        }
    
        return map;
    }
    

    /**
     * Adds a map to the list.
     *
     * @param mapa The map to be added.
     */
    public void addMap(Network<Location> mapa) {
        add(mapa);
    }

     /**
     * Retrieves a map from the list by index.
     *
     * @param index The index of the map.
     * @return The map at the specified index.
     * @throws IndexOutOfBoundsException if the index is out of range.
     */
    public Network<Location> getMap(int index) {
        if (index < 0 || index >= size()) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size());
        }
        Iterator<Network<Location>> iterator = iterator();
        for (int i = 0; i < index; i++) {
            iterator.next();
        }
        return iterator.next();
    }

    /**
     * Prints all maps in the list.
     */
    public void printMaps() {
        Iterator<Network<Location>> iterator = iterator();
        int id = 0;
    
        while (iterator.hasNext()) {
            int count = 0; // Inicializa a variável count
            int numeromaxarestas;
            float densidade;
    
            Network<Location> map = iterator.next();
            System.out.println("Número de vértices: " + map.getVertices().length);
            numeromaxarestas = map.getVertices().length * (map.getVertices().length - 1); // Número máximo de arestas em um grafo completo
    
            // Conta o número real de arestas
            for (int i = 0; i < map.getVertices().length; i++) {
                for (int j = 0; j < map.getVertices().length; j++) {
                    if (map.getAdjMatrix()[i][j] != Double.POSITIVE_INFINITY) {
                        count++;
                    }
                }
            }
    
            // Calcula a densidade correta
            densidade = (float) count / numeromaxarestas;
    
            System.out.println("Densidade do grafo: " + densidade);
            System.out.println("Id do mapa: " + id);
            id++;
    
            try {
                // Adiciona um sleep de 1 segundo (1000 milissegundos)
                Thread.sleep(1500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
    

    /**
     * Saves the list of maps to a file in JSON format.
     *
     * @param filename The name of the file to save the maps.
     * @throws JSONException if there is an issue converting to JSON.
     */
    public void saveMaps(String filename) throws JSONException {
        JSONArray mapsArray = new JSONArray();
        Iterator<Network<Location>> iterator = iterator();

        // Itera sobre os mapas e os converte em objetos JSON
        while (iterator.hasNext()) {
            Network<Location> mapa = iterator.next();
            JSONObject mapObj = new JSONObject();

            JSONArray verticesArray = new JSONArray();
            for (int i = 0; i < mapa.getVertices().length; i++) {
                JSONObject vertexObj = new JSONObject();
                vertexObj.put("index", i);
                vertexObj.put("value", mapa.getVertices()[i].toString());
                verticesArray.put(vertexObj);
            }

            JSONArray edgesArray = new JSONArray();
            double[][] adjMatrix = mapa.getAdjMatrix();
            for (int i = 0; i < mapa.getVertices().length; i++) {
                for (int j = 0; j < mapa.getVertices().length; j++) {
                    if (adjMatrix[i][j] < Double.POSITIVE_INFINITY) {
                        JSONObject edgeObj = new JSONObject();
                        edgeObj.put("index", i + " to " + j);
                        edgeObj.put("weight", adjMatrix[i][j]);
                        edgesArray.put(edgeObj);
                    }
                }
            }

            mapObj.put("vertices", verticesArray);
            mapObj.put("edges", edgesArray);

            mapsArray.put(mapObj);
        }

        // Escreve o JSON para o arquivo
        try (FileWriter file = new FileWriter(filename)) {
            file.write(mapsArray.toString());
            System.out.printf("Maps have been saved to %s\n", filename);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Loads the list of maps from a JSON file.
     *
     * @param filename The name of the file to load the maps.
     */
    public void loadMaps(String filename) {
        try {
            Path filePath = Paths.get(filename);

            // Verifica se o arquivo existe
            if (!Files.exists(filePath)) {
                System.out.printf("O arquivo %s não foi encontrado.\n", filename);
                return;
            }

            // Lê o JSON do arquivo
            String content = new String(Files.readAllBytes(Paths.get(filename)));
            JSONArray mapsArray = new JSONArray(content);

            // Itera sobre os objetos JSON e converte-os de volta para mapas
            for (int i = 0; i < mapsArray.length(); i++) {
                JSONObject mapObj = mapsArray.getJSONObject(i);

                JSONArray verticesArray = mapObj.getJSONArray("vertices");
                Network<Location> loadedMap = new Network<>();
                for (int j = 0; j < verticesArray.length(); j++) {
                    JSONObject vertexObj = verticesArray.getJSONObject(j);
                    Location location = new Location(vertexObj.getString("value"));
                    loadedMap.addVertex(location);
                }

                JSONArray edgesArray = mapObj.getJSONArray("edges");
                for (int j = 0; j < edgesArray.length(); j++) {
                    JSONObject edgeObj = edgesArray.getJSONObject(j);
                    String[] indices = edgeObj.getString("index").split(" to ");
                    int index1 = Integer.parseInt(indices[0]);
                    int index2 = Integer.parseInt(indices[1]);
                    double weight = edgeObj.getDouble("weight");
                    loadedMap.addEdge(index1, index2, weight);
                }

                addMap(loadedMap);
            }

            System.out.printf("Maps have been loaded from %s\n", filename);
        } catch (IOException | JSONException e) {
            e.printStackTrace();
        }
    }
}
