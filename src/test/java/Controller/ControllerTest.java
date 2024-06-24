package Controller;

import Enums.GameMode;
import Exceptions.MapCreationException;
import Model.Model;
import View.View;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import Controller.Controller;
import Enums.GameMode;
import Exceptions.MapCreationException;
import Model.GameMap;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import Model.Model;

import Enums.CellStatus;
import Model.Custom_DS.Cell;

public class ControllerTest {

    public static final View VIEW = new View();

    public static final Model MODEL = new Model();

    public static final Controller CONTROLLER = new Controller(VIEW, MODEL);

    @Test
    void checkFlagIconPosition() throws MapCreationException {
        GameMap map1 = new GameMap(4, 4, 3, GameMode.NO_GUESS);
        VIEW.printMap(map1);
        MODEL.initializeMap(4, 4, 3, GameMode.NO_GUESS);
        CONTROLLER.parseInput("flag A 0");
        VIEW.printMap(map1);

        for (int i = 0; i < map1.getGrid().getCells().length; i++) {
            System.out.println("      " + i);
            System.out.println("      " + map1.getGrid().get(i, 0).getY());
            assertEquals("      " + i, "      " + map1.getGrid().get(i, 0).getY());
        }
    }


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

