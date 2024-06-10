package Model;

import Enums.GameAction;
import Enums.GameMode;
import Enums.GameStatus;
import Exceptions.InadeguateSizeException;
import Exceptions.InsufficientBombsException;
import Exceptions.MapUnsolvableException;
import Interfaces.ModelInterface;
import Main.Main;

/**
 * Class that represents the state of the program in which the game is run.
 */
public class Model implements ModelInterface {
    
    private GameMap gameMap;
    private GameStatus gameStatus;
    private GameMode gameMode;

    public Model() {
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
            Main.VIEW.unsolvableError();
        } catch (InsufficientBombsException e) {
            Main.VIEW.insufficientBombsError();
        } catch (InadeguateSizeException e) {
            Main.VIEW.inadeguateSizeError();
        }
        
        // Only if map can be found, the game is now set. Otherwise, make the user change parameters
        if (this.gameMap != null) {
            this.gameStatus = GameStatus.RUNNING;
        }
    }

    /**
     * Places bombs on the map during the first click
     */
    @Override
    public void firstTouch(int clickX, int clickY) {

        if (this.gameMode == GameMode.NO_GUESS) {
            try {
                this.gameMap.findNoGuessMap(clickX, clickY);
            } catch (MapUnsolvableException e) {
                // Main.VIEW.unsolvableErrorAfterClick();
            }
        } else {
            try {
                this.gameMap.placeRandomly(this.gameMode, clickX, clickY);
            } catch (MapUnsolvableException e) {
                Main.VIEW.unsolvableErrorAfterClick();
            }
        }

        this.gameMap.fillValues();
        // Main.VIEW.printMap(this.gameMap);
    }

    /**
     * Handles the input of the user on a map that has been already built.
     */
    @Override
    public void subsequentTouch(int clickX, int clickY, GameAction action) {
        
        boolean error = false;

        if (action == GameAction.SETBOMB)
            error = this.gameMap.setFlag(clickX, clickY);
        else if (action == GameAction.UNSETBOMB)
            error = this.gameMap.unsetFlag(clickX, clickY);
        else {
            if (this.gameMap.hasExploded(clickX, clickY)) {
                this.gameStatus = GameStatus.DIED;
            } else {
                this.gameMap.flood(clickX, clickY);
            }
        }

        if (error) {
            System.err.println("Cell at (" + clickX + ", " + clickY + ") does not exist!");
            System.exit(1);
        }

        Main.VIEW.printMap(this.gameMap);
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
