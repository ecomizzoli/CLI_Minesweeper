package Model;

import java.util.ArrayList;
import java.util.List;

import Enums.GameAction;
import Enums.GameMode;
import Enums.GameStatus;
import Exceptions.MapUnsolvableException;
import Interfaces.Observable;
import Interfaces.Observer;
import Model.Custom_DS.GameMap;

public class Model implements Observable, ModelInterface {
    
    private List<Observer> observers;
    private GameMap gameMap;
    private GameStatus gameStatus;
    private GameMode gameMode;

    public Model() {
        this.observers = new ArrayList<Observer>();
        this.gameStatus = GameStatus.MENU;
    }

    // INTERACTION

    /**
     * Prepares the map for the first touch. No bombs are placed during this step
     */
    @Override
    public void initializeMap(int hLength, int vLength, int nBombs, GameMode mode) {
        this.gameMode = mode;
        
        try {
            this.gameMap = new GameMap(hLength, vLength, nBombs, mode);
        } catch (MapUnsolvableException e) {
        }

        // Only if map can be found, the game is now set. Otherwise, make the user change parameters
        if (this.gameMap != null) {
            this.gameStatus = GameStatus.RUNNING;
        }

        this.informObservers();
    }

    /**
     * Places bombs on the map during the first click
     */
    @Override
    public void firstTouch(int clickX, int clickY) {

        // TODO What returns?
        if (this.gameMode == GameMode.NO_GUESS)
            MapBuilder.solveNoGuessing(this.gameMap, clickX, clickY);

        MapBuilder.placeBombs(this.gameMap, this.gameMode, clickX, clickY);
        MapBuilder.fillValues(this.gameMap);
        informObservers();
    }

    /**
     * Handles the input of the user on a map that has been already built.
     */
    @Override
    public void subsequentTouch(int clickX, int clickY, GameAction action) {
        
        if (action == GameAction.SETBOMB)
            MapBuilder.setFlag(gameMap, clickX, clickY);
        else if (action == GameAction.UNSETBOMB)
            MapBuilder.unsetFlag(gameMap, clickX, clickY);
        else {
            if (MapBuilder.hasExploded(gameMap, clickX, clickY)) {
                this.gameStatus = GameStatus.DIED;
            } else {
                MapBuilder.flood(gameMap, clickX, clickY);
            }
        }

        informObservers();
    }

    // OBSERVER Stuff

    @Override
    public void addObserver(Observer observer) {
        this.observers.add(observer);
    }
    @Override
    public void removeObserver(Observer observer) {
        this.observers.remove(observer);
    }
    @Override
    public void informObservers() {
        this.observers.forEach(x -> x.update(this));
    }

    // GETTERS / SETTERS

    public GameMap getGameMap() {
        return gameMap;
    }
    public void setGameMap(GameMap gameMap) {
        this.gameMap = gameMap;
    }
    public GameStatus getGameStatus() {
        return gameStatus;
    }
    public void setGameStatus(GameStatus gameStatus) {
        this.gameStatus = gameStatus;
    }
    public GameMode getGameMode() {
        return gameMode;
    }
    public void setGameMode(GameMode gameMode) {
        this.gameMode = gameMode;
    }
}
