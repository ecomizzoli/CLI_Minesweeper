package Interfaces;

import Model.GameMap;

public interface ViewInterface {
    
    // FROM MODEL
    public void printMap(GameMap map);
    public void unsolvableError();
    public void youWon();
    public void youDied();

    // FROM CONTROLLER
    public void isLoading();
    public void printError(String message);
    public void printMenu();
}
