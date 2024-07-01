package Controller;

import Enums.GameAction;
import Enums.GameMode;
import Exceptions.InadeguateSizeException;
import Exceptions.InsufficientBombsException;
import Exceptions.MapUnsolvableException;
import Model.Model;
import Model.Planning.MapFinder;
import View.View;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Exceptions.MapCreationException;
import Model.GameMap;
import Model.Grid;
import Enums.CellStatus;
import Model.Custom_DS.Cell;

import static org.junit.jupiter.api.Assertions.*;

public class ControllerTest {

    public static final View VIEW = new View();
    public static final Model MODEL = new Model();
    public static final Controller CONTROLLER = new Controller(VIEW, MODEL);
    static GameMap m1;

    @BeforeEach
    void prepare() throws InadeguateSizeException, InsufficientBombsException, MapUnsolvableException {
//        MODEL.initializeMap(4, 4, 3, GameMode.NO_GUESS);
//        MODEL.firstTouch(3, 3);
//        MODEL.subsequentTouch(3, 3, GameAction.CLICK);
        // m1 = new GameMap(7, 5, 8, GameMode.NO_GUESS);

        Cell[][] cells = new Cell[][] {
                new Cell[] {new Cell(0, 0, 2), new Cell(0, 1, -1), new Cell(0, 2, 3), new Cell(0, 3, 2), new Cell(0, 4, 1)},
                new Cell[] {new Cell(1, 0, -1), new Cell(1, 1, 4), new Cell(1, 2, -1), new Cell(1, 3, -1), new Cell(1, 4, 1)},
                new Cell[] {new Cell(2, 0, -1), new Cell(2, 1, 4), new Cell(2, 2, 2), new Cell(2, 3, 2), new Cell(2, 4, 1)},
                new Cell[] {new Cell(3, 0, -1), new Cell(3, 1, 3), new Cell(3, 2, 0), new Cell(3, 3, 0), new Cell(3, 4, 0)},
                new Cell[] {new Cell(4, 0, -1), new Cell(4, 1, 2), new Cell(4, 2, 0), new Cell(4, 3, 1), new Cell(4, 4, 1)},
                new Cell[] {new Cell(5, 0, 1), new Cell(5, 1, 0), new Cell(5, 2, 0), new Cell(5, 3, 2), new Cell(5, 4, -1)},
                new Cell[] {new Cell(6, 0, 0), new Cell(6, 1, 0), new Cell(6, 2, 0), new Cell(6, 3, 2), new Cell(6, 4, -1)},
        };

        // MapFinder finder = new MapFinder(m1, 3, 3, 10);

        
        m1 = new GameMap(7, 5, 9, GameMode.NO_GUESS);
        m1.getGrid().setCells(cells);
        m1.fillValues();
        MODEL.setGameMap(m1);
        VIEW.printMap(MODEL.getGameMap());


        // m1.placeRandomly(GameMode.RANDOM_SAFE, 0, 0);
       // m1.fillValues();
    }

//    @Test
//    void checkFillValues() throws MapCreationException {
//
//        /*
//         * Due to the way the creation is done, assume that the x and y axis are inverted: to make it easier to read in the code.
//         *
//         * ····     1221
//         * ·BB· --> 2BB1
//         * ·B··     2B31
//         * ···x     111x
//         */
//
//        Cell[][] cellsBefore = new Cell[][] {
//                new Cell[] {new Cell(0, 0, 0), new Cell(0, 1, 0), new Cell(0, 2, 0), new Cell(0, 3, 0)},
//                new Cell[] {new Cell(1, 0, 0), new Cell(1, 1, -1), new Cell(1, 2, -1), new Cell(1, 3, 0)},
//                new Cell[] {new Cell(2, 0, 0), new Cell(2, 1, -1), new Cell(2, 2, 0), new Cell(2, 3, 0)},
//                new Cell[] {new Cell(3, 0, 0), new Cell(3, 1, 0), new Cell(3, 2, 0), new Cell(3, 3, 0)},
//        };
//        Cell[][] cellsAfter = new Cell[][] {
//                new Cell[] {new Cell(0, 0, 1), new Cell(0, 1, 2), new Cell(0, 2, 2), new Cell(0, 3, 1)},
//                new Cell[] {new Cell(1, 0, 2), new Cell(1, 1, -1), new Cell(1, 2, -1), new Cell(1, 3, 1)},
//                new Cell[] {new Cell(2, 0, 2), new Cell(2, 1, -1), new Cell(2, 2, 3), new Cell(2, 3, 1)},
//                new Cell[] {new Cell(3, 0, 1), new Cell(3, 1, 1), new Cell(3, 2, 1), new Cell(3, 3, 0)},
//        };
//
//        GameMap mapBefore = new GameMap(4, 4, 3, GameMode.RANDOM_SAFE);
//        mapBefore.getGrid().setCells(cellsBefore);
//        mapBefore.fillValues();
//
//        GameMap mapAfter = new GameMap(4, 4, 3, GameMode.RANDOM_SAFE);
//        mapAfter.getGrid().setCells(cellsAfter);
//
//        assertEquals(mapBefore.getGrid(), mapAfter.getGrid());
//    }

    // First, test whether the user input used to create a map, correctly created the map inside the model
    // Use MapFinder to create GameMap with same seed

    @Test
    void checkCorrectGameMapCreation() {
        // Check GameMap creation in Main
    }

    @Test
    void checkCorrectMapInitialization() {
        Cell cell;
        CellStatus status;

        for (int x = 0; x < MODEL.getGameMap().getGrid().getCells().length; x++) {
            for (int y = 0; y < MODEL.getGameMap().getGrid().getCells()[0].length; y++) {
                cell = MODEL.getGameMap().getGrid().get(x, y);
                status = cell.getStatus();
                assertEquals(status, CellStatus.HIDDEN);
            }
        }

        CONTROLLER.initializeMap(MODEL, "init D 3", 0);

        for (int x = 2; x <= 4; x++) {
            for (int y = 2; y < 4; y++) {
                cell = MODEL.getGameMap().getGrid().get(x, y);
                status = cell.getStatus();
                assertEquals(status, CellStatus.VISIBLE);
            }
        }
    }

    @Test
    void checkFlagPositionOnA0() {
        CONTROLLER.setFlag(MODEL, "flag A 0", 1);
        Cell A0 = MODEL.getGameMap().getGrid().get(0,0);
        CellStatus status = A0.getStatus();
        assertEquals(status, CellStatus.FLAGGED);
    }

    @Test
    void checkFlagPositionOnA3() {
        CONTROLLER.setFlag(MODEL, "flag A 3", 1);
        Cell A3 = MODEL.getGameMap().getGrid().get(0,3);
        CellStatus status = A3.getStatus();
        assertEquals(status, CellStatus.FLAGGED);
    }

    @Test
    void checkFlagPositionErrorOnA5() {
        CONTROLLER.setFlag(MODEL, "flag A 5", 1);
        assertTrue(CONTROLLER.getRowIndexOutOfBounds());
    }

    @Test
    void checkFlagPositionErrorOnH2() {
        CONTROLLER.setFlag(MODEL, "flag H 2", 1);
        assertTrue(CONTROLLER.getColumnIndexOutOfBounds());
    }

    @Test
    void checkFlagOnVisibleCellError() {
        CONTROLLER.initializeMap(MODEL, "init D 3", 0);
        CONTROLLER.setFlag(MODEL, "flag D 3", 1);
        assertTrue(CONTROLLER.getFlagOnVisibleCell());
    }

    @Test
    void checkUnflagOnVisibleCellError() {
        CONTROLLER.initializeMap(MODEL, "init D 3", 0);
        CONTROLLER.removeFlag(MODEL, "unflag D 3", 1);
        assertTrue(CONTROLLER.getUnflagNotOnFlaggedCell());
    }

    @Test
    void checkUnflagOnHiddenCell() {
        CONTROLLER.initializeMap(MODEL, "init D 3", 0);
        CONTROLLER.removeFlag(MODEL, "unflag A 1", 1);
        assertTrue(CONTROLLER.getUnflagNotOnFlaggedCell());
    }

    @Test
    void checkUnflagOnFlaggedCell() {
        CONTROLLER.initializeMap(MODEL, "init D 3", 0);
        CONTROLLER.setFlag(MODEL, "flag C 1",1);
        Cell C1 = MODEL.getGameMap().getGrid().get(2,1);
        CellStatus status = C1.getStatus();
        assertEquals(status, CellStatus.FLAGGED);
        CONTROLLER.removeFlag(MODEL, "unflag C 1", 2);
        status = C1.getStatus();
        assertNotEquals(status, CellStatus.FLAGGED);
    }

    // THIS TEST DOES NOT TERMINATE (BECAUSE THE PROGRAM STOPS HERE)
//    @Test
//    void checkMinedCellUncovering() {
//        CONTROLLER.initializeMap(MODEL, "init D 3", 0);
//        CONTROLLER.uncoverCell(MODEL, "set B 1", 1);
//        Cell B1 = MODEL.getGameMap().getGrid().get(1,1);
//        CellStatus status = B1.getStatus();
//        assertEquals(status, CellStatus.MINED);
//        assertTrue(CONTROLLER.getGameLost());
//    }

    @Test
    void checkUncoverBeforeInit() {
        CONTROLLER.uncoverCell(MODEL, "flag D 4", 0);
        assertTrue(CONTROLLER.getInitNotFirst());
    }

    @Test
    void checkSetFlagBeforeInit() {
        CONTROLLER.setFlag(MODEL, "flag D 4", 0);
        assertTrue(CONTROLLER.getInitNotFirst());
    }

    @Test
    void checkRemoveFlagBeforeInit() {
        CONTROLLER.removeFlag(MODEL, "unflag D 4", 0);
        assertTrue(CONTROLLER.getInitNotFirst());
    }

//    @Test
//    void checkFlaggedMoreCellsThanBombs() {
//        CONTROLLER.initializeMap(MODEL, "init D 3", 0);
//        CONTROLLER.setFlag(MODEL, "flag A 0", 1);
//        CONTROLLER.setFlag(MODEL, "flag A 1", 2);
//        CONTROLLER.setFlag(MODEL, "flag A 2", 3);
//        CONTROLLER.setFlag(MODEL, "flag A 3", 4);
//        CONTROLLER.setFlag(MODEL, "flag A 4", 5);
//        CONTROLLER.setFlag(MODEL, "flag B 0", 6);
//        CONTROLLER.setFlag(MODEL, "flag B 1", 7);
//        CONTROLLER.setFlag(MODEL, "flag B 2", 8);
//        assertFalse(CONTROLLER.getFlaggedMoreCellsThanBombs());
//        CONTROLLER.setFlag(MODEL, "flag B 3", 9);
//        assertTrue(CONTROLLER.getFlaggedMoreCellsThanBombs());
//    }

    @Test
    void checkInitAlreadyExecuted() {
        CONTROLLER.initializeMap(MODEL, "init D 3", 0);
        CONTROLLER.setFlag(MODEL, "flag G 3", 1);
        CONTROLLER.initializeMap(MODEL, "init A 0", 2);
        assertTrue(CONTROLLER.getInitAlreadyExecuted());
    }

    @Test
    void checkRowNotInteger() {
        CONTROLLER.parseGameInput("init C something");
        assertTrue(CONTROLLER.getRowNotInteger());
    }

    @Test
    void checkColumnNotCharedInt() {
        CONTROLLER.parseGameInput("init something 3");
        assertTrue(CONTROLLER.getColumnNotCharedInt());
    }

    @Test
    void checkUnknownCommand() {
        CONTROLLER.parseGameInput("unknown A 4");
        assertTrue(CONTROLLER.getUnknownCommand());
    }

    @Test
    void checkInvalidGameMode() {
        CONTROLLER.parseGameModeInput("something");
        assertTrue(CONTROLLER.getGameModeNotValid());

        CONTROLLER.parseGameModeInput("No guess");
        assertTrue(CONTROLLER.getGameModeNotValid());

        CONTROLLER.parseGameModeInput("RANDOM");
        assertTrue(CONTROLLER.getGameModeNotValid());

        CONTROLLER.parseGameModeInput("randomsafe");
        assertTrue(CONTROLLER.getGameModeNotValid());

        CONTROLLER.parseGameModeInput("random_safe");
        assertTrue(CONTROLLER.getGameModeNotValid());
    }

    @Test
    void checkValidGameMode() {
        CONTROLLER.parseGameModeInput("no guess");
        assertFalse(CONTROLLER.getGameModeNotValid());

        CONTROLLER.parseGameModeInput("random");
        assertFalse(CONTROLLER.getGameModeNotValid());

        CONTROLLER.parseGameModeInput("random safe");
        assertFalse(CONTROLLER.getGameModeNotValid());
    }

    @Test
    void checkNoCellSpecified() {
        CONTROLLER.initializeMap(MODEL, "init", 0);
        assertTrue(CONTROLLER.getNoCellOrTooManyCellsSpecified());
    }

    @Test
    void checkNoRowSpecified() {
        CONTROLLER.initializeMap(MODEL, "init B", 0);
        assertTrue(CONTROLLER.getNoCellOrTooManyCellsSpecified());
    }

    @Test
    void checkNoColumnSpecified() {
        CONTROLLER.initializeMap(MODEL, "init 3", 0);
        assertTrue(CONTROLLER.getNoCellOrTooManyCellsSpecified());
    }

    @Test
    void checkExceedingCellSpecification() {
        CONTROLLER.initializeMap(MODEL, "init D 3 2", 0);
        assertTrue(CONTROLLER.getNoCellOrTooManyCellsSpecified());
    }

//    @Test
//    void checkMapNotSolvable() {
//
//    }

//    @Test
//    void checkGameWon() {
//
//    }
}

