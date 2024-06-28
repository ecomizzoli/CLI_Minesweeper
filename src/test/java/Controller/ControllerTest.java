package Controller;

import Enums.GameMode;
import Enums.GameStatus;
import Exceptions.*;
import Model.Model;
import View.View;
import org.junit.jupiter.api.Test;

import Controller.Controller;
import Enums.GameMode;
import Exceptions.MapCreationException;
import Model.GameMap;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import Model.Model;

import Enums.CellStatus;
import Model.Custom_DS.Cell;

import static org.junit.jupiter.api.Assertions.*;

public class ControllerTest {

    public static final View VIEW = new View();

    public static final Model MODEL = new Model();

    public static final Controller CONTROLLER = new Controller(VIEW, MODEL);

    // First, test whether the user input used to create a map, correctly created the map inside the model
    // Use MapFinder to create GameMap with same seed

    @Test
    void checkFlagPositionOnA0() throws MapCreationException {
        GameMap map1 = new GameMap(4, 4, 3, GameMode.NO_GUESS);
        VIEW.printMap(map1);
        MODEL.initializeMap(4, 4, 3, GameMode.NO_GUESS);
        CONTROLLER.parseGameInput("flag A 0");
        Cell A0 = MODEL.getGameMap().getGrid().get(0,0);
        CellStatus status = A0.getStatus();
        assertEquals(status, CellStatus.FLAGGED);
    }

//    @Test
//    void checkInitBoundException() throws InadeguateSizeException, InsufficientBombsException, MapUnsolvableException {
//        GameMap map1 = new GameMap(4, 4, 3, GameMode.NO_GUESS);
//        VIEW.printMap(map1);
//        MODEL.initializeMap(4, 4, 3, GameMode.NO_GUESS);
//        CONTROLLER.parseGameInput("init B 4");
//    }


//    @Test
//    void check4By4Layout() throws MapCreationException {
//        GameMap map1 = new GameMap(4, 4, 3, GameMode.NO_GUESS);
//        VIEW.printMap(map1);
//
//        for (int i = 0; i < map1.getGrid().getCells().length; i++) {
//            System.out.println("      " + i);
//            System.out.println("      " + map1.getGrid().get(i, 0).getY());
//            assertEquals("      " + i, "      " + map1.getGrid().get(i, 0).getY());
//        }
//    }
}

