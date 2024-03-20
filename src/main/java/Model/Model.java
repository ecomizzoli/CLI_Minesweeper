package Model;

import java.util.ArrayList;
import java.util.List;

import Interfaces.Observable;
import Interfaces.Observer;
import Model.Custom_DS.GameAction;
import Model.Custom_DS.GameMap;
import Model.Custom_DS.GameStatus;

public class Model implements Observable, ModelInterface {
    
    private List<Observer> observers;
    private GameMap gameMap;
    private GameStatus gameStatus;

    public Model() {
        this.observers = new ArrayList<Observer>();
        this.gameStatus = GameStatus.MENU;
    }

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

    @Override
    public void initializeMap(int hLength, int vLength, int nBombs) {
        this.gameMap = new GameMap(hLength, vLength, nBombs);
        this.gameStatus = GameStatus.RUNNING;
        this.informObservers();
    }

    @Override
    public void firstTouch(int clickX, int clickY) {
        
    }
    @Override
    public void subsequentTouch(int clickX, int clickY, GameAction action) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'subsequentTouch'");
    }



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
}
