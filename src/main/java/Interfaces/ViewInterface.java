package Interfaces;

import Model.GameMap;

public interface ViewInterface {
    
    // FROM MODEL
    public void printMap(GameMap map);
    public void unsolvableError();
    public void unsolvableErrorAfterClick();
    public void insufficientBombsError();
    public void inadeguateSizeError();
    public void indexOutOfBoundsError(String orientation);
    public void cellSpecificationError(String operation);
    public void youWon();
    public void youDied();

    // FROM CONTROLLER
    public void isLoading();
    public void printError(String message);
    public void printMenu();
    public void printTutorial();
}
