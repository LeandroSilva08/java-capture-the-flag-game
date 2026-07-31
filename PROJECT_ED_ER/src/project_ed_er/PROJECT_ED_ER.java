/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package project_ed_er;

    import org.json.JSONException;

import Entidades.MapGenerator;
import Entidades.GameEngine;
/**
 *
 * @author Utilizador
 */
public class PROJECT_ED_ER {
    
    /** 
     * @param args
     * @throws JSONException
     */
    public static void main(String[] args) throws JSONException {
        MapGenerator mapList = new MapGenerator();
        GameEngine gameMap = new GameEngine();
        gameMap.chooseMapCreation(mapList);
        gameMap.chooseFlagLocations();
        gameMap.chooseNumBotsForPlayers();
        gameMap.algorithmDeliver();
        gameMap.moveBots();

    }
}
   
